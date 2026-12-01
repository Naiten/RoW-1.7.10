package net.row.stock.cart;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.registry.RoWItems;
import net.row.stock.core.RoWRollingStock;

public class CartNT extends RoWRollingStock{
	public int fuelType;

	public CartNT(World par1World){
		super(par1World);
		//this.hasBrake = true;
		this.bareMass = 10F;
		this.fuelCap = 96000;
		this.setSize(46F/16F, 60F/16F);
		this.riderPos = new RotativePoint(this, -19F/16F, 26F/16F, 45F/16F);
		this.frontCouplerShift = 63F/16;
		this.rearCouplerShift = 63F/16;
		this.dismountPosRight = new RotativePoint(this, -37F/16, 16F/16, 46F/16F);
		this.walkableMinX = -19F/16F;
		this.walkableMaxX = -19F/16F;
		this.walkableMinZ = 45F/16F;
		this.walkableMaxZ = 45F/16F;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{60F/16F};
		this.colourPrimary = colours[14];
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}

	@Override
	public boolean canBeRidden(){
		return modified == 1;
	}

	@Override
	public void readFromNBT(NBTTagCompound tag){
		super.readFromNBT(tag);
		fuelType = tag.getInteger("fuelType");
	}

	@Override
	public void writeToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
		tag.setInteger("fuelType", fuelType);
	}

	@Override
	public ItemStack getDrops(){
		return new ItemStack(RoWItems.itemStock, 1, 9 + modified);
	}
}
