package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.row.tileentity.TileEntityLampWall;

import java.util.Random;

public class BlockLampWall extends BlockContainer{
	private boolean lampA;

	public BlockLampWall(boolean lampA){
		super(Material.iron);
		setHardness(1.0F);
		setResistance(2F);
		setLightLevel(1.0F);
		this.lampA = lampA;
		if(lampA){
			setBlockTextureName("row:lamp_wall_a");
			setBlockName("row.blockLampWall_a");
		}else{
			setBlockTextureName("row:lamp_wall_b");
			setBlockName("row.blockLampWall_b");
		}
	}

	@Override
	public int onBlockPlaced(World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ, int meta){
		if(side == 3){//NORTH
			return 0 + (lampA ? 8 : 0);
		}else if(side == 4){//EAST
			return 1 + (lampA ? 8 : 0);
		}else if(side == 2){//SOUTH
			return 2 + (lampA ? 8 : 0);
		}else{//WEST
			return 3 + (lampA ? 8 : 0);
		}
	}

	@Override
	public int tickRate(World p_149738_1_){
		return 30;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void randomDisplayTick(World w, int i, int j, int k, Random r){
		w.spawnParticle("smoke", i + 0.5F, j + 0.35F, k + 0.5F, 0.0D, 0.0D, 0.0D);
		w.spawnParticle("flame", i + 0.5F, j + 0.35F, k + 0.5F, 0.0D, 0.0D, 0.0D);
	}

	@Override
	public TileEntity createNewTileEntity(World var1, int var2){
		return new TileEntityLampWall();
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
