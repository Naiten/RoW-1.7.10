package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.row.registry.RoWBlocks;
import net.row.tileentity.TileEntityLampPole;

import java.util.Random;

public class BlockLampPole extends BlockContainer{

	public BlockLampPole(){
		super(Material.iron);
		setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		setHardness(1.0F);
		setResistance(2F);
		setBlockTextureName("row:lamp_pole");
		setBlockName("row.blockLampPole");
		setLightLevel(1.0F);
	}

	@Override
	public void onBlockAdded(World world, int x, int y, int z){
		for(byte j = 1; j <= 3; j++){
			world.setBlock(x, y + j, z, RoWBlocks.gag, j, 2);
		}
	}

	@Override
	public boolean canPlaceBlockAt(World world, int x, int y, int z){
		for(byte j = 1; j <= 3; j++){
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
		for(byte j = 1; j <= 3; j++){
			//if(world.getBlock(x, y + j, z).equals(RoWBlocks.gag)){
				world.setBlockToAir(x, y + j, z);
			//}
		}
	}

	@Override
	public int tickRate(World world){
		return 30;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void randomDisplayTick(World world, int x, int y, int z, Random r){
		if(true){
			if(world.getBlock(x, y - 1, z) == Blocks.stone_slab || world.getBlock(x, y - 1, z) == Blocks.wooden_slab){
				world.spawnParticle("smoke", x + 0.5F, y + 2.85F, z + 0.5F, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("flame", x + 0.5F, y + 2.85F, z + 0.5F, 0.0D, 0.0D, 0.0D);
			}else{
				world.spawnParticle("smoke", x + 0.5F, y + 3.35F, z + 0.5F, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("flame", x + 0.5F, y + 3.35F, z + 0.5F, 0.0D, 0.0D, 0.0D);
			}
		}
	}

	@Override
	public TileEntity createNewTileEntity(World var1, int var2){
		return new TileEntityLampPole();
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
