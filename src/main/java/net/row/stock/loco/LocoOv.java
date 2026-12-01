package net.row.stock.loco;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.renderer.particle.ParticleSmokePuff;
import net.row.stock.core.RoWLocomotiveSteam;

public class LocoOv extends RoWLocomotiveSteam{

	public LocoOv(World par1World){
		super(par1World);
		this.hasLight = true;
		this.renderDistanceWeight = 2.0;
		this.setSize(46F/16F, 60F/16F);
		this.fuelCap = 350;
		this.fuelChance = 0.16F;
		this.bareMass = 47F;
		this.maxForce = 85F; // !!!
		this.releaseSpeed = 0.57F;
		this.forceScale = 90F;
		this.effortPol = new float[]{-0.04399F, 7.685F, -524.3F, 15222F};
		this.maxLabelSize = 5;
		this.riderPos = new RotativePoint(this, -18/16F, 29/16F, -70/16F);
		this.fireboxPos = new RotativePoint(this, 0, 24/16F, -55/16F);
		this.chimneyPos = new RotativePoint(this, 0, 82/16F, 58/16F);
		this.whistlePos = new RotativePoint(this, 0, 62/16F, -46/16F);
		this.lightsPos = new RotativePoint(this, 0, 2/16F, 66/16F);
		this.steamPosLeft = new RotativePoint(this, 15/16F, 10/16F, 50/16F);
		this.steamPosRight = new RotativePoint(this, -15/16F, 10/16F, 50/16F);
		this.frontCouplerShift = 92F/16;
		this.rearCouplerShift = 67F/16;
		this.dismountPosRight = new RotativePoint(this, -32F/16F, 16F/16, -62F/16F);
		this.dismountPosLeft = new RotativePoint(this, +32F/16F, 16F/16, -62F/16F);
		this.walkableMinX = -18/16F;
		this.walkableMaxX = 18/16F;
		this.walkableMaxZ = -60/16F;
		this.walkableMinZ = -72/16F;
		this.hornSound = "whistle_ov";
		this.pistonSoundI = "piston_ov_i";
		this.pistonSoundO = "piston_ov_o";
		this.label = "O-324";
		this.wheelRadius = new float[]{9/16F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{21F/16F, 21F/16F, 21F/16F};
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.LT_Ov;
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void spawnFx(){
		/*worldObj.spawnParticle("flame",
				fireboxPos.getX(), fireboxPos.getY(), fireboxPos.getZ(),
				0.0D, 0.0D, 0.0D);*/
		for(byte u = 0; u < 7; u++){
			if(Math.random() < fxChance){
				if(Math.random() < 0.98){
					ParticleSmokePuff fx = new ParticleSmokePuff(worldObj, chimneyPos.getX(), chimneyPos.getY() + 0.25F + Math.random()*0.5F, chimneyPos.getZ(), 0, 0, 0, 5.5F, 7F);
					FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
				}else{
					EntityExplodeFX fx = new EntityExplodeFX(worldObj, chimneyPos.getX(), chimneyPos.getY() + Math.random()*0.5F, chimneyPos.getZ(), 0, 0, 0);
					FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
				}
			}
		}
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void spawnPistonFxLeft(){
		for(byte i = 0; i < 5; i++){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, steamPosLeft.getX(), steamPosLeft.getY(), steamPosLeft.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void spawnPistonFxRight(){
		for(byte i = 0; i < 5; i++){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, steamPosRight.getX(), steamPosRight.getY(), steamPosRight.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@Override
	public void processPistonFxs(byte wheelQuad, byte lastWheelQuad){
		if(wheelQuad + lastWheelQuad == 3)
			spawnPistonFxRight();
		else
			spawnPistonFxLeft();
	}
}
