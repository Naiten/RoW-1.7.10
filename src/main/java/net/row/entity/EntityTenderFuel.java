package net.row.entity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.row.stock.core.RoWLocomotiveSteam;
import net.row.stock.core.RoWTender;

public class EntityTenderFuel extends EntityItem{
	RoWTender tender;
	RoWLocomotiveSteam loco;

	public EntityTenderFuel(World world){
		super(world);
	}

	public EntityTenderFuel(World world, RoWTender tender, RoWLocomotiveSteam loco, ItemStack stack){
		//super(world);
		super(world,
				tender.stokerPos.getX(),
				tender.stokerPos.getY(),
				tender.stokerPos.getZ(),
				stack);
		setEntityItemStack(stack);
		this.tender = tender;
		this.loco = loco;
		this.lifespan = 15;
	}

	@Override
	public void onUpdate(){
		if(getEntityItem() == null || tender == null || tender.isDead
				|| loco == null || loco.isDead || age >= lifespan){
			setDead();
		}
		++age;
		prevPosX = posX;
		prevPosY = posY;
		prevPosZ = posZ;
		setVelocity(0F, 0F, 0F);
		if(tender != null && loco != null){
			if(tender.stokerPos != null && loco.fireboxPos != null){
				float progress = 1F*age/lifespan;
				setPosition(
						tender.stokerPos.getX() + progress*(loco.fireboxPos.getX() - tender.stokerPos.getX()),
						tender.stokerPos.getY() + progress*(loco.fireboxPos.getY() - tender.stokerPos.getY()),
						tender.stokerPos.getZ() + progress*(loco.fireboxPos.getZ() - tender.stokerPos.getZ())
				);
				return;
			}
		}
	}

	@Override
	public void onEntityUpdate(){
	}

	@Override
	public void setPositionAndRotation(double x, double y, double z, float yaw, float pitch){
	}

	@SideOnly(Side.CLIENT)
	public void setPositionAndRotation2(double x, double y, double z, float yaw, float pitch, int par){
	}

	@Override
	public void moveEntity(double x, double y, double z){
	}

	@Override
	public void moveFlying(float x, float y, float z){
	}

	@Override
	public boolean canBeCollidedWith(){
		return false;
	}

	@Override
	public void readEntityFromNBT(NBTTagCompound tag){
		super.readEntityFromNBT(tag);
	}

	@Override
	public void writeEntityToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
	}

	@Override
	public boolean combineItems(EntityItem entityItem){
		return false;
	}

	@Override
	public boolean handleWaterMovement(){
		return false;
	}

	@Override
	protected void dealFireDamage(int amount){
	}

	@Override
	public boolean attackEntityFrom(DamageSource source, float amount){
		return false;
	}

	@Override
	public void onCollideWithPlayer(EntityPlayer player){
	}

	@Override
	public boolean canAttackWithItem(){
		return false;
	}

	@Override
	public void travelToDimension(int id){
		kill();
	}
}
