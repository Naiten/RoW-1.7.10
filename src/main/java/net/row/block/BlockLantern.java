package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Random;

public class BlockLantern extends Block{
	public static int renderType;
	private static IIcon renderIcon;

	public BlockLantern(){
		super(Material.circuits);
		setResistance(1.0F);
		setBlockName("row.blockLantern");
		setBlockTextureName("row:lantern_kerosene");
		setLightLevel(1.0F);
		setHarvestLevel(null, 0);
	}

	private float w = 3F/16;
	private float d = 8F/16;

	@Override
	public void setBlockBoundsBasedOnState(IBlockAccess world, int i, int j, int k){
		int m = world.getBlockMetadata(i, j, k);
		switch(m){
			case 0:
				setBlockBounds(0.5F - w, 3F/16, 0.5F - w, 0.5F + w, 1.0F, 0.5F + w);
				break;
			case 1:
				setBlockBounds(0.5F - w, 0F, 0.5F - w, 0.5F + w, 11F/16, 0.5F + w);
				break;
			case 2:
				setBlockBounds(0.5F - w, 1F/16, 1.0F - d, 0.5F + w, 15F/16, 1.0F);
				break;
			case 3:
				setBlockBounds(0.5F - w, 1F/16, 0.0F, 0.5F + w, 15F/16, d);
				break;
			case 4:
				setBlockBounds(1.0F - d, 1F/16, 0.5F - w, 1.0F, 15F/16, 0.5F + w);
				break;
			case 5:
				setBlockBounds(0.0F, 1F/16, 0.5F - w, d, 15F/16, 0.5F + w);
				break;
		}
	}

	@Override
	public int onBlockPlaced(World world, int i, int j, int k, int side, float x, float y, float z, int meta){
		world.setBlockMetadataWithNotify(i, j, k, side, 2);
		return side;
	}

	@Override
	public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase player, ItemStack item){
	}

	@Override
	public int tickRate(World world){
		return 50;
	}

	@Override
	public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune){
		return super.getDrops(world, x, y, z, metadata, fortune);
	}

/*	@Override
	public String getHarvestTool(int metadata){
		return null;
	}*/

	/*	@Override
	public int getHarvestLevel(int metadata){
		return -1;
	}*/

	private final float s = 3F/16;

	@Override
	@SideOnly(Side.CLIENT)
	public void randomDisplayTick(World world, int x, int y, int z, Random r){
		int m = world.getBlockMetadata(x, y, z);
		switch(m){
			case 0:
				world.spawnParticle("flame", x + 0.5F, y + 8F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("smoke", x + 0.5F, y + 8F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				break;
			case 1:
				world.spawnParticle("flame", x + 0.5F, y + 5F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("smoke", x + 0.5F, y + 5F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				break;
			case 2:
				world.spawnParticle("flame", x + 0.5F, y + 7F/16, z + 0.5F + s, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("smoke", x + 0.5F, y + 7F/16, z + 0.5F + s, 0.0D, 0.0D, 0.0D);
				break;
			case 3:
				world.spawnParticle("flame", x + 0.5F, y + 7F/16, z + 0.5F - s, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("smoke", x + 0.5F, y + 7F/16, z + 0.5F - s, 0.0D, 0.0D, 0.0D);
				break;
			case 4:
				world.spawnParticle("flame", x + 0.5F + s, y + 7F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("smoke", x + 0.5F + s, y + 7F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				break;
			case 5:
				world.spawnParticle("flame", x + 0.5F - s, y + 7F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("smoke", x + 0.5F - s, y + 7F/16, z + 0.5F, 0.0D, 0.0D, 0.0D);
				break;
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(IIconRegister register){
		blockIcon = register.registerIcon(getTextureName());
		renderIcon = register.registerIcon("row:lantern");
	}

	public static IIcon getRenderIcon(){
		return renderIcon;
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
