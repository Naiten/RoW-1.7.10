package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.registry.RoWBlocks;
import net.row.tileentity.TileEntityTrackNormal;

import java.util.Arrays;
import java.util.Random;

public class BlockGagTrack extends Block{
	public static int renderType;
	private static IIcon renderIcon;

	public BlockGagTrack(){
		super(Material.iron);
		setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 3/16F, 1.0F);
		setBlockName("row.blockRailGag");
		setBlockTextureName("row:blockTrackDamageSprite");
		setHardness(2.5F);
		setResistance(5F);
	}

	@Override
	public int getComparatorInputOverride(World world, int x, int y, int z, int dir){
		if(RoW.getTrackManager(world) != null){
			int[] trackPos = RoW.getTrackManager(world).getMasterTrackPos(new int[]{x, y, z});
			if(trackPos != null){
				TileEntity tile = world.getTileEntity(trackPos[0], trackPos[1], trackPos[2]);
				if(tile != null && tile instanceof TileEntityTrackNormal && ((TileEntityTrackNormal) tile).hasTrain){
					return 15;
				}
			}
		}
		return 0;
	}

	@Override
	public boolean hasComparatorInputOverride(){
		return true;
	}

	@Override
	public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z){
		if(!world.isRemote){
			int[] masterPos = RoW.getTrackManager(world).getMasterTrackPos(new int[]{x, y, z});
			if(masterPos != null && !world.isAirBlock(masterPos[0], masterPos[1], masterPos[2])){
				Block block = world.getBlock(masterPos[0], masterPos[1], masterPos[2]);
				if(block != null && block instanceof BlockTrackNormal){
					return RoWBlocks.trackNormal.removedByPlayer(world, player, masterPos[0], masterPos[1], masterPos[2]);
				}
			}
		}
		return false;
	}

	@Override
	public void breakBlock(World world, int x, int y, int z, Block block, int meta){
		super.breakBlock(world, x, y, z, block, meta);
		if(!world.isRemote){
			int[] masterPos = RoW.getTrackManager(world).getMasterTrackPos(new int[]{x, y, z});
			if(masterPos != null){
				if(!world.isAirBlock(masterPos[0], masterPos[1], masterPos[2])){
					world.setBlockToAir(masterPos[0], masterPos[1], masterPos[2]);
				}
			}
		}
	}

	@Override
	public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z, EntityPlayer player){
		try{
			int[] trackPos = RoW.getTrackManager(world).getMasterTrackPos(new int[]{x, y, z});
			if(!Arrays.equals(trackPos, new int[]{x, y, z}))
				return RoWBlocks.trackNormal.getPickBlock(target, world, trackPos[0], trackPos[1], trackPos[2], player);
		}catch(NullPointerException e){
			return null;
		}
		return null;
	}

	@Override
	public int getMobilityFlag(){
		return 2;
	}

	@Override
	public Item getItemDropped(int meta, Random r, int fortune){
		return null;
	}

	@Override
	public boolean isOpaqueCube(){
		return false;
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
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(IIconRegister register){
		blockIcon = register.registerIcon(getTextureName());
		renderIcon = register.registerIcon("row:pixel_opaque");
	}

	public static IIcon getRenderIcon(){
		return renderIcon;
	}
}
