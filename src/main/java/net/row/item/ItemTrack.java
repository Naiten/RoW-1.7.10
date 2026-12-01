package net.row.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import net.row.RoW;
import net.row.entity.EntityTrackPreview;
import net.row.helpers.RotationHelper;
import net.row.helpers.UtilSync;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWConfig;
import net.row.tileentity.TileEntityTrackNormal;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;

public class ItemTrack extends Item{
	@SideOnly(Side.CLIENT)
	private IIcon[] ico;

	public ItemTrack(){
		super();
		this.setHasSubtypes(true);
		setUnlocalizedName("row.rails");
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIconFromDamage(int par1){
		int j = MathHelper.clamp_int(par1, 0, names.length - 1);
		return this.ico[j];
	}

	@Override
	public String getUnlocalizedName(ItemStack stack){
		int i = stack.getItemDamage();
		if(i >= 9 && i <= 32){
			return "item.row.rails." + names[i].substring(0, names[i].length() - 1);
		}
		return "item.row.rails." + (i < names.length ? names[i] : names[0]);
	}

	@SideOnly(Side.CLIENT)
	public void getSubItems(Item par1, CreativeTabs par2CreativeTabs, List par3List){
		for(int j = 0; j < arranger.length; ++j){
			par3List.add(new ItemStack(par1, 1, arranger[j]));
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerIcons(IIconRegister par1IconRegister){
		this.ico = new IIcon[names.length];
		for(int i = 0; i < names.length; ++i){
			if(i >= 9 && i <= 32){
				this.ico[i] = par1IconRegister.registerIcon("row:rails/r_" + names[i].substring(0, names[i].length() - 1));
			}else{
				this.ico[i] = par1IconRegister.registerIcon("row:rails/r_" + names[i]);
			}
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer player, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.track.1"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.track.2"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.track.3"));
	}

	@Override
	public boolean onItemUse(ItemStack item, EntityPlayer player, World world, int x, int y, int z, int side, float xOffset, float yOffset, float zOffSet){
		if(!world.isRemote && ((!player.isSneaking() && RoWConfig.invertTrackOrder) ||
				(player.isSneaking() && !RoWConfig.invertTrackOrder))){
			int mId = item.getItemDamage();
			if(mId < 0 || mId > names.length - 1){
				return false;
			}
			Block b0 = world.getBlock(x, y, z);
			if(!canReplaceBlock(b0, false)){
				if(side == 1){
					y++;
				}else{
					player.addChatComponentMessage(new ChatComponentTranslation("row.msg.track.no_place"));
					return false;
				}
			}
			float angle = MathHelper.wrapAngleTo180_float(player.rotationYaw - (mId == 4 || mId == 5 ? 45F : 0F));
			int dir = MathHelper.floor_double((double) (angle*4F/360F) + 0.5D) & 3;
			if(mId >= 9 && mId <= 32 && (mId & 1) == 1){
				if(MathHelper.wrapAngleTo180_float(angle - dir*90) < 0){
					mId++;
				}
			}
			int[] shift;
			boolean canPlace = true;
			BufferedImage img;
			try{
				if(net.row.RoW.class.getResourceAsStream("/assets/row/textures/gag_maps_new/r_" + names[mId] + ".png") != null)
					img = ImageIO.read(net.row.RoW.class.getResourceAsStream("/assets/row/textures/gag_maps_new/r_" + names[mId] + ".png"));
				else
					return false;
				if(img != null){
					int h2;
					for(int w = 0; w > -img.getWidth(); w--){
						for(int h = 0; h < img.getHeight(); h++){
							h2 = img.getHeight() - h - 1;
							if(img.getRGB(-w, h2) == -0x1000000){
								shift = RotationHelper.rotateXZByDir(w + shifts[mId][0], h + shifts[mId][1], dir);
								b0 = world.getBlock(x + shift[0], y, z + shift[1]);
								if(b0 != Blocks.vine && b0 != Blocks.tallgrass && b0 != Blocks.deadbush && b0 != Blocks.cactus && b0 != Blocks.yellow_flower
										&& b0 != Blocks.red_flower && b0 != Blocks.sapling && b0 != Blocks.brown_mushroom && b0 != Blocks.red_mushroom
										&& b0 != Blocks.double_plant && !world.isAirBlock(x + shift[0], y, z + shift[1])
										&& !b0.isReplaceable(world, x + shift[0], y, z + shift[1])
										|| !world.isSideSolid(x + shift[0], y - 1, z + shift[1], ForgeDirection.UP)){
									canPlace = false;
								}
							}
						}
					}
					if(canPlace){
						world.setBlock(x, y, z, RoWBlocks.trackNormal, dir, 0x03);
						TileEntityTrackNormal tileEntity = (TileEntityTrackNormal) world.getTileEntity(x, y, z);
						tileEntity.type = mId;
						for(int w = 0; w > -img.getWidth(); w--){
							for(int h = 0; h < img.getHeight(); h++){
								h2 = img.getHeight() - h - 1;
								if(!(-w == shifts[mId][0] && -h == shifts[mId][1]) && img.getRGB(-w, h2) == -0x1000000){
									shift = RotationHelper.rotateXZByDir(w + shifts[mId][0], h + shifts[mId][1], dir);
									world.setBlock(x + shift[0], y, z + shift[1], RoWBlocks.trackGag, 0, 0x03);
									RoW.getTrackManager(world).addTrack(world, new int[]{x, y, z}, new int[]{x + shift[0], y, z + shift[1]});
								}
							}
						}
						RoW.getTrackManager(world).markDirty();
						world.playSoundAtEntity(player, "random.anvil_land", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
						if(!player.capabilities.isCreativeMode && canPlace){
							--item.stackSize;
						}
						return true;
					}else{
						if(!RoWConfig.disableTrackError)
							player.addChatComponentMessage(new ChatComponentTranslation("row.msg.track.no_place"));
					}
				}
			}catch(IOException e){
			}
		}

		if(!world.isRemote && ((!player.isSneaking() && !RoWConfig.invertTrackOrder) ||
				(player.isSneaking() && RoWConfig.invertTrackOrder))){
			int mId = item.getItemDamage();
			if(mId < 0 || mId > names.length - 1){
				return false;
			}
			Block b0 = world.getBlock(x, y, z);
			if(!(canReplaceBlock(b0, true))){
				if(side == 1){
					y++;
				}else{
					return false;
				}
			}
			float angle = MathHelper.wrapAngleTo180_float(player.rotationYaw - (mId == 4 || mId == 5 ? 45F : 0F));
			int dir = MathHelper.floor_double((double) (angle*4F/360F) + 0.5D) & 3;
			if(mId >= 9 && mId <= 32 && (mId & 1) == 1){
				if(MathHelper.wrapAngleTo180_float(angle - dir*90) < 0){
					mId++;
				}
			}
			EntityTrackPreview preview = new EntityTrackPreview(world);
			preview.setLocationAndAngles(x + 0.5, y, z + 0.5, player.rotationYaw, 0.0F);
			world.spawnEntityInWorld(preview);
			preview.trackId = mId;
			UtilSync.sync(preview);
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
			return true;
		}

		return false;
	}

	public static boolean canReplaceBlock(Block b, boolean flag){
		return b == Blocks.vine || b == Blocks.tallgrass || b == Blocks.deadbush || b == Blocks.cactus
				|| b == Blocks.yellow_flower || b == Blocks.red_flower || b == Blocks.sapling
				|| b == Blocks.brown_mushroom || b == Blocks.red_mushroom || b == Blocks.double_plant
				|| (flag && (b == RoWBlocks.trackGag || b == RoWBlocks.trackNormal));
	}

	public static final byte[] arranger = new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 13, 15, 17, 19, 27, 29, 31, 21, 23, 25, 33};
	public static final String[] names = new String[]{
			"s1", "s16", "c", "de", "d1", "d16", "g12", "g25", "g50", // 0-8
			"r30r", "r30l", "r60r", "r60l", "r90r", "r90l",	// 9-14
			"rsw30r", "rsw30l", "rsw60r", "rsw60l", "rsw90r", "rsw90l", // 15-20
			"p1r", "p1l", "p2r", "p2l", "p3r", "p3l", // 21-26
			"psw1r", "psw1l", "psw2r", "psw2l", "psw3r", "psw3l", // 27-32
			"gc" // 33
	};
	public static final byte shifts[][] = {{1, 0}, {1, 0}, {1, -1}, {1, 0}, {1, -1}, {1, -1}, {1, 0}, {1, 0}, {1, 0}, {1, 0}, {9, 0}, // 0-10
			{1, 0}, {18, 0}, {1, 0}, {26, 0}, {1, 0}, {9, 0}, {1, 0}, {18, 0}, {1, 0}, {26, 0}, // 11-20
			{1, 0}, {2, 0}, {1, 0}, {3, 0}, {1, 0}, {4, 0}, {1, 0}, {3, 0}, {1, 0}, {3, 0}, // 21-30
			{1, 0}, {4, 0}, {1, 0}}; // 31-33
}
