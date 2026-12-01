package net.row.renderer.particle;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;

@SideOnly(Side.CLIENT)
public class ParticleSmokePuff extends EntityFX{
	final float smokeParticleScale;

	public ParticleSmokePuff(World par1World, double posX, double posY, double posZ, double velX, double velY, double velZ, float scale, float ageScale){
		super(par1World, posX, posY, posZ, 0.0D, 0.0D, 0.0D);
		this.motionX *= 0.10000000149011612D;
		this.motionY *= 0.10000000149011612D;
		this.motionZ *= 0.10000000149011612D;
		this.motionX += velX;
		this.motionY += velY;
		this.motionZ += velZ;
		this.particleRed = this.particleGreen = this.particleBlue = (float) (Math.random()*0.30000001192092896D);
		this.particleScale *= 0.75F;
		this.particleScale *= scale;
		this.smokeParticleScale = this.particleScale;
		this.particleMaxAge = (int) (32.0D/(Math.random()*0.3D + 0.7D));
		this.particleMaxAge = (int) ((float) this.particleMaxAge*ageScale);
		this.particleAge = (int) (32.0D*Math.random());
		this.noClip = false;
	}

	public void renderParticle(Tessellator par1Tessellator, float par2, float par3, float par4, float par5, float par6, float par7){
		//float f6 = (float) (1F * (1F + (float) this.particleMaxAge / (float) this.particleAge));
		float f6 = 0.25F + 1F*(float) Math.pow(Math.E, -0F + 1.9F*(float) this.particleAge/(float) this.particleMaxAge);
		if(f6 < 0.0F){
			f6 = 0.0F;
		}

		//this.particleScale *= 1F + 0.05F * ((float)this.particleAge + par2) / (float)this.particleMaxAge;
		this.particleScale = this.smokeParticleScale*f6;
		super.renderParticle(par1Tessellator, par2, par3, par4, par5, par6, par7);
	}

	/**
	 * Called to update the entity's position/logic.
	 */
	public void onUpdate(){
		this.prevPosX = this.posX;
		this.prevPosY = this.posY;
		this.prevPosZ = this.posZ;

		if(this.particleAge++ >= this.particleMaxAge){
			this.setDead();
		}

		this.setParticleTextureIndex(1 + this.particleAge*8/this.particleMaxAge);
		this.motionY += 0.004D;
		this.moveEntity(this.motionX, this.motionY, this.motionZ);

		if(this.posY == this.prevPosY){
			this.motionX *= 1.1D;
			this.motionZ *= 1.1D;
		}

		this.motionX *= 0.9599999785423279D;
		this.motionY *= 0.9599999785423279D;
		this.motionZ *= 0.9599999785423279D;

		if(this.onGround){
			this.motionX *= 0.699999988079071D;
			this.motionZ *= 0.699999988079071D;
		}
	}
}