package net.row.stock.core;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.helpers.RotativePoint;
import net.row.stock.core.plugin.IRSRegulatorA;

public abstract class RoWLocomotiveSteam extends RoWLocomotive implements IRSRegulatorA{
	private int regulator;
	public boolean isRegulatorZeroed;
	public boolean isStokerOn;
	public byte stokerStage;
	public byte stokerStageMax = 10;
	public byte lastWheelQuad;
	public RotativePoint fireboxPos;
	public RotativePoint chimneyPos;
	public RotativePoint whistlePos;
	public RotativePoint steamPosLeft;
	public RotativePoint steamPosRight;
	public String pistonSoundI;
	public String pistonSoundO;

	public RoWLocomotiveSteam(World world){
		super(world);
		this.isStokerOn = false;
		this.fireboxPos = new RotativePoint(this, 0F, 0F, 0F);
		this.chimneyPos = new RotativePoint(this, 0F, 0F, 0F);
		this.whistlePos = new RotativePoint(this, 0F, 0F, 0F);
		this.steamPosLeft = new RotativePoint(this, 0F, 0F, 0F);
		this.steamPosRight = new RotativePoint(this, 0F, 0F, 0F);
	}

	@Override
	public void addLoopingSounds(){
		super.addLoopingSounds();
		RoW.proxy.playSoundFirebox(this);
	}

	@Override
	public boolean interactMount(EntityPlayer player){
		if(canBeRidden() && !player.isSneaking() &&
				(player.ridingEntity == null ||
						player.ridingEntity instanceof EntityCartRider
								&& ((EntityCartRider)player.ridingEntity).parent instanceof RoWTender)){
			seat = new EntityCartRider(this);
			worldObj.spawnEntityInWorld(seat);
			player.mountEntity(seat);
			return true;
		}
		return false;
	}

	@Override
	public void onEntityUpdate(){
		if(getIsRegulatorZeroed())
			if(canRegulatorGoDown())
				regulatorGoDown(30);
			else
				setIsRegulatorZeroed(false);

		if(fuel > 0 && regulator > 0){
			byte wheelQuad;
			if(wheelAngle[0] < -90F){
				wheelQuad = 0;
			}else if(wheelAngle[0] < 0F && wheelAngle[0] > -90F){
				wheelQuad = 1;
			}else if(wheelAngle[0] < 90F && wheelAngle[0] > 0F){
				wheelQuad = 2;
			}else{
				wheelQuad = 3;
			}

			if(wheelQuad != lastWheelQuad){
				if(!worldObj.isRemote){
					if(this.projectedSpeed > 2){
						if(lastWheelQuad%2 != 0){
							worldObj.playSoundAtEntity(this, "row:" + pistonSoundO, 3F, 1.0F + 0.5F*Math.abs(reverse)/2048);
						}
					}else{
						worldObj.playSoundAtEntity(this, "row:" + (lastWheelQuad%2 == 0 ? pistonSoundI : pistonSoundO), 3F, 1.0F + 0.5F*Math.abs(reverse)/2048);
					}
				}else{
					processPistonFxs(wheelQuad, lastWheelQuad);
				}
				lastWheelQuad = wheelQuad;
			}
		}

		if(isStokerOn && stokerStage < stokerStageMax)
			stokerStage++;
		if(!isStokerOn && stokerStage > 0)
			stokerStage--;
		if(false && worldObj.isRemote){
			worldObj.spawnParticle("flame",
					fireboxPos.getX(), fireboxPos.getY(), fireboxPos.getZ(), 0.0D, 0.0D, 0.0D);
		}
		super.onEntityUpdate();
	}

	@Override
	public void updateRotatives(){
		super.updateRotatives();
		fireboxPos.onUpdate();
		chimneyPos.onUpdate();
		whistlePos.onUpdate();
		steamPosLeft.onUpdate();
		steamPosRight.onUpdate();
	}

	@Override
	public int getRegulatorMax(){
		return 180;
	}

	@Override
	public int getRegulator(){
		return regulator;
	}

	@Override
	public void setRegulator(int r){
		regulator = r;
	}

	@Override
	public boolean getIsRegulatorZeroed(){
		return isRegulatorZeroed;
	}

	@Override
	public void setIsRegulatorZeroed(boolean b){
		isRegulatorZeroed = b;
	}

	@SideOnly(Side.CLIENT)
	public void spawnWhistleFx(){
		if(hornStage > 20){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, whistlePos.getX(), whistlePos.getY(), whistlePos.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@SideOnly(Side.CLIENT)
	public abstract void spawnPistonFxLeft();

	@SideOnly(Side.CLIENT)
	public abstract void spawnPistonFxRight();

	public abstract void processPistonFxs(byte wheelQuad, byte lastWheelQuad);

	@Override
	public void readFromNBT(NBTTagCompound tag){
		super.readFromNBT(tag);
		isStokerOn = tag.getBoolean("isStokerOn");
		stokerStage = tag.getByte("stokerStage");
	}

	@Override
	public void writeToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
		tag.setBoolean("isStokerOn", isStokerOn);
		tag.setByte("stokerStage", stokerStage);
	}
}