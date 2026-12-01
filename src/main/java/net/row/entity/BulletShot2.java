package net.row.entity;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class BulletShot2 extends Entity{
	float strength;
	boolean flame;
	boolean smoke;

	public BulletShot2(World world, float strength, boolean flame, boolean smoke){
		super(world);
		this.strength = strength;
		this.flame = flame;
		this.smoke = smoke;
		this.setSize(0.5F, 0.5F);
		this.entityCollisionReduction = 0.5F;
	}

	public BulletShot2(World par1World){
		this(par1World, 1F, false, true);
	}

	@Override
	public void entityInit(){
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		if(this.isCollided){
			if(!worldObj.isRemote){
				worldObj.newExplosion(this, posX, posY, posZ, strength, flame, smoke);
				setDead();
			}
		}else{
			motionX *= 0.95;
			motionY = motionY*0.95 - 0.03;
			motionZ *= 0.95;
			moveEntity(motionX, motionY, motionZ);
		}
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound nbttagcompound){
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound nbttagcompound){
	}
}
