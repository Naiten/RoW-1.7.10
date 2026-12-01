package net.row.stock.cart;

import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWRollingStock;

public class CartIII2L12 extends RoWRollingStock{

	public CartIII2L12(World par1World){
		super(par1World);
		this.hasLight = true;
		this.bareMass = 15F;
		this.C_drag = 5F;
		this.R_const = 11.98F; //25.98 initially
		this.C_stiction = 290F;
		this.setSize(46F/16F, 60F/16F);
		this.riderPos = new RotativePoint(this, 0, 28F/16F, 0);
		this.lightsPos = new RotativePoint(this, 0, 20/16F, 0);
		this.frontCouplerShift = 109F/16;
		this.rearCouplerShift = 109F/16;
		this.dismountPosRight = new RotativePoint(this, -32F/16F, 16F/16, 90F/16F);
		this.dismountPosLeft = new RotativePoint(this, +32F/16F, 16F/16, 90F/16F);
		this.walkableMinX = -2F/16F;
		this.walkableMaxX = 2F/16F;
		this.walkableMinZ = -75F/16F;
		this.walkableMaxZ = 75F/16F;
		this.dismountLimit = 1.5F/16;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{112F/16F};
		this.colourPrimary = colours[10];
		this.colourSecondary = colours[1];
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}
}
