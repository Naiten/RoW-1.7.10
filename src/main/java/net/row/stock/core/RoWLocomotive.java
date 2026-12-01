package net.row.stock.core;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.row.registry.RoWConfig;
import net.row.stock.UtilStock;
import net.row.stock.core.plugin.IRSCompressor;
import net.row.stock.core.plugin.IRSRegulatorA;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.core.plugin.IRSReverseD3;

import java.util.Map;

public abstract class RoWLocomotive extends RoWRollingStock{
	public boolean zeroReverse;
	public byte hornStage;
	public int reversePrev;
	public int reverse;
	public float fxChance;
	public float fuelChance;
	public float maxForce; // kN
	public float releaseSpeed; // m per tick
	public float forceScale;
	public float forceOrder;
	public float[] effortPol;
	public String hornSound;
	public static final float maxReverse = 300F;

	public RoWLocomotive(World world){
		super(world);
		this.hasBrake = true;
		this.isBrakeOn = true;
		this.fxChance = 0.35F;
		this.fuelChance = 0.99F;
		this.maxForce = 4F;
		this.releaseSpeed = 0.2F;
		this.forceScale = 15F;
		this.forceOrder = 2F;
		this.effortPol = new float[]{-0.04399F, 7.685F, -524.3F, 15222F};
	}

	public static final float motionError = 1e-3F;

	@Override
	public void onEntityUpdate(){
		reversePrev = reverse;
		if(zeroReverse){
			if(reverse >= 1){
				reverse--;
			}else if(reverse <= -1){
				reverse++;
			}else{
				zeroReverse = false;
			}
		}
		if(hornStage > 1)
			hornStage--;
		else{
			hornStage = 0;
		}
		if(worldObj.isRemote)
			spawnWhistleFx();
		if(this instanceof IRSCompressor)
			((IRSCompressor) this).runCompressor(fuel > 0, 1.7F);

		//Map<RoWRollingStock, Integer> trainData = getStockInTrain();
		float trainMass = 0;
		//byte numberLocos = 0;
		for(RoWRollingStock stock : trainData.keySet()){
			trainMass += stock.workingMass;
			/*if(stock instanceof RoWLocomotive && stock.fuel > 0 && !stock.isBrakeOn){
				++numberLocos;
			}*/
		}
		float addedMotion = 0F;
		if(fuel > 0){
			int decrement = 1;
			if(this instanceof IRSRegulatorD5) decrement = ((IRSRegulatorD5) this).getRegulator().ordinal();
			if(Math.random() < fuelChance)
				fuel -= decrement;
			//projectMotion();
			addedMotion = UtilStock.tick2*getForceAvailable()/trainMass;
			//System.out.println(getForceAvailable());
			/*if(worldObj.isRemote)
				System.out.println("cl " + addedMotion);
			else
				System.out.println("sv " + addedMotion);
*/
			if(worldObj.isRemote){
				spawnFx();
			}
		}else
			fuel = 0;
		for(Map.Entry<RoWRollingStock, Integer> entry : trainData.entrySet()){
			entry.getKey().applyForwardMotion(addedMotion*entry.getValue());
			/*if(worldObj.isRemote){
				System.out.println("cl " + trainData.size());
			}else{
				System.out.println("sv " + trainData.size());
			}*/
			//if(addedMotion > 0.001F)
			//System.out.println("S" + trainData.size());
			//stock.updateBrakes();
		}
		/*if(worldObj.isRemote)
			System.out.println("cl " + String.format("%.5f, %.5f, %.5f", motionX, motionY, motionZ));
		else
			System.out.println("sv " + String.format("%.5f, %.5f, %.5f", motionX, motionY, motionZ));*/
		super.onEntityUpdate();
	}

	public float getForceAvailable(){
		return Math.min(Math.abs(getForceByControls()), getForceBySpeed())*Math.signum(getForceByControls());
	}

	public float getForceByControls(){
		if((reverse != 0 || (this instanceof IRSReverseD3 && ((IRSReverseD3) this).getReverse() != IRSReverseD3.EnumReserveP3.NEUTRAL))){
			float rev = reverse/maxReverse;
			float reg = 1F;
			if(this instanceof IRSReverseD3)
				rev = ((IRSReverseD3) this).getReverse().ordinal() - 1F;
			if(this instanceof IRSRegulatorD5)
				reg = ((IRSRegulatorD5) this).getRegulator().ordinal()/5F;
			if(this instanceof IRSRegulatorA)
				reg = ((IRSRegulatorA) this).getRegulator()/(float) ((IRSRegulatorA) this).getRegulatorMax();
			return (float) (maxForce*Math.pow(reg, 0.5F)*rev*RoWConfig.tractiveEffortMult);
		}
		return 0F;
	}

	public float getForceBySpeed(){
		float speed = (float) Math.abs(projectedSpeed);
		if(speed < releaseSpeed)
			return maxForce;
		return MathHelper.clamp_float(
				(float) (maxForce - forceScale*Math.pow(speed - releaseSpeed, 1/forceOrder)),
				0F, maxForce);
	}

	@SideOnly(Side.CLIENT)
	public abstract void spawnFx();

	@SideOnly(Side.CLIENT)
	public abstract void spawnWhistleFx();

	@Override
	public boolean canRiderInteract(){
		return true;
	}

	@Override
	public void readFromNBT(NBTTagCompound tag){
		super.readFromNBT(tag);
		reverse = tag.getInteger("reverse");
		zeroReverse = tag.getBoolean("zero_reverse");
	}

	@Override
	public void writeToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
		tag.setInteger("reverse", reverse);
		tag.setBoolean("zero_reverse", zeroReverse);
	}
}