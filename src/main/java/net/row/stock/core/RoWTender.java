package net.row.stock.core;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.entity.EntityTenderFuel;
import net.row.helpers.RotativePoint;
import net.row.network.PacketFuel;
import net.row.registry.RoWConfig;

public abstract class RoWTender extends RoWRollingStock{

	public RotativePoint stokerPos;

	public RoWTender(World par1World){
		super(par1World);
		this.stokerPos = new RotativePoint(this, 0F, 0F, 0F);
	}

	@Override
	public boolean interactMount(EntityPlayer player){
		if(canBeRidden() && !player.isSneaking() &&
				(player.ridingEntity == null ||
						player.ridingEntity instanceof EntityCartRider
								&& ((EntityCartRider) player.ridingEntity).parent instanceof RoWLocomotiveSteam)){
			seat = new EntityCartRider(this);
			worldObj.spawnEntityInWorld(seat);
			player.mountEntity(seat);
			return true;
		}
		return false;
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		if(couplerFrontCart instanceof RoWLocomotiveSteam){
			RoWLocomotiveSteam loco = (RoWLocomotiveSteam) couplerFrontCart;
			int fuelTransfer = Math.min(Math.min(loco.fuelCap - loco.fuel, 3), fuel);
			if(fuelTransfer > 0 && loco.isStokerOn){
				fuel -= fuelTransfer;
				loco.fuel += fuelTransfer;
				if(worldObj.isRemote && ticksExisted % 2 == 0){
					EntityTenderFuel piece = new EntityTenderFuel(worldObj, this, loco, new ItemStack(Items.coal));
					piece.setPosition(
							stokerPos.getX(),
							stokerPos.getY(),
							stokerPos.getZ()
					);
					worldObj.spawnEntityInWorld(piece);
				}
				if(!worldObj.isRemote && ticksExisted % 20 * 5 == 0){
					RoW.network.sendToAll(new PacketFuel(getEntityId(), fuel));
					RoW.network.sendToAll(new PacketFuel(loco.getEntityId(), loco.fuel));
				}
				if(false && worldObj.isRemote){
					worldObj.spawnParticle("flame",
							stokerPos.getX(), stokerPos.getY(), stokerPos.getZ(), 0.0D, 0.0D, 0.0D);
				}
			}
		}
	}

	@Override
	public void updateRotatives(){
		super.updateRotatives();
		stokerPos.onUpdate();
	}

	@Override
	public void applyEntityCollision(Entity entity){
		super.applyEntityCollision(entity);
		if(!worldObj.isRemote && entity instanceof EntityItem){
			ItemStack stack = ((EntityItem) entity).getEntityItem();
			if(stack.getItem().equals(Items.coal) && (entity.posY - posY) > height*0.8F){
				int possibleIntake = (int) Math.ceil((fuelCap - fuel)*1F/RoWConfig.coalFuelValue);
				int coalPiecesTaken = Math.min(possibleIntake, stack.stackSize);
				fuel += coalPiecesTaken*RoWConfig.coalFuelValue;
				RoW.network.sendToAll(new PacketFuel(getEntityId(), fuel));
				stack.stackSize -= coalPiecesTaken;
				if(stack.stackSize <= 0){
					entity.setDead();
				}
			}
		}
	}
}
