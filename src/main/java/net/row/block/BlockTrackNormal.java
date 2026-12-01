package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.helpers.RotationHelper;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWItems;
import net.row.tileentity.TileEntityTrackNormal;

import java.util.Random;

public class BlockTrackNormal extends BlockContainer{
	public static int renderType;
	private static IIcon renderIcon;

	public BlockTrackNormal(){
		super(Material.iron);
		setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 3F/16F, 1.0F);
		setBlockName("row.blockRailNormal");
		setBlockTextureName("row:blockTrackDamageSprite");
		setHardness(2.5F);
		setResistance(5F);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(IIconRegister register){
		blockIcon = register.registerIcon(getTextureName());
		renderIcon = register.registerIcon("row:tracks_map");
	}

	public static IIcon getRenderIcon(){
		return renderIcon;
	}

	@Override
	public void setBlockBoundsBasedOnState(IBlockAccess par1, int par2, int par3, int par4){
		/*TileEntityTrackNormal tile = (TileEntityTrackNormal) par1.getTileEntity(par2, par3, par4);
		if(tile.type == 3){
			setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 24F/16F, 1.0F);
		}else{
			setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 3F/16F, 1.0F);
		}*/
	}

	@Override
	public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbour){
		world.scheduleBlockUpdate(x, y, z, this, 4);
	}

	@Override
	public void updateTick(World world, int x, int y, int z, Random random){
		if(world.isRemote) return;
		TileEntityTrackNormal track = (TileEntityTrackNormal) world.getTileEntity(x, y, z);
		if(track != null && track.isSwitchBySize()){
			int direction = world.getBlockMetadata(x, y, z);
			int[] sl = RotationHelper.rotateXZByDir(+2, (track.isSwitch1() ? 1 : 2), direction);
			int[] sr = RotationHelper.rotateXZByDir(-2, (track.isSwitch1() ? 1 : 2), direction);
			Block bl = world.getBlock(x + sl[0], y, z + sl[1]);
			Block br = world.getBlock(x + sr[0], y, z + sr[1]);
			track.hasSwitchmotor = bl == RoWBlocks.switchMotor || br == RoWBlocks.switchMotor;
			//world.markBlockForUpdate(x, y, z);
			//world.notifyBlockChange(x, y, z, world.getBlock(x, y, z));
		}
	}

	@Override
	public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z){
		if(!world.isRemote){
			if(!player.capabilities.isCreativeMode){
				TileEntityTrackNormal tile = (TileEntityTrackNormal) world.getTileEntity(x, y, z);
				if(tile != null){
					int type = (tile.type >= 9 && tile.type <= 32 && (tile.type & 1) == 0) ? tile.type - 1 : tile.type;
					dropBlockAsItem(world, x, y, z, new ItemStack(RoWItems.itemTrack, 1, type));
				}
			}
		}
		return world.setBlockToAir(x, y, z);
	}

	@Override
	public int getMobilityFlag(){
		return 2;
	}

	@Override
	public void breakBlock(World world, int x, int y, int z, Block block, int meta){
		super.breakBlock(world, x, y, z, block, meta);
		if(!world.isRemote){
			RoW.getTrackManager(world).removeTrack(world, new int[]{x, y, z});
		}
	}

	@Override
	public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z, EntityPlayer player){
		TileEntity tile = world.getTileEntity(x, y, z);
		if(tile != null && tile instanceof TileEntityTrackNormal){
			TileEntityTrackNormal track = (TileEntityTrackNormal) tile;
			//System.out.println(track.hasSwitchmotor);
			//System.out.println("s1 " + track.isSwitch1());
			int type = (track.type >= 9 && track.type <= 32 && (track.type & 1) == 0) ? track.type - 1 : track.type;
			return new ItemStack(RoWItems.itemTrack, 1, type);
		}
		return null;
	}

	@Override
	public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_){
		return null;
	}

	@Override
	public TileEntity createNewTileEntity(World world, int par2){
		return new TileEntityTrackNormal();
	}

	@Override
	public boolean renderAsNormalBlock(){
		return false;
	}

	@Override
	public int getRenderType(){
		return renderType;
	}

	@Override
	public boolean isOpaqueCube(){
		return false;
	}
}
