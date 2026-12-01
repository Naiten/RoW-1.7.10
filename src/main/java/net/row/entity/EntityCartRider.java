package net.row.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.helpers.RotativePoint;
import net.row.network.PacketMovement;
import net.row.network.PacketRequestServerNBTData;
import net.row.stock.core.RoWRollingStock;

public class EntityCartRider extends Entity{
	public String parentUUID;
	public RoWRollingStock parent;
	public RotativePoint riderPos;
	public float mountHeight;

	public EntityCartRider(World world){
		super(world);
		this.setSize(0F, 0F);
	}

	public EntityCartRider(World world, float f1){
		super(world);
		this.setSize(0F, 0F);
		this.mountHeight = f1;
	}

	public EntityCartRider(RoWRollingStock parent){
		this(parent.worldObj, 0);
		this.parentUUID = parent.UUID;
		this.parent = parent;
		this.riderPos = new RotativePoint(this, parent.riderPos.getRelX(), parent.riderPos.getRelY(), parent.riderPos.getRelZ());
		this.riderPos.setFollowZenith(true);
		this.setPositionAndRotation(parent.posX, parent.posY, parent.posZ, parent.rotationYaw, parent.rotationPitch);
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		if(riddenByEntity == null && ticksExisted > 100){
			setDead();
		}else if(parent == null){
			if(worldObj.isRemote && parentUUID == null){
				RoW.network.sendToServer(new PacketRequestServerNBTData(getEntityId()));
				return;
			}
			if(ticksExisted > 100){
				setDead();
			}else{
				for(int i = 0; i < worldObj.loadedEntityList.size(); ++i){
					Entity entity = (Entity) worldObj.loadedEntityList.get(i);
					if(entity instanceof RoWRollingStock){
						if(((RoWRollingStock) entity).UUID.equals(parentUUID)){
							parent = (RoWRollingStock) entity;
						}
					}
				}
			}
		}else if(parent.isDead){
			setDead();
		}else{
			setPositionAndRotation(parent.posX, parent.posY, parent.posZ, parent.rotationYaw, -parent.rotationPitch);
			if(riderPos == null){
				riderPos = new RotativePoint(this, parent.riderPos.getRelX(), parent.riderPos.getRelY(), parent.riderPos.getRelZ());
				riderPos.setFollowZenith(true);
			}
			riderPos.onUpdate();
			if(worldObj.isRemote){
				processRiderMove();
			}
		}
	}

	public void processRiderMove(){
		if(riddenByEntity instanceof EntityLivingBase){
			if(((EntityLivingBase) riddenByEntity).moveForward != 0 || ((EntityLivingBase) riddenByEntity).moveStrafing != 0){
				float rmm = 0.13F;
				float riderMoveForward = ((EntityLivingBase) riddenByEntity).moveForward*rmm;
				float riderMoveStrafing = ((EntityLivingBase) riddenByEntity).moveStrafing*rmm;
				float riderMoveCos = (float) Math.cos(Math.toRadians(riddenByEntity.rotationYaw - rotationYaw));
				float riderMoveSin = (float) Math.sin(Math.toRadians(riddenByEntity.rotationYaw - rotationYaw));

				float relX = riderPos.getRelX() - riderMoveSin*riderMoveForward + riderMoveCos*riderMoveStrafing;
				float relZ = riderPos.getRelZ() + riderMoveCos*riderMoveForward + riderMoveSin*riderMoveStrafing;
				if(relX < parent.walkableMinX){relX = parent.walkableMinX;}
				if(relX > parent.walkableMaxX){relX = parent.walkableMaxX;}
				if(relZ < parent.walkableMinZ){relZ = parent.walkableMinZ;}
				if(relZ > parent.walkableMaxZ){relZ = parent.walkableMaxZ;}
				RoW.network.sendToServer(new PacketMovement(getEntityId(), relX, relZ));
			}
		}
	}

	@Override
	public void updateRiderPosition(){
		if(riddenByEntity != null && parent != null && riderPos != null){
			riddenByEntity.setPosition(riderPos.getX(), riderPos.getY() + parent.getMountedYOffset() + this.getMountedYOffset() + riddenByEntity.getYOffset(), riderPos.getZ());
			riddenByEntity.rotationYaw += (parent.rotationYaw - parent.prevRotationYaw);
			if(riddenByEntity instanceof GunHowitzerLight){
				riddenByEntity.rotationYaw = parent.rotationYaw;
			}
		}
	}

	@Override
	public boolean shouldRiderSit(){
		return false;
	}

	@Override
	public double getMountedYOffset(){
		return mountHeight;
	}

	@Override
	public void readFromNBT(NBTTagCompound nbttagcompound){
		super.readFromNBT(nbttagcompound);
		parentUUID = nbttagcompound.getString("parentUUID");
		mountHeight = nbttagcompound.getFloat("mountHeight");
	}

	@Override
	public void writeToNBT(NBTTagCompound nbttagcompound){
		super.writeToNBT(nbttagcompound);
		nbttagcompound.setString("parentUUID", parentUUID);
		nbttagcompound.setFloat("mountHeight", mountHeight);
	}

	protected void entityInit(){
	}

	protected void readEntityFromNBT(NBTTagCompound p_70037_1_){
	}

	protected void writeEntityToNBT(NBTTagCompound p_70014_1_){
	}
}
