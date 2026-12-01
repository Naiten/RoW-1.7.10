package net.row.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.row.registry.RoWBlocks;
import net.row.tileentity.TileEntityClockPole;

public class BlockClockPole extends BlockContainer{
	public BlockClockPole(){
		super(Material.iron);
		setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		setHardness(1.0F);
		setResistance(2F);
		setBlockTextureName("row:clock_pole");
		setBlockName("row.blockClockPole");
		setLightLevel(1.0F);
	}

	@Override
	public void onBlockAdded(World world, int x, int y, int z){
		for(byte j = 1; j <= 4; j++){
			world.setBlock(x, y + j, z, RoWBlocks.gag, j, 2);
		}
	}

	@Override
	public boolean canPlaceBlockAt(World world, int x, int y, int z){
		for(byte j = 1; j <= 4; j++){
			if(!world.getBlock(x, y + j, z).isReplaceable(world, x, y + j, z)){
				return false;
			}
		}
		return true;
	}

	@Override
	public void breakBlock(World world, int x, int y, int z, Block block, int meta){
		super.breakBlock(world, x, y, z, block, meta);
		world.setBlockToAir(x, y, z);
		for(byte j = 1; j <= 4; j++){
			//if(world.getBlock(x, y + j, z).equals(RoWBlocks.gag)){
				world.setBlockToAir(x, y + j, z);
			//}
		}
	}

	@Override
	public void onNeighborBlockChange(World world, int x, int y, int z, Block block){
		world.scheduleBlockUpdate(x, y, z, this, 4);
	}

	@Override
	public TileEntity createNewTileEntity(World var1, int var2){
		return new TileEntityClockPole();
	}

	@Override
	public boolean renderAsNormalBlock(){
		return false;
	}

	@Override
	public int getRenderType(){
		return -1;
	}

	@Override
	public boolean isOpaqueCube(){
		return false;
	}
}
