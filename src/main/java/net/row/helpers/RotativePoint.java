package net.row.helpers;

import net.minecraft.entity.Entity;

public class RotativePoint{

	Entity carrier;
	float relX;
	float relY;
	float relZ;
	float posX;
	float posY;
	float posZ;
	float absX;
	float absY;
	float absZ;
	float azimuth;
	float zenith;
	boolean followZenith;

	public RotativePoint(Entity entity, float relativeX, float relativeY, float relativeZ){
		if(entity != null)
			this.carrier = entity;
		this.relX = relativeX;
		this.relY = relativeY;
		this.relZ = relativeZ;
		this.azimuth = 0;
		this.zenith = 0;
		this.followZenith = false;
	}

	public void onUpdate(){
		float radius = (float) Math.sqrt(relX*relX + relY*relY + relZ*relZ);
		azimuth = (float) (Math.atan2(relZ, relX));
		zenith = (float) (Math.atan2(relY, Math.sqrt(relX*relX + relZ*relZ)));
		if(this.carrier != null){
			this.posX = (float) carrier.posX;
			this.posY = (float) carrier.posY;
			this.posZ = (float) carrier.posZ;
			azimuth = (float) (Math.atan2(relZ, relX) + Math.toRadians(carrier.rotationYaw));
			if(followZenith)
				zenith = (float) (Math.atan2(relY, Math.sqrt(relX*relX + relZ*relZ)) + Math.toRadians(carrier.rotationPitch));
		}
		this.absX = (float) (this.posX + radius*Math.cos(azimuth)*Math.cos(zenith));
		this.absY = (float) (this.posY + radius*Math.sin(zenith));
		this.absZ = (float) (this.posZ + radius*Math.sin(azimuth)*Math.cos(zenith));
	}

	public void setPosition(float x, float y, float z){
		this.posX = x;
		this.posY = y;
		this.posZ = z;
	}

	public float getX(){
		return absX;
	}

	public float getY(){
		return absY;
	}

	public float getZ(){
		return absZ;
	}

	public float getRelX(){
		return relX;
	}

	public float getRelY(){
		return relY;
	}

	public float getRelZ(){
		return relZ;
	}

	public void setRelX(float rX){
		this.relX = rX;
	}

	public void setRelY(float rY){
		this.relY = rY;
	}

	public void setRelZ(float rZ){
		this.relZ = rZ;
	}

	public void setFollowZenith(boolean bool){
		this.followZenith = bool;
	}
}
