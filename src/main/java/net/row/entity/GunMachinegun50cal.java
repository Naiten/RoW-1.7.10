package net.row.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.helpers.RotativePoint;
import net.row.network.PacketMovement;
import net.row.registry.RoWConfig;

public class GunMachinegun50cal extends Entity{

	//public float barrelYaw;
	public final RotativePoint riderPos;
	public final RotativePoint muzzlePos;
	public boolean shouldShoot;
	public byte shootingStage;

	public GunMachinegun50cal(World par1World){
		super(par1World);
		this.setSize(0.5F, 1.0F);
		this.entityCollisionReduction = 1F;
		this.setSize(16F/16F, 32F/16F);
		this.riderPos = new RotativePoint(this, 0F, 26F/16F, -1.2F);
		this.muzzlePos = new RotativePoint(this, 0F, 0F, 1.5F);
		this.muzzlePos.setFollowZenith(true);
		this.shouldShoot = false;
		this.shootingStage = 0;
	}

	@Override
	public void entityInit(){
	}

	@Override
	public boolean attackEntityFrom(DamageSource par1DamageSource, float par2){
		if(!this.worldObj.isRemote){
			if(par1DamageSource.getEntity() instanceof EntityPlayer){
				EntityPlayer entityplayer = (EntityPlayer) par1DamageSource.getEntity();
				if(entityplayer.isSneaking()){
					setDead();
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		super.interactFirst(player);
		if(!player.equals(this.riddenByEntity)){
			if(!this.worldObj.isRemote){
				player.mountEntity(this);
				return true;
			}
		}else if((RoWConfig.allowBlankShooting || RoWConfig.allowServiceShooting)){
			shouldShoot = true;
			return true;
		}
		return false;
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		//Just started shooting
		if(shootingStage == 0 && shouldShoot){
			if(worldObj.isRemote){
				if(RoWConfig.allowBlankShooting)
					for(byte i = 0; i < 23; i++){
						worldObj.spawnParticle("explode", muzzlePos.getX(), muzzlePos.getY() + 22F/16F, muzzlePos.getZ(), 0, 0, 0);
					}
			}else{
				if(RoWConfig.allowBlankShooting)
					worldObj.playSoundAtEntity(this, "row:shot_mg", 1.0F, 1.0F);
				if(RoWConfig.allowServiceShooting){
					BulletShot2 shot = new BulletShot2(worldObj, 0.5F, false, true);
					float v = 4F;
					shot.addVelocity(v*(muzzlePos.getX() - posX)/1.5F + Math.random()*0.1F - 0.05F, v*(muzzlePos.getY() - posY)/1.5F + Math.random()
							*0.1F - 0.05F, v*(muzzlePos.getZ() - posZ)/1.5F + Math.random()*0.1F - 0.05F);
					shot.setLocationAndAngles(muzzlePos.getX(), muzzlePos.getY() + 22F/16F, muzzlePos.getZ(), 0.0F, 0.0F);
					worldObj.spawnEntityInWorld(shot);
				}
			}
		}

		//perform cooldown operations.
		if(shouldShoot){
			if(shootingStage <= 4){
				++shootingStage;
			}else{
				shootingStage = 0;
				shouldShoot = false;
			}
		}else{
			if(shootingStage > 0){
				--shootingStage;
			}
		}

		//Rotate cannon if needed.
		if(this.riddenByEntity instanceof EntityLivingBase){
			if(worldObj.isRemote){
				float newYaw = (rotationYaw - ((EntityLivingBase) riddenByEntity).moveStrafing)%360;
				float newPitch = rotationPitch - ((EntityLivingBase) riddenByEntity).moveForward *(RoWConfig.invertCannonYAxis ?-1F:1F);
				newPitch = Math.max(Math.min(newPitch, 50), -45);
				RoW.network.sendToServer(new PacketMovement(getEntityId(), newYaw, newPitch));
				riddenByEntity.rotationYaw += newYaw - rotationYaw;
				rotationYaw = newYaw;
				rotationPitch = newPitch;
			}
			muzzlePos.onUpdate();
			riderPos.onUpdate();
			riddenByEntity.setPosition(riderPos.getX(), riderPos.getY(), riderPos.getZ());
		}
	}

	@Override
	public void updateRiderPosition(){
		if(riddenByEntity != null){
			riderPos.onUpdate();
			riddenByEntity.setPosition(riderPos.getX(), riderPos.getY(), riderPos.getZ());
		}
	}

	@Override
	public boolean shouldRiderSit(){
		return false;
	}

	@Override
	public double getMountedYOffset(){
		return 0;
	}

	@Override
	public boolean canRiderInteract(){
		return true;
	}

	@Override
	public boolean canBeCollidedWith(){
		return true;
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound nbttagcompound){
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound nbttagcompound){
	}
}
