package net.row.stock.tender;

import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWTender;

public class TenderCherepanov extends RoWTender{
	public TenderCherepanov(World par1World){
		super(par1World);
		this.fuelCap = 2500;
		this.bareMass = 20F;
		this.C_drag = 5F;
		this.R_const = 3F;
		this.C_stiction = 178F;
		this.setSize(32F/16F, 32F/16F);
		this.frontCouplerShift = 30F/16;
		this.rearCouplerShift = 30F/16;
		this.stokerPos = new RotativePoint(this, 0F, 16F/16, 16F/16);
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.couplerFrontType = CouplerType.CHER;
		this.couplerRearType = CouplerType.CHER;
	}

	@Override
	public boolean canBeRidden(){
		return false;
	}
}
