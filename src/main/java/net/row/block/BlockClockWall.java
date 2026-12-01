package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.row.tileentity.TileEntityClockWall;
import net.row.tileentity.TileEntityLampWall;

import java.util.Random;

public class BlockClockWall extends BlockContainer{

	public BlockClockWall(){
		super(Material.iron);
		setHardness(1.0F);
		setResistance(2F);
		setLightLevel(0.0F);
		setBlockTextureName("row:clock_wall");
		setBlockName("row.blockClockWall");
	}

	@Override
	public int onBlockPlaced(World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ, int meta){
		if(side == 3){//NORTH
			return 0;
		}else if(side == 4){//EAST
			return 1;
		}else if(side == 2){//SOUTH
			return 2;
		}else{//WEST
			return 3;
		}
	}

	@Override
	public void setBlockBoundsBasedOnState(IBlockAccess block, int x, int y, int z){
		int meta = block.getBlockMetadata(x, y, z);
		if(meta == 0){ // North
			setBlockBounds(5F/16, 0F, 0F, 11F/16, 1F, 1F);
		}else if(meta == 1){ // East
			setBlockBounds(0F, 0F, 5F/16, 1F, 1F, 11F/16);
		}else if(meta == 2){ // South
			setBlockBounds(5F/16, 0F, 0F, 11F/16, 1F, 1F);
		}else{ // West
			setBlockBounds(0F, 0F, 5F/16, 1F, 1F, 11F/16);
		}
	}

	@Override
	public TileEntity createNewTileEntity(World var1, int var2){
		return new TileEntityClockWall();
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
		return -1;
	}
}
