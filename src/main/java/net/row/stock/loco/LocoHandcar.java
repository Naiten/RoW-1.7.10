package net.row.stock.loco;

import net.minecraft.world.World;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWLocomotive;

public class LocoHandcar extends RoWLocomotive{
	public LocoHandcar(World par1World){
		super(par1World);
		this.setSize(32F/16F, 32F/16F);
		this.riderPos = new RotativePoint(this, 0F, 19F/16F, -20F/16F);
		this.dismountPosRight = new RotativePoint(this, -24F/16, 16F/16F, -20F/16F);
		this.dismountPosLeft = new RotativePoint(this, +24F/16, 16F/16F, -20F/16F);
		this.walkableMinX = -5F/16;
		this.walkableMinZ = -20F/16F;
		this.walkableMaxX = +5F/16;
		this.walkableMaxZ = -20F/16F;
		this.dismountLimit = 4F/16;
		this.maxForce = 5F;
		this.releaseSpeed = 0.09F;
		this.forceScale = 8F;
		this.bareMass = 0.5F;
		this.fuelCap = 1;
		this.wheelRadius = new float[]{12F/16F, -4F*8F/16F};
		this.wheelAngle = new float[]{0, 0};
	}

	@Override
	public void addLoopingSounds(){
		RoW.proxy.playSoundSkirr(this);
	}

	@Override
	public void onEntityUpdate(){
		fuel = 1;
		if(zeroReverse){
			reverse = 0;
		}else if(worldObj.isRemote){
			for(Object entity : worldObj.getEntitiesWithinAABB(EntityCartRider.class, boundingBox.expand(2, 2, 2))){
				if(equals(((EntityCartRider) entity).parent)){
					EntityCartRider cartRiderEntity = ((EntityCartRider) entity);
					if(cartRiderEntity.riddenByEntity == null){
						zeroReverse = true;
					}/*else if(cartRiderEntity.riddenByEntity instanceof EntityPlayer){
						if(reverse != 0 && this.ticksExisted%1000 == 0){
							EntityPlayer player = (EntityPlayer) cartRiderEntity.riddenByEntity;
							if(!player.capabilities.isCreativeMode){
								player.getFoodStats().setFoodLevel(player.getFoodStats().getFoodLevel() - 1);
							}
						}
					}*/
				}
			}
		}
		super.onEntityUpdate();
	}

	@Override
	public void spawnWhistleFx(){
	}

	@Override
	public void spawnFx(){
	}
}
