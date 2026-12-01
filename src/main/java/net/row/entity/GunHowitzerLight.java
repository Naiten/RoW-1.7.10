package net.row.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.helpers.RotativePoint;
import net.row.network.PacketMovement;
import net.row.registry.RoWConfig;
import net.row.registry.RoWItems;

public class GunHowitzerLight extends Entity{
	//public float baseYaw;
	public final RotativePoint riderPos;
	public final RotativePoint muzzlePos;
	public boolean shouldShoot;
	public byte shootingStage;
	public byte shootingStageMax = 20;
	static final float explosionDisperse = 0.27F;

	public GunHowitzerLight(World par1World){
		super(par1World);
		this.setSize(0.5F, 1.0F);
		this.entityCollisionReduction = 1F;
		this.setSize(16F/16F, 32F/16F);
		this.riderPos = new RotativePoint(this, 0.5F, 26F/16F, -1.2F);
		this.muzzlePos = new RotativePoint(this, 0F, 0F, 1.5F);
		this.muzzlePos.setFollowZenith(true);
		this.shouldShoot = false;
		this.shootingStage = 0;
		//this.baseYaw = 0.0F;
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
					if(!entityplayer.capabilities.isCreativeMode){
						EntityItem ei = new EntityItem(worldObj, posX, posY + 8F/16, posZ,
								new ItemStack(RoWItems.itemHowitzer));
						worldObj.spawnEntityInWorld(ei);
					}
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		super.interactFirst(player);
		if(!player.equals(riddenByEntity)){
			if(!worldObj.isRemote){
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
					worldObj.playSoundAtEntity(this, "row:shot_howitzer", 1.0F, 1.0F);
				if(RoWConfig.allowServiceShooting){
					float strength = (float) (RoWConfig.howitzerStrength*((1 - explosionDisperse/2F) + Math.random()*explosionDisperse));
					BulletShot2 shot = new BulletShot2(worldObj, strength, false, true);
					float v = 3F;
					shot.addVelocity(v*(muzzlePos.getX() - posX)/1.5F + Math.random()*0.1F - 0.05F, v*(muzzlePos.getY() - posY)/1.5F + Math.random()
							*0.1F - 0.05F, v*(muzzlePos.getZ() - posZ)/1.5F + Math.random()*0.1F - 0.05F);
					shot.setLocationAndAngles(muzzlePos.getX(), muzzlePos.getY() + 22F/16F, muzzlePos.getZ(), 0.0F, 0.0F);
					worldObj.spawnEntityInWorld(shot);
				}
			}
		}

		//perform cooldown operations.
		if(shouldShoot){
			if(shootingStage <= shootingStageMax){
				++shootingStage;
			}else{
				shootingStage = 0;
				shouldShoot = false;
			}
		}
		//Rotate cannon if needed.
		if(riddenByEntity instanceof EntityLivingBase){
			if(worldObj.isRemote){
				float newYaw = (rotationYaw - ((EntityLivingBase) riddenByEntity).moveStrafing)%360;
				float newPitch = rotationPitch - ((EntityLivingBase) riddenByEntity).moveForward*(RoWConfig.invertCannonYAxis ? -1F : 1F);
				newPitch = Math.max(Math.min(newPitch, 45), -15);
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

	public void setBaseYaw(float y){
		//baseYaw = y;
	}

	@Override
	public void updateRiderPosition(){
		if(this.riddenByEntity != null){
			this.riderPos.onUpdate();
			this.riddenByEntity.setPosition(this.riderPos.getX(), this.riderPos.getY(), this.riderPos.getZ());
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
	protected void readEntityFromNBT(NBTTagCompound tag){
		//setBaseYaw(tag.getFloat("baseYaw"));
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
		//tag.setFloat("baseYaw", baseYaw);
	}
}
