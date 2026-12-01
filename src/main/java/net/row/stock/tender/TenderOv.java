package net.row.stock.tender;

import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWTender;

public class TenderOv extends RoWTender{
	public TenderOv(World par1World){
		super(par1World);
		//this.hasBrake = true;
		this.fuelCap = 7000;
		this.bareMass = 33F;
		this.setSize(46F/16F, 54F/16F);
		this.axleShifts = new float[]{1F, 1F};
		this.riderPos = new RotativePoint(this, 0, 28F/16F, 40F/16F);
		this.frontCouplerShift = 51F/16;
		this.rearCouplerShift = 59F/16;
		this.dismountPosRight = new RotativePoint(this, -32F/16F, 16F/16, 64F/16F);
		this.dismountPosLeft = new RotativePoint(this, +32F/16F, 16F/16, 64F/16F);
		this.stokerPos = new RotativePoint(this, 0F, 26F/16, 26F/16);
		this.walkableMinX = -12F/16F;
		this.walkableMinZ = 42F/16F;
		this.walkableMaxX = 12F/16F;
		this.walkableMaxZ = 42F/16F;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{25F/16F, 25F/16F};
		this.label = "O-324";
		this.couplerFrontType = CouplerType.LT_Ov;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}
}
