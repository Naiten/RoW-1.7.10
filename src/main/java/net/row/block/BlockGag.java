package net.row.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

import java.util.Random;

public class BlockGag extends Block{
	public BlockGag(){
		super(Material.iron);
		setBlockName("row.blockGag");
		setBlockTextureName("row:empty");
		setHardness(2.5F);
		setResistance(5F);
		this.lightOpacity = 0;
	}

	@Override
	public void breakBlock(World world, int x, int y, int z, Block block, int meta){
		super.breakBlock(world, x, y, z, block, meta);
		world.getBlock(x, y - meta, z).breakBlock(world, x, y - meta, z, block, meta);
	}

	@Override
	public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z, EntityPlayer player){
		return null; //new ItemStack(world.getBlock(x, y - world.getBlockMetadata(x, y, z), z));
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
		return -1;
	}
}