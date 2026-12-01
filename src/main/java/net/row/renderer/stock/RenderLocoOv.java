package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.helpers.LabelHelper;
import net.row.renderer.util.RenderUtils;
import net.row.stock.UtilStock;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoOv;
import org.lwjgl.opengl.GL11;

import java.util.Random;

@SideOnly(Side.CLIENT)
public class RenderLocoOv extends RoWRenderRollingStock{
	private final String pathTexture = "row:textures/stock/loco/ov/";
	private final String pathModel = "row:models/stock/loco/ov/";

	private final WavefrontObject flames = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvFlames.obj"));
	private final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvBody.obj"));
	private final WavefrontObject cylinders = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvCylinders.obj"));
	private final WavefrontObject lightBuffer = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightBuffer.obj"));
	private final WavefrontObject lightHead = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightHead.obj"));
	private final WavefrontObject lightBufferGlow = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightBufferGlow.obj"));
	private final WavefrontObject lightHeadGlow = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightHeadGlow.obj"));
	private final WavefrontObject linkHorn = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvHornLink.obj"));
	private final WavefrontObject fireboxShutter = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvFireboxShutter.obj"));
	private final WavefrontObject regulator = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvRegulator.obj"));
	private final WavefrontObject regulatorPair = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvRegulatorPair.obj"));
	private final WavefrontObject regulatorLink = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvRegulatorLink.obj"));
	private final WavefrontObject reverse = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvReverse.obj"));
	private final WavefrontObject reverseIndicator = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvReverseIndicator.obj"));
	private final WavefrontObject door = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvDoor.obj"));
	private final WavefrontObject brake = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvBrakeHandle.obj"));
	private final WavefrontObject gauge = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_gauge.obj"));
	private final WavefrontObject arrow_red = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_arrow_red.obj"));
	private final WavefrontObject arrow_black = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_arrow_black.obj"));

	private final WavefrontObject expansionLink = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvExpansionLink.obj"));
	private final WavefrontObject flyrod = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvFlyrod.obj"));
	private final WavefrontObject pistonLeft = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvPistonLeft.obj"));
	private final WavefrontObject pistonRight = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvPistonRight.obj"));
	private final WavefrontObject mainrodLeft = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvMainrodLeft.obj"));
	private final WavefrontObject mainrodRight = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvMainrodRight.obj"));
	private final WavefrontObject siderodLeft = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvSiderodLeft.obj"));
	private final WavefrontObject siderodRight = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvSiderodRight.obj"));
	private final WavefrontObject wheelset124 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvWheelset124.obj"));
	private final WavefrontObject wheelset3 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/OvWheelset3.obj"));

	private final ResourceLocation texture_flames = new ResourceLocation("row:textures/stock/loco/ov/loco_ov_flames.png");
	private final ResourceLocation texture_frame = new ResourceLocation("row:textures/stock/loco/ov/loco_ov_frame.png");
	private final ResourceLocation texture_wheelset = new ResourceLocation("row:textures/stock/loco/ov/loco_ov_wheelset.png");
	private final ResourceLocation texture_lights = new ResourceLocation("row:textures/stock/spares/lights.png");
	private final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/loco/ssw/ssw_frame.png");

	private final float crankMainRadius = 0.3125F;
	private final float crankFlyRadius = 0.1875F;
	private final float expansionRadius = 0.472875F;
	private Random random = new Random();
	private float[] flames_color = {1.0F, 0.0F, 0.0F};

	private LocoOv loco;

	private float r_a;
	private float k_a;
	private float f_x;
	private float f_y;
	private float f_a;

