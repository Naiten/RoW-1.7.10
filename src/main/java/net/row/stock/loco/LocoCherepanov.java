package net.row.stock.loco;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.renderer.particle.ParticleSmokePuff;
import net.row.stock.core.RoWLocomotiveSteam;

public class LocoCherepanov extends RoWLocomotiveSteam{
	public LocoCherepanov(World par1World){
		super(par1World);
		this.setSize(32F/16F, 32F/16F);
		this.bareMass = 10F;
		this.maxForce = 15F;
		this.releaseSpeed = 0.09F;
		this.forceScale = 15F;
		this.forceOrder = 3;
		this.fuelCap = 170;
		this.fuelChance = 0.42F;
		this.C_drag = 5F;
		this.R_const = 3F;
		this.C_stiction = 178F;
		this.riderPos = new RotativePoint(this, 0F, 20F/16F, -28F/16F);
		this.chimneyPos = new RotativePoint(this, 0F, 66/16F, 24F/16F);
		this.whistlePos = new RotativePoint(this, 0, 40/16F, 0/16F);
		this.fireboxPos = new RotativePoint(this, 0, 16/16F, -19/16F);
		this.steamPosLeft = new RotativePoint(this, 10F/16F, 10/16F, 20F/16F);
		this.steamPosRight = new RotativePoint(this, -10F/16F, 10/16F, 20F/16F);
		this.frontCouplerShift = 44F/16;
		this.rearCouplerShift = 46F/16;
		this.dismountPosRight = new RotativePoint(this, -28F/16F, 16F/16, -32F/16F);
		this.dismountPosLeft = new RotativePoint(this, +28F/16F, 16F/16, -32F/16F);
		this.walkableMinX = -5F/16;
		this.walkableMinZ = -28F/16F;
		this.walkableMaxX = +5F/16;
		this.walkableMaxZ = -28F/16F;
		this.dismountLimit = 4F/16;
		this.hornSound = "whistle_cher";
		this.pistonSoundI = "piston_cher";
		this.pistonSoundO = "piston_cher";
		this.wheelRadius = new float[]{0.3F, 0.5F};
		this.wheelAngle = new float[]{0, 0};
		this.couplerFrontType = CouplerType.NONE;
		this.couplerRearType = CouplerType.CHER;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void spawnFx(){
		if(Math.random() > 0.83){
			EntityExplodeFX entityfx = new EntityExplodeFX(worldObj, posX, posY + 2.75F, posZ, 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(entityfx);
		}
		if(Math.random() < fxChance){
			if(Math.random() < 0.98){
				ParticleSmokePuff fx = new ParticleSmokePuff(worldObj, chimneyPos.getX(), chimneyPos.getY() + 0.25F + Math.random()*0.5F, chimneyPos.getZ(), 0, 0, 0, 2.5F, 2.5F);
				FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
			}else{
				EntityExplodeFX fx = new EntityExplodeFX(worldObj, chimneyPos.getX(), chimneyPos.getY() + Math.random()*0.5F, chimneyPos.getZ(), 0, 0, 0);
				FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
			}
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void spawnPistonFxLeft(){
		for(byte i = 0; i < 3; i++){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, steamPosLeft.getX(), steamPosLeft.getY(), steamPosLeft.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void spawnPistonFxRight(){
		for(byte i = 0; i < 3; i++){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, steamPosRight.getX(), steamPosRight.getY(), steamPosRight.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@Override
	public void processPistonFxs(byte wheelQuad, byte lastWheelQuad){

	}
}
