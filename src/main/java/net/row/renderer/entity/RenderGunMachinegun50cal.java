package net.row.renderer.entity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.entity.GunMachinegun50cal;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderGunMachinegun50cal extends Render{
	private final WavefrontObject tripod = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/machinegun/mg_tripod.obj"));
	private final WavefrontObject pintle = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/machinegun/mg_pintle.obj"));
	private final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/machinegun/mg_body.obj"));
	private final WavefrontObject bolt = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/machinegun/mg_bolt.obj"));
	private final WavefrontObject round = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/machinegun/mg_round.obj"));
	private final WavefrontObject can = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/machinegun/mg_can.obj"));

	protected final ResourceLocation texture = new ResourceLocation("row:textures/cannon/mg.png");
	protected final ResourceLocation texture_shell = new ResourceLocation("row:textures/cannon/mg_shell.png");
	protected final ResourceLocation texture_can = new ResourceLocation("row:textures/cannon/mg_can.png");

	public RenderGunMachinegun50cal(){
		this.shadowSize = 1.0F;
	}

	public void renderHowitzer(GunMachinegun50cal par1, double par2, double par4, double par6, float par8, float par9){
		byte l = par1.shootingStage;
		GL11.glPushMatrix();
		GL11.glTranslated(par2, par4, par6);
		bindTexture(texture);
		tripod.renderAll();
		GL11.glRotatef(-par1.rotationYaw - 90F, 0F, 1F, 0F);
		pintle.renderAll();

		GL11.glPushMatrix();
		GL11.glTranslatef(0.0F, 14F/16F, 0F);
		GL11.glRotatef(par1.rotationPitch, 0F, 0F, 1F);
		body.renderAll();
		GL11.glPushMatrix();
		if(par1.shootingStage <= 1){
			GL11.glTranslatef(-par1.shootingStage/16F, 0F, 0F);
		}else if(par1.shootingStage <= 3){
			GL11.glTranslatef(-(3 - par1.shootingStage)/16F, 0F, 0F);
		}
		bolt.renderAll();
		GL11.glPopMatrix();
		bindTexture(texture_can);
		can.renderAll();
		GL11.glPushMatrix();
		GL11.glTranslatef(0.0F, -10F/16F, 0F);
		if(l > 1 && l < 3){
			GL11.glRotatef((l - 3F)*2F, 1F, 0F, 0F);
		}
		for(int i = 0; i < 3; i++){
			GL11.glRotatef(-6F, 1F, 0F, 0F);
			round.renderAll();
		}
		GL11.glPopMatrix();

		GL11.glPopMatrix();
		GL11.glPopMatrix();
	}

	@Override
	public void doRender(Entity par1, double par2, double par4, double par6, float par8, float par9){
		this.renderHowitzer((GunMachinegun50cal) par1, par2, par4, par6, par8, par9);
	}

	@Override
	protected ResourceLocation getEntityTexture(Entity entity){
		return null;
	}
}
