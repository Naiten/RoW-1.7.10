package net.row.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import net.row.helpers.RotationHelper;
import net.row.registry.RoWBlocks;
import net.row.stock.core.RoWRollingStock;
import net.row.tileentity.TileEntityPointer;
import net.row.tileentity.TileEntityTrackNormal;

import java.util.List;

public class BlockPointer extends BlockContainer{

	public BlockPointer(boolean mod){
		super(Material.iron);
		setHardness(1.0F);
		setResistance(3F);
		if(mod){
			setLightLevel(0.7F);
			setBlockName("row.blockPointerMod");
			textureName = "row:pointer_lamp";
		}else{
			setBlockName("row.blockPointer");
			textureName = "row:pointer_arrow";
		}
	}

	@Override
	public void setBlockBoundsBasedOnState(IBlockAccess par1, int par2, int par3, int par4){
		TileEntityPointer tile = (TileEntityPointer) par1.getTileEntity(par2, par3, par4);
		int d = tile.dir;
		boolean i = tile.inverted;
		if(d == 0 && !i || d == 2 && i){
			setBlockBounds(0.5F, 0.0F, 0.0F, 1.0F, 13/16F, 1.0F);
		}else if(d == 0 && i || d == 2 && !i){
			setBlockBounds(0F, 0.0F, 0.0F, 0.5F, 13/16F, 1.0F);
		}else if(d == 1 && !i || d == 3 && i){
			setBlockBounds(0F, 0.0F, 0.5F, 1F, 13/16F, 1.0F);
		}else if(d == 1 && i || d == 3 && !i){
			setBlockBounds(0F, 0.0F, 0F, 1F, 13/16F, 0.5F);
		}
	}

	@Override
	public void addCollisionBoxesToList(World world, int i, int j, int k, AxisAlignedBB bb, List list, Entity ent){
		if(!(ent instanceof RoWRollingStock)){
			AxisAlignedBB axisalignedbb1 = this.getCollisionBoundingBoxFromPool(world, i, j, k);
			if(axisalignedbb1 != null && bb.intersectsWith(axisalignedbb1)){
				list.add(axisalignedbb1);
			}
		}
	}

	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer par5EntityPlayer, int par6, float par7, float par8, float par9){
		if(world.isRemote)
			return true;
		TileEntityPointer tilePointer = (TileEntityPointer) world.getTileEntity(x, y, z);
		int[] s = RotationHelper.rotateXZByDir((tilePointer.inverted ? 2 : -2), -1, tilePointer.dir);
		int[] s2 = RotationHelper.rotateXZByDir((tilePointer.inverted ? 2 : -2), -2, tilePointer.dir);
		if(world.getBlock(x + s[0], y, z + s[1]) == RoWBlocks.trackNormal){
			TileEntityTrackNormal tileTrack = (TileEntityTrackNormal) world.getTileEntity(x + s[0], y, z + s[1]);
			if(tileTrack != null && tileTrack.isSwitchBySize() && !tileTrack.hasSwitchmotor){
				tileTrack.activated = !tileTrack.activated;
				world.markBlockForUpdate(x + s[0], y, z + s[1]);
			}
		}else if(world.getBlock(x + s2[0], y, z + s2[1]) == RoWBlocks.trackNormal){
			TileEntityTrackNormal tileTrack = (TileEntityTrackNormal) world.getTileEntity(x + s2[0], y, z + s2[1]);
			if(tileTrack != null && tileTrack.isSwitchBySize() && !tileTrack.hasSwitchmotor){
				tileTrack.activated = !tileTrack.activated;
				world.markBlockForUpdate(x + s2[0], y, z + s2[1]);
			}
		}
		return true;
	}

	@Override
	public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase entity, ItemStack itemstack){
		if(world.isRemote)
			return;
		world.setBlockMetadataWithNotify(x, y, z, getUnlocalizedName().contains("Mod") ? 1 : 0, 0x03);
		int dir = MathHelper.floor_double((double) ((entity.rotationYaw*4F)/360F) + 0.5D) & 3;
		int[] s = RotationHelper.rotateXZByDir(2, -1, dir);
		int[] s2 = RotationHelper.rotateXZByDir(2, -2, dir);
		TileEntityPointer tilePointer = (TileEntityPointer) world.getTileEntity(x, y, z);
		tilePointer.dir = dir;
		if(world.getBlock(x + s[0], y, z + s[1]) == RoWBlocks.trackNormal){
			TileEntityTrackNormal tileTrack = (TileEntityTrackNormal) world.getTileEntity(x + s[0], y, z + s[1]);
			if(tileTrack != null && tileTrack.isSwitch1()){
				tilePointer.inverted = true;
			}
		}else if(world.getBlock(x + s2[0], y, z + s2[1]) == RoWBlocks.trackNormal){
			TileEntityTrackNormal tileTrack = (TileEntityTrackNormal) world.getTileEntity(x + s2[0], y, z + s2[1]);
			if(tileTrack != null && tileTrack.isSwitch2()){
				tilePointer.inverted = true;
			}
		}
	}

	@Override
	public boolean canPlaceBlockAt(World par1World, int par2, int par3, int par4){
		Block block = par1World.getBlock(par2, par3, par4);
		return (block == null || block.isReplaceable(par1World, par2, par3, par4)) && par1World.isSideSolid(par2, par3 - 1, par4, ForgeDirection.UP);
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

	@Override
	public TileEntity createNewTileEntity(World world, int par2){
		return new TileEntityPointer();
	}
}
