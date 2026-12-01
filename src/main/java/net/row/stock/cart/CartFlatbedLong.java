package net.row.stock.cart;

import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWRollingStock;

public class CartFlatbedLong extends RoWRollingStock{

	public CartFlatbedLong(World par1World){
		super(par1World);
		this.setSize(46F/16F, 60F/16F);
		this.bareMass = 10F;
		this.frontCouplerShift = 85F/16;
		this.rearCouplerShift = 85F/16;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{88F/16F};
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}

	@Override
	public boolean canBeRidden(){
		return false;
	}
}