	public RenderLocoOv(){
		this.shadowSize = 3.0F;
	}

	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float tick){
		loco = (LocoOv) stock;

		GL11.glPushMatrix();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0.0F, 8F/16, 0.0F);
		GL11.glRotatef(-yaw + 90.0F, 0.0F, 1.0F, 0.0F);
		GL11.glRotatef(-pitch, 0.0F, 0.0F, 1.0F);
		GL11.glTranslatef(52F/16F, 0, 0);
		LabelHelper.drawStockLabel(loco.label, 22F/16F, 24F/16F);
		GL11.glTranslatef(-52F/16F, 0, 0);
		bindTexture(this.texture_frame);
		this.body.renderAll();

		GL11.glPushMatrix();
		GL11.glRotatef(-2.0F, 0.0F, 0.0F, 1.0F);
		this.cylinders.renderAll();
		GL11.glPopMatrix();

		r_a = 60F*(loco.getRegulator()/(float) loco.getRegulatorMax() - 0.5F);

		GL11.glPushMatrix();
		GL11.glTranslatef(56F/16F, 28F/16F, 0.0F);
		GL11.glRotatef(r_a, 1.0F, 0.0F, 0.0F);
		this.regulator.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(56F/16F, 34F/16F, 0.0F);
		GL11.glRotatef(r_a, 1.0F, 0.0F, 0.0F);
		this.regulatorPair.renderAll();
		GL11.glTranslatef(0F, 0F, .7F/16F);
		GL11.glRotatef(-r_a, 1.0F, 0.0F, 0.0F);
		this.regulatorLink.renderAll();
		GL11.glPopMatrix();

		float rev = loco.reversePrev + (loco.reverse - loco.reversePrev)*tick;
		GL11.glPushMatrix();
		GL11.glTranslatef(56F/16, 25F/16, -15.5F/16);
		GL11.glRotatef(-rev/loco.maxReverse*360.0F*8.0F, 1.0F, 0.0F, 0.0F);
		this.reverse.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(48.5F/16, 25.25F/16, -16.25F/16);
		GL11.glTranslatef(-rev/loco.maxReverse*4F/16, 0.0F, 0.0F);
		this.reverseIndicator.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(3.3125F, 0.625F, -1.3125F);
		GL11.glRotatef(120F*loco.brakeStage/loco.brakeStageMax, 0.0F, 1.0F, 0.0F);
		this.brake.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(3.5F, 0.625F, -0.3125F);
		GL11.glRotatef(125.0F*loco.stokerStage/loco.stokerStageMax, 0.0F, 1.0F, 0.0F);
		this.fireboxShutter.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(2.65625F, 2.78125F, 0.0F);
		GL11.glRotatef(-20.0F*(float) Math.sin(3.141592653589793D*loco.hornStage/50.0D), 0.0F, 0.0F, 1.0F);
		this.linkHorn.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(2.5625F, 0.625F, 1.375F);
		GL11.glRotatef(80.0F, 0.0F, 1.0F, 0.0F);
		this.door.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glRotatef(-2.0F, 0.0F, 0.0F, 1.0F);
		GL11.glTranslatef(-2.625F - (float) (Math.sin(Math.toRadians(-loco.wheelAngle[0] + 2.0F))*0.3125D), 0.0F, 1.09375F);
		this.pistonLeft.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-(float) (Math.sin(Math.toRadians(-loco.wheelAngle[0]))*0.3125D), (float) (Math.cos(Math.toRadians(-loco.wheelAngle[0]))*0.3125D), 0.90625F);
		this.siderodLeft.renderAll();
		GL11.glTranslatef(0.0F, 0.0F, 0.125F);
		GL11.glRotatef((float) Math.toDegrees(Math.asin(Math.sin(Math.toRadians(-loco.wheelAngle[0] + 92.0F))*5.0D/41.5D)) - 2.0F, 0.0F, 0.0F, 1.0F);
		this.mainrodLeft.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glRotatef(-2.0F, 0.0F, 0.0F, 1.0F);
		GL11.glTranslatef(-1.625F, 0.625F, 1.25F);
		GL11.glRotatef(1.767F - 23.695F*(float) Math.cos(Math.toRadians(-loco.wheelAngle[0] + 5.47F + 2.0F)), 0.0F, 0.0F, 1.0F);
		this.expansionLink.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-(float) (Math.cos(Math.toRadians(-loco.wheelAngle[0]))*0.1875D), -(float) (Math.sin(Math.toRadians(-loco.wheelAngle[0]))*0.1875D), 1.25F);
		k_a = -88.233002F - 23.695F*(float) Math.cos(Math.toRadians(-loco.wheelAngle[0] + 5.47F + 2.0F)) + 7.594F;
		f_x = (float) (1.602187514305115D - Math.cos(Math.toRadians(-loco.wheelAngle[0]))*0.1875D - Math.cos(Math.toRadians(k_a))*0.4728749990463257D);
		f_y = (float) (0.6813125014305115D + Math.sin(Math.toRadians(-loco.wheelAngle[0]))*0.1875D + Math.sin(Math.toRadians(k_a))*0.4728749990463257D);
		f_a = -(float) Math.toDegrees(Math.atan2(f_y, f_x));
		GL11.glRotatef(f_a, 0.0F, 0.0F, 1.0F);
		this.flyrod.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glRotatef(-2.0F, 0.0F, 0.0F, 1.0F);
		GL11.glTranslatef(-2.625F - (float) (Math.sin(Math.toRadians(-loco.wheelAngle[0] + 92.0F))*0.3125D), 0.0F, -1.09375F);
		this.pistonRight.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-(float) (Math.sin(Math.toRadians(-loco.wheelAngle[0] + 90.0F))*0.3125D), (float) (Math.cos(Math.toRadians(-loco.wheelAngle[0] + 90.0F))*0.3125D), -0.90625F);
		this.siderodRight.renderAll();
		GL11.glTranslatef(0.0F, 0.0F, -0.125F);
		GL11.glRotatef((float) Math.toDegrees(Math.asin(Math.sin(Math.toRadians(-loco.wheelAngle[0] + 182.0F))*5.0D/41.5D)) - 2.0F, 0.0F, 0.0F, 1.0F);
		this.mainrodRight.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glRotatef(-2.0F, 0.0F, 0.0F, 1.0F);
		GL11.glTranslatef(-1.625F, 0.625F, -1.25F);
		GL11.glRotatef(1.767F - 23.695F*(float) Math.cos(Math.toRadians(-loco.wheelAngle[0] + 5.47F + 92.0F)), 0.0F, 0.0F, 1.0F);
		this.expansionLink.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-(float) (Math.cos(Math.toRadians(-loco.wheelAngle[0] + 90.0F))*0.1875D), -(float) (Math.sin(Math.toRadians(-loco.wheelAngle[0] + 90.0F))*0.1875D), -1.25F);
		k_a = -88.233002F - 23.695F*(float) Math.cos(Math.toRadians(-loco.wheelAngle[0] + 5.47F + 92.0F)) + 7.594F;
		f_x = (float) (1.602187514305115D - Math.cos(Math.toRadians(-loco.wheelAngle[0] + 90.0F))*0.1875D - Math.cos(Math.toRadians(k_a))*0.4728749990463257D);
		f_y = (float) (0.6813125014305115D + Math.sin(Math.toRadians(-loco.wheelAngle[0] + 90.0F))*0.1875D + Math.sin(Math.toRadians(k_a))*0.4728749990463257D);
		f_a = -(float) Math.toDegrees(Math.atan2(f_y, f_x));
		GL11.glRotatef(f_a, 0.0F, 0.0F, 1.0F);
		this.flyrod.renderAll();
		GL11.glPopMatrix();

		bindTexture(frameTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef(44F/16F, 40F/16F, -5.5F/16F);
		GL11.glRotatef(180F, 0, 1, 0);
		gauge.renderAll();
		GL11.glTranslatef(0F, 1F/16F, 0F);
		GL11.glPushMatrix();
		GL11.glRotatef(100F*(Math.min(UtilStock.mpti2kmph(Math.abs((float) loco.projectedSpeed)), 55F)/55F - 0.5F),
				1, 0, 0);
		arrow_red.renderAll();
		GL11.glPopMatrix();
		GL11.glPushMatrix();
		GL11.glRotatef(100F*-.5F, 1, 0, 0);
		arrow_black.renderAll();
		GL11.glPopMatrix();
		GL11.glPopMatrix();

		bindTexture(this.texture_wheelset);
		GL11.glPushMatrix();
		GL11.glRotatef(-loco.wheelAngle[0], 0.0F, 0.0F, 1.0F);
		this.wheelset3.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(1.3125F, 0.0F, 0.0F);
		GL11.glRotatef(-loco.wheelAngle[0], 0.0F, 0.0F, 1.0F);
		this.wheelset124.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-1.3125F, 0.0F, 0.0F);
		GL11.glRotatef(-loco.wheelAngle[0], 0.0F, 0.0F, 1.0F);
		this.wheelset124.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-2.625F, 0.0F, 0.0F);
		GL11.glRotatef(-loco.wheelAngle[0], 0.0F, 0.0F, 1.0F);
		this.wheelset124.renderAll();
		GL11.glPopMatrix();

		bindTexture(this.texture_flames);
		GL11.glPushMatrix();
		GL11.glTranslatef(3.125F, 1.25F, 0.0F);
		if(loco.worldObj.getTotalWorldTime()%2L == 0L)
			flames_color = new float[]{0.9F + random.nextFloat()*0.1F, 0.3F + random.nextFloat()*0.2F, this.random.nextFloat()*0.1F};
		if(loco.fuel == 0)
			GL11.glColor4f(0F, 0F, 0F, 1.0F);
		else
			GL11.glColor4f(flames_color[0], flames_color[1], flames_color[2], 1.0F);
		flames.renderAll();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0.0F, -0.0625F, 0.0F);
		RenderUtils.renderCouplings(this, loco);
		GL11.glPopMatrix();

		bindTexture(this.texture_lights);
		GL11.glPushMatrix();
		GL11.glTranslatef(-4.875F, 0.6875F, 0.8125F);
		this.lightBuffer.renderAll();
		GL11.glTranslatef(0.0F, 0.0F, -1.625F);
		this.lightBuffer.renderAll();
		GL11.glTranslatef(0.59375F, 1.65625F, 0.8125F);
		this.lightHead.renderAll();
		GL11.glPopMatrix();

		if(loco.isLightOn){
			Minecraft.getMinecraft().entityRenderer.disableLightmap(0);
			GL11.glPushMatrix();
			GL11.glTranslatef(-4.875F, 0.6875F, 0.8125F);
			this.lightBufferGlow.renderAll();
			GL11.glTranslatef(0.0F, 0.0F, -1.625F);
			this.lightBufferGlow.renderAll();
			GL11.glTranslatef(0.59375F, 1.65625F, 0.8125F);
			this.lightHeadGlow.renderAll();
			GL11.glPopMatrix();
			Minecraft.getMinecraft().entityRenderer.enableLightmap(0);
		}
		GL11.glPopMatrix();
	}
}