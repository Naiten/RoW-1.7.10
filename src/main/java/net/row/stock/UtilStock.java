package net.row.stock;

import net.minecraft.entity.Entity;

public class UtilStock{
	public static final float second = 20F; // 1 s1 = Standard Minecraft tick
	public static final float tick = 1/second; // Standard Minecraft tick, s1
	public static final float tick2 = tick * tick; // Standard Minecraft tick squared, s2
	public static final float min = 60F; // 1 minute = 60 seconds
	public static final float hour = 3600F; // 1 hour = 3600 seconds

	public static final float km = 1000F; // 1 kilometer = 1000 meters
	public static final float mi = 1609.344F; // 1 mile = 1609.344 meters

	public static final float tonne = 1000F; // 1 tonne = 1000 kg

	public static final float g = -9.81F; // Gravitational acceleration, m1s-2

	public static float mpti2miph(float mpt){ // m/ti -> mi/h
		return (mpt/tick)*hour/mi;
	}

	public static float mpti2kmph(float mpt){ // m/ti -> km/h
		return (mpt/tick)*hour/km;
	}

	public static float kmph2mpti(float kmph){ // km/h -> m/ti
		return kmph*km/hour*tick;
	}

	public static float mpss2mpt(float mps){ // wtf does this does?
		return mps*tick*tick;
	}

	public static void applyGravitation(Entity entity, float k){
		entity.addVelocity(0, g*tick*k, 0);
	}

	public static void decelerateSimply(Entity entity, float power){
		power = Math.abs(power)%1F;
		multiplyVelocity(entity, power);
	}

	public static void multiplyVelocity(Entity entity, float multiplier){
		entity.motionX *= multiplier;
		entity.motionY *= multiplier;
		entity.motionZ *= multiplier;
	}

	public static void bufferParameters(Entity entity){
		entity.prevDistanceWalkedModified = entity.distanceWalkedModified;
		entity.prevPosX = entity.posX;
		entity.prevPosY = entity.posY;
		entity.prevPosZ = entity.posZ;
		entity.prevRotationPitch = entity.rotationPitch;
		entity.prevRotationYaw = entity.rotationYaw;
	}
}
