package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockBench extends Block{
	public static int renderType;
	private IIcon renderIcon;
	//bits 1 and 2 used for rotation
	//!4&!3=single,!4&3=right,4&!3=left,4&3=center

	public BlockBench(){
		super(Material.rock);
		setHardness(1.0F);
		setResistance(2F);
		setBlockName("row.blockBench");
		setBlockTextureName("row:bench");
		setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.3F, 1.0F);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(IIconRegister register){
		blockIcon = register.registerIcon(getTextureName());
		renderIcon = register.registerIcon("row:bench_map");
	}

	public IIcon getRenderIcon(){
		return renderIcon;
	}

	@Override
	public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase player, ItemStack item){
		int meta = 0;
		float playerRotation = Math.abs(player.rotationYaw%360);
		if(playerRotation < 45 || playerRotation >= 315){//SOUTH
			meta = 1;
		}else if(playerRotation < 135){//EAST
			meta = 2;
		}else if(playerRotation < 225){//NORTH
			meta = 3;
		}else{//WEST
			meta = 0;
		}
		meta = getMetaFromNeighbours(world, x, y, z, meta);
		world.setBlockMetadataWithNotify(x, y, z, meta, 2);
	}

	@Override
	public void onNeighborBlockChange(World world, int x, int y, int z, Block block){
		int thisBlockMetadata = world.getBlockMetadata(x, y, z);
		thisBlockMetadata = getMetaFromNeighbours(world, x, y, z, thisBlockMetadata);
		world.setBlockMetadataWithNotify(x, y, z, thisBlockMetadata, 2);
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

	public int getMetaFromNeighbours(World world, int x, int y, int z, int metadata){
		boolean benchLeft = false;
		boolean benchRight = false;
		byte direction = (byte) (metadata & 3);
		boolean lowered = isLowered(world, x, y, z);
		// if neighbour is bench
		boolean fE = world.getBlock(x + 1, y, z) instanceof BlockBench;
		boolean fW = world.getBlock(x - 1, y, z) instanceof BlockBench;
		boolean fS = world.getBlock(x, y, z + 1) instanceof BlockBench;
		boolean fN = world.getBlock(x, y, z - 1) instanceof BlockBench;
		// if neighbour is collinear
		boolean mE = (world.getBlockMetadata(x + 1, y, z) & 3) == direction;
		boolean mW = (world.getBlockMetadata(x - 1, y, z) & 3) == direction;
		boolean mS = (world.getBlockMetadata(x, y, z + 1) & 3) == direction;
		boolean mN = (world.getBlockMetadata(x, y, z - 1) & 3) == direction;
		// if neighbour is
		boolean lE = isLowered(world, x + 1, y, z) == lowered;
		boolean lW = isLowered(world, x - 1, y, z) == lowered;
		boolean lS = isLowered(world, x, y, z + 1) == lowered;
		boolean lN = isLowered(world, x, y, z - 1) == lowered;
		switch(direction){
			case 1:
				benchLeft = fE && mE && lE;
				benchRight = fW && mW && lW;
				break;
			case 0:
				benchLeft = fN && mN && lN;
				benchRight = fS && mS && lS;
				break;
			case 3:
				benchLeft = fW && mW && lW;
				benchRight = fE && mE && lE;
				break;
			case 2:
				benchLeft = fS && mS && lS;
				benchRight = fN && mN && lN;
				break;
		}
		if(benchLeft && benchRight)
			return direction | 12;
		else if(benchRight)
			return direction | 8;
		else if(benchLeft)
			return direction | 4;
		else
			return direction;
	}

	public static boolean isLowered(IBlockAccess world, int x, int y, int z){
		return (world.getBlock(x, y - 1, z) == Blocks.stone_slab
				|| world.getBlock(x, y - 1, z) == Blocks.wooden_slab)
				&& (world.getBlockMetadata(x, y - 1, z) & 8) == 0;
	}
}
