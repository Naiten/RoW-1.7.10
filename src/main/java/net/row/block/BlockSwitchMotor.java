package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.helpers.RotationHelper;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWItems;
import net.row.tileentity.TileEntityTrackNormal;

import java.util.Random;

public class BlockSwitchMotor extends Block{
	public static int renderType;
	private IIcon renderIcon;

	public BlockSwitchMotor(){
		super(Material.iron);
		setHardness(1.0F);
		setResistance(3F);
		setBlockName("row.blockSwitchMotor");
		textureName = "row:pointer_red";
	}

	@Override
	public boolean canPlaceBlockOnSide(World world, int x, int y, int z, int side)
	{
		return false; //side == 1 && this.canPlaceBlockAt(world, x, y, z);
	}

	@Override
	public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase player, ItemStack item){
		float yaw = player.rotationYaw%360 + ((player.rotationYaw%360 < 0) ? 360F : 0F);
		int direction = Math.round((yaw/360F)*4) & 3;
		int[] pos = RotationHelper.rotateXZByDir(-1, 0, direction);
		if(world.getBlock(x + pos[0], y, z + pos[1]).isReplaceable(world, x + pos[0], y, z + pos[1])){
			world.setBlockMetadataWithNotify(x, y, z, direction, 3);
			world.setBlock(x + pos[0], y, z + pos[1], RoWBlocks.gag, direction, 3);
		}else{
			world.setBlockToAir(x, y, z);
		}
		int[] s = RotationHelper.rotateXZByDir(1, 2, direction);
		world.scheduleBlockUpdate(x + s[0], y, z + s[1], this, 1);
	}

	@Override
	public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z){
		if(!world.isRemote){
			if(!player.capabilities.isCreativeMode){
				//dropBlockAsItem(world, x, y, z, new ItemStack(Item.getItemFromBlock(this), 1, 0));
			}
		}
		return world.setBlockToAir(x, y, z);
	}

	@Override
	public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_){
		return null;
	}

	@Override
	public void breakBlock(World world, int x, int y, int z, Block block, int meta){
		super.breakBlock(world, x, y, z, block, meta);
		int[] pos = RotationHelper.rotateXZByDir(-1, 0, meta);
		world.setBlockToAir(x, y, z);
		if(!world.isRemote)
			dropBlockAsItem(world, x, y, z, new ItemStack(RoWItems.itemSwitchmotor, 1, 0));
		if(world.getBlock(x + pos[0], y, z + pos[1]) instanceof BlockGag){
			world.setBlockToAir(x + pos[0], y, z + pos[1]);
		}
	}

	@Override
	public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbour){
		world.scheduleBlockUpdate(x, y, z, this, 4);
	}

	@Override
	public boolean canConnectRedstone(IBlockAccess world, int x, int y, int z, int side){
		return false;
	}

	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int par6, float par7, float par8, float par9){
		/*if(world.isRemote || RoW.getTrackManager(world) == null)
			return false;
		boolean power = world.isBlockIndirectlyGettingPowered(x, y, z)
				|| world.getBlockPowerInput(x, y, z) > 0;
		if(!power
				&& player.getCurrentEquippedItem().getItem() != null
				&& player.getCurrentEquippedItem().getItem() == RoWItems.itemKnob){
			forceMotor(world, x, y, z, -1);
			return true;
		}*/
		return false;
	}

	@Override
	public void updateTick(World world, int x, int y, int z, Random random){
		int[] pos = RotationHelper.rotateXZByDir(-1, 0, world.getBlockMetadata(x, y, z));
		if(!(world.getBlock(x + pos[0], y, z + pos[1]) instanceof BlockGag)){
			world.setBlockToAir(x, y, z);
		}
		if(world.isRemote || RoW.getTrackManager(world) == null)
			return;
		boolean power = world.isBlockIndirectlyGettingPowered(x, y, z)
				|| world.getBlockPowerInput(x, y, z) > 0;
		forceMotor(world, x, y, z, power?1:0);
	}

	public void forceMotor(World world, int x, int y, int z, int power){
		int direction = world.getBlockMetadata(x, y, z);
		int[] s2r = RotationHelper.rotateXZByDir(-2, 2, direction);
		int[] s2l = RotationHelper.rotateXZByDir(2, 2, direction);
		int[] s1r = RotationHelper.rotateXZByDir(-1, 2, direction);
		int[] s1l = RotationHelper.rotateXZByDir(1, 2, direction);
		boolean active = power > 0;
		TileEntityTrackNormal track = null;
		if(world.getBlock(x + s1r[0], y, z + s1r[1]) instanceof BlockTrackNormal){
			track = (TileEntityTrackNormal) world.getTileEntity(x + s1r[0], y, z + s1r[1]);
			if(track != null && track.isSwitchBySize() && track.isSwitch1()){
				if(power > -1)
					track.activated = active;
				else if(power == -1)
					track.activated = !track.activated;
				world.markBlockForUpdate(x + s1r[0], y, z + s1r[1]);
				world.scheduleBlockUpdate(x + s1r[0], y, z + s1r[1], this, 1);
			}
		}else if(world.getBlock(x + s1l[0], y, z + s1l[1]) instanceof BlockTrackNormal){
			track = (TileEntityTrackNormal) world.getTileEntity(x + s1l[0], y, z + s1l[1]);
			if(track != null && track.isSwitchBySize() && track.isSwitch1()){
				if(power > -1)
					track.activated = active;
				else if(power == -1)
					track.activated = !track.activated;
				world.markBlockForUpdate(x + s1l[0], y, z + s1l[1]);
				world.scheduleBlockUpdate(x + s1l[0], y, z + s1l[1], this, 1);
			}
		}else if(world.getBlock(x + s2r[0], y, z + s2r[1]) instanceof BlockTrackNormal){
			track = (TileEntityTrackNormal) world.getTileEntity(x + s2r[0], y, z + s2r[1]);
			if(track != null && track.isSwitchBySize() && track.isSwitch2()){
				if(power > -1)
					track.activated = active;
				else if(power == -1)
					track.activated = !track.activated;
				world.markBlockForUpdate(x + s2r[0], y, z + s2r[1]);
				world.scheduleBlockUpdate(x + s2r[0], y, z + s2r[1], this, 1);
			}
		}else if(world.getBlock(x + s2l[0], y, z + s2l[1]) instanceof BlockTrackNormal){
			track = (TileEntityTrackNormal) world.getTileEntity(x + s2l[0], y, z + s2l[1]);
			if(track != null && track.isSwitchBySize() && track.isSwitch2()){
				if(power > -1)
					track.activated = active;
				else if(power == -1)
					track.activated = !track.activated;
				world.markBlockForUpdate(x + s2l[0], y, z + s2l[1]);
				world.scheduleBlockUpdate(x + s2l[0], y, z + s2l[1], this, 1);
			}
		}
	}

	// Visual

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(IIconRegister register){
		blockIcon = register.registerIcon(getTextureName());
		renderIcon = register.registerIcon("row:tracks_map");
	}

	public IIcon getRenderIcon(){
		return renderIcon;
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
}
