package net.row.block;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.row.tileentity.TileEntityClockTower;

public class BlockClockTower extends BlockContainer{
	public BlockClockTower(){
		super(Material.iron);
		setHardness(1.0F);
		setResistance(2F);
		setBlockTextureName("row:clock_tower");
		setBlockName("row.blockClockTower");
		setLightLevel(1.0F);
	}

	@Override
	public void setBlockBoundsBasedOnState(IBlockAccess block, int x, int y, int z){
		int meta = block.getBlockMetadata(x, y, z);
		if(meta == 0){//NORTH
			setBlockBounds(-1F, -1F, 0F, 2F, 2F, 0.25F);
		}else if(meta == 1){//EAST
			setBlockBounds(0.75F, -1F, -1F, 1F, 2F, 2F);
		}else if(meta == 2){//SOUTH
			setBlockBounds(-1F, -1F, 0.75F, 2F, 2F, 1F);
		}else{//WEST
			setBlockBounds(0F, -1F, -1F, 0.25F, 2F, 2F);
		}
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
	public TileEntity createNewTileEntity(World var1, int var2){
		return new TileEntityClockTower();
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
