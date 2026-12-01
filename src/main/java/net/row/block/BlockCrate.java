package net.row.block;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.row.tileentity.TileEntityCrate;

import java.util.Random;

public class BlockCrate extends BlockContainer{
	public BlockCrate(){
		super(Material.wood);
		setHardness(2.5F);
		setResistance(2F);
		setBlockName("row.blockCrate");
		setBlockTextureName("row:crate");
	}

	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hitx, float hity, float hitz){
		if(player.inventory.getCurrentItem() != null){
			if(player.inventory.getCurrentItem().isItemEqual(new ItemStack(this)) && hity == 0.5F && world.getBlockMetadata(x, y, z) == 0){
				world.setBlockMetadataWithNotify(x, y, z, 1, 2);
				if(!player.capabilities.isCreativeMode){
					player.inventory.getCurrentItem().stackSize = player.inventory.getCurrentItem().stackSize - 1;
				}
				return true;
			}
		}
		return false;
	}

	@Override
	public void setBlockBoundsBasedOnState(IBlockAccess world, int x, int y, int z){
		if(world.getBlockMetadata(x, y, z) == 0){
			setBlockBounds(0, 0, 0, 1, 0.5F, 1);
		}else{
			setBlockBounds(0, 0, 0, 1, 1, 1);
		}
	}

	@Override
	public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z){
		if(!world.isRemote){
			if(!player.capabilities.isCreativeMode){
				dropBlockAsItem(world, x, y, z, new ItemStack(Item.getItemFromBlock(this),
						world.getBlockMetadata(x, y, z) + 1, 0));
			}
		}
		return world.setBlockToAir(x, y, z);
	}

	@Override
	public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_){
		return null;
	}

	@Override
	public TileEntity createNewTileEntity(World world, int par2){
		return new TileEntityCrate();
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