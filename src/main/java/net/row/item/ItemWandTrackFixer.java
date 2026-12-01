package net.row.item;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.block.BlockGagTrack;
import net.row.block.BlockTrackNormal;
import net.row.helpers.RotationHelper;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWConfig;
import net.row.tileentity.TileEntityTrackNormal;
import org.apache.logging.log4j.Level;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;

public class ItemWandTrackFixer extends Item{
	private String msg;
	public ItemWandTrackFixer(){
		super();
		setUnlocalizedName("row.trackwand");
		iconString = "row:wand_track";
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer entityPlayer, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.wand_track.1"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.wand_track.2"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.wand_track.3"));
	}

	@Override
	public boolean onBlockStartBreak(ItemStack itemstack, int x, int y, int z, EntityPlayer player){
		if(player.worldObj.getBlock(x, y, z) instanceof BlockGagTrack
				&& !player.worldObj.isRemote
				&& RoW.getTrackManager(player.worldObj).getMasterTrackPos(new int[]{x, y, z}) == null)
			player.worldObj.setBlockToAir(x, y, z);
		return false;
	}

	@Override
	public boolean onItemUse(ItemStack item, EntityPlayer player, World world, int i, int j, int k, int side, float xOffset, float yOffset, float zOffSet){
		if(!player.capabilities.isCreativeMode)
			return false;
		if(!world.isRemote){
			int range = RoWConfig.trackRepairRange;
			int count = 0;
			for(int x = i - range; x < i + range; x++){
				for(int y = j - 1; y < j + 1; y++){
					for(int z = k - range; z < k + range; z++){
						Block block = world.getBlock(x, y, z);
						if(block instanceof BlockTrackNormal){
							TileEntityTrackNormal tileEntity = (TileEntityTrackNormal) world.getTileEntity(x, y, z);
							if(tileEntity != null){
								msg = StatCollector.translateToLocal("row.msg.wand_track.try") + " " + x + ", " + y + ", " + z;
								player.addChatComponentMessage(new ChatComponentText(msg));
								count++;
								int mId = tileEntity.type;
								int dir = world.getBlockMetadata(x, y, z);
								int[] shift;
								BufferedImage img;
								try{
									if(net.row.RoW.class.getResourceAsStream("/assets/row/textures/gag_maps_new/r_" + ItemTrack.names[mId] + ".png") != null)
										img = ImageIO.read(net.row.RoW.class.getResourceAsStream("/assets/row/textures/gag_maps_new/r_" + ItemTrack.names[mId] + ".png"));
									else
										return false;
									if(img != null){
										int h2;
										for(int w = 0; w > -img.getWidth(); w--){
											for(int h = 0; h < img.getHeight(); h++){
												h2 = img.getHeight() - h - 1;
												if(!(-w == ItemTrack.shifts[mId][0] && -h == ItemTrack.shifts[mId][1]) && img.getRGB(-w, h2) == -0x1000000){
													shift = RotationHelper.rotateXZByDir(w + ItemTrack.shifts[mId][0], h + ItemTrack.shifts[mId][1], dir);
													world.setBlock(x + shift[0], y, z + shift[1], RoWBlocks.trackGag, 0, 0x03);
													RoW.getTrackManager(world).addTrack(world, new int[]{x, y, z}, new int[]{x + shift[0], y, z + shift[1]});
												}
											}
										}
									}
									RoW.getTrackManager(world).markDirty();
								}catch(IOException e){
									FMLCommonHandler.instance().getFMLLogger().log(Level.ERROR, StatCollector.translateToLocal("row.msg.wand_track.bad_files"));
								}
							}else{
								msg = StatCollector.translateToLocal("row.msg.wand_track.tile_pre") + " " + x + ", " + y + ", " + z + StatCollector.translateToLocal("row.msg.wand_track.tile_suf");
								player.addChatComponentMessage(new ChatComponentText(msg));
							}
						}
					}
				}
			}
			if(count > 0)
				player.addChatComponentMessage(new ChatComponentText("----------"));
		}
		return false;
	}
}
