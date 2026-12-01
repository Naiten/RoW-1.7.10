package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.helpers.LabelHelper;
import net.row.models.coupler.PrimaryCoupler;
import net.row.models.loco.russian.yer.*;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoYer;
import org.lwjgl.opengl.GL11;

import java.util.Random;

import static net.row.renderer.util.RenderUtils.*;

@SideOnly(Side.CLIENT)
public class RenderLocoYer extends RoWRenderRollingStock{
	protected final ModelBase frame = new YerFrame();
	protected final ModelBase cabinShort = new YerCabinShort();
	protected final ModelBase cabinLong = new YerCabinLong();
	protected final ModelBase wheelsetOut = new YerWheelsetOuter();
	protected final ModelBase wheelsetInner = new YerWheelsetInner();
	protected final ModelBase pistonLeft = new YerPistonLeft();
	protected final ModelBase pistonRight = new YerPistonRight();
	protected final ModelBase siderod = new YerSiderod();
	protected final ModelBase mainrodLeft = new YerMainrodLeft();
	protected final ModelBase mainrodRight = new YerMainrodRight();
	protected final ModelBase exporodLeft = new YerExporodLeft();
	protected final ModelBase exporodRight = new YerExporodRight();
	protected final ModelBase flyrod = new YerFlyrod();
	protected final ModelBase coupler = new PrimaryCoupler();
	protected final ModelBase whistleRod = new YerWhistleRod();
	protected final ModelBase regulator = new YerRegulator();
	protected final ModelBase reverse = new YerReverse();
	protected final ModelBase brake = new YerBrake();
	protected final ModelBase fireboxShutter = new YerFireboxShutter();
	protected final ModelBase glass = new YerGlass();
	protected final ModelBase doorLeft = new YerDoorLeft();
	protected final ModelBase doorRight = new YerDoorRight();
	private final WavefrontObject bufferlight = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightBuffer.obj"));
	private final WavefrontObject headlight = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightHead.obj"));
	private final WavefrontObject lightBufferGlow = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightBufferGlow.obj"));
	private final WavefrontObject lightHeadGlow = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightHeadGlow.obj"));
	private final WavefrontObject flames = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ov/backhead/OvFlames.obj"));

	private final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/loco/yer/frame.png");
	private final ResourceLocation glassTexture = new ResourceLocation("row:textures/stock/loco/yer/glass.png");
	private final ResourceLocation lightTexture = new ResourceLocation("row:textures/stock/spares/lights.png");
	private final ResourceLocation outerWheelTexture = new ResourceLocation("row:textures/stock/loco/yer/yer_wheelset_outer.png");
	private final ResourceLocation innerWheelTexture = new ResourceLocation("row:textures/stock/loco/yer/yer_wheelset_inner.png");
	private final ResourceLocation siderodTexture = new ResourceLocation("row:textures/stock/loco/yer/yer_siderod.png");
	private final ResourceLocation pistonTexture = new ResourceLocation("row:textures/stock/loco/yer/yer_piston.png");

	private final ResourceLocation texture_flames = new ResourceLocation("row:textures/stock/loco/ov/loco_ov_flames.png");
	private float[] flames_color = {1.0F, 0.0F, 0.0F};

	private LocoYer loco;
	private Random random = new Random();

	//private final String path;
	private final ResourceLocation[] tex_cabin = new ResourceLocation[3];
	private final ResourceLocation[] tex_cabin_long = new ResourceLocation[3];

	public RenderLocoYer(){
		this.shadowSize = 1.5F;
		tex_cabin_long[0] = new ResourceLocation("row:textures/stock/loco/yer/cabin_long_b.png");
		tex_cabin_long[1] = new ResourceLocation("row:textures/stock/loco/yer/cabin_long_p.png");
		tex_cabin_long[2] = new ResourceLocation("row:textures/stock/loco/yer/cabin_long_s.png");
		tex_cabin[0] = new ResourceLocation("row:textures/stock/loco/yer/cabin_b.png");
		tex_cabin[1] = new ResourceLocation("row:textures/stock/loco/yer/cabin_p.png");
		tex_cabin[2] = new ResourceLocation("row:textures/stock/loco/yer/cabin_s.png");
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float tick){
		loco = (LocoYer) stock;

		GL11.glPushMatrix();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, 7F/16F, 0F);
		GL11.glRotatef(-yaw + 90.0F, 0, 1, 0);
		GL11.glRotatef(-pitch, 0, 0, 1);

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, -6.5F/16F, 0F);
		bindTexture(frameTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F/16F, 0F);
		frame.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(texture_flames);
		GL11.glPushMatrix();
		GL11.glTranslatef(40.5F/16, 30F/16, 0F);
		if(loco.worldObj.getTotalWorldTime()%2L == 0L)
			flames_color = new float[]{0.9F + random.nextFloat()*0.1F, 0.3F + random.nextFloat()*0.2F, this.random.nextFloat()*0.1F};
		if(loco.fuel == 0)
			GL11.glColor4f(0F, 0F, 0F, 1.0F);
		else
			GL11.glColor4f(flames_color[0], flames_color[1], flames_color[2], 1.0F);

		flames.renderAll();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glPopMatrix();

		if(loco.modified == 0){
			renderColourable(cabinShort, loco, renderManager, tex_cabin, loco.colourPrimary, stock.colourSecondary, false);
		}else{
			renderColourable(cabinLong, loco, renderManager, tex_cabin_long, loco.colourPrimary, stock.colourSecondary, false);
		}

		GL11.glPushMatrix();
		GL11.glTranslatef(41/16F, 0/16F, -4/16F);
		GL11.glRotatef(100.0F*loco.stokerStage/loco.stokerStageMax, 0, 1, 0);
		renderColourable(fireboxShutter, loco, renderManager, tex_cabin, loco.colourPrimary, stock.colourSecondary, false);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(58/16F, 21/16F, 22/16F);
		GL11.glRotatef(-100F*loco.RSDoor.getStageRelative(tick), 0, 1, 0);
		renderColourable(doorLeft, loco, renderManager, tex_cabin, loco.colourPrimary, stock.colourSecondary, false);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(58/16F, 21/16F, -22/16F);
		GL11.glRotatef(100.0F*loco.RSDoor.getStageRelative(tick), 0, 1, 0);
		renderColourable(doorRight, loco, renderManager, tex_cabin, loco.colourPrimary, stock.colourSecondary, false);
		GL11.glPopMatrix();

		GL11.glTranslatef(24F/16F, 0, 0);
		LabelHelper.drawStockLabel(loco.label, 34F/16F, 24F/16F);
		GL11.glTranslatef(-24F/16F, 0, 0);

		bindTexture(glassTexture);
		this.glass.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);

		bindTexture(tex_cabin_long[0]);
		GL11.glPushMatrix();
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glTranslatef(-42F/16F, -42F/16F, 0F);
		GL11.glRotatef(180, 0, 0, 1);
		GL11.glRotatef(80F*(loco.getRegulator()/(float) loco.getRegulatorMax() - 0.5F), 1, 0, 0);
		this.regulator.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glPopMatrix();

		float rev = loco.reversePrev + (loco.reverse - loco.reversePrev)*tick;
		GL11.glPushMatrix();
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glTranslatef(-42F/16F, -37F/16F, -11F/16F);
		GL11.glRotatef(180F, 0, 0, 1);
		GL11.glRotatef(-rev/loco.maxReverse*360F*8F - 45F, 1, 0, 0);
		this.reverse.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glTranslatef(-40F/16F, -44F/16F, -20F/16F);
		GL11.glRotatef(-120F*loco.brakeStage/loco.brakeStageMax, 0, 1, 0);
		this.brake.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glTranslatef(-33F/16F, -57F/16F, 0F);
		GL11.glRotatef(7.5F + 25F*(float) Math.sin(Math.PI*loco.hornStage/50F), 0, 0, 1);
		this.whistleRod.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glPopMatrix();

		bindTexture(lightTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef(-51/16F, 18F/16F, 9/16F);
		this.bufferlight.renderAll();
		GL11.glTranslatef(0F, 0F, -18/16F);
		this.bufferlight.renderAll();
		GL11.glTranslatef(7F/16F, 28.5F/16F, 9/16F);
		this.headlight.renderAll();
		GL11.glPopMatrix();

		if(loco.isLightOn){
			Minecraft.getMinecraft().entityRenderer.disableLightmap(0);
			GL11.glPushMatrix();
			GL11.glTranslatef(-51/16F, 18F/16F, 9/16F);
			lightBufferGlow.renderAll();
			GL11.glTranslatef(0F, 0F, -18/16F);
			lightBufferGlow.renderAll();
			GL11.glTranslatef(7F/16F, 28.5F/16F, 9/16F);
			lightHeadGlow.renderAll();
			GL11.glPopMatrix();
			Minecraft.getMinecraft().entityRenderer.enableLightmap(0);
		}
		GL11.glPopMatrix();

		bindTexture(outerWheelTexture);
		//WHEELSET FRONT
		GL11.glPushMatrix();
		GL11.glTranslatef(-23F/16F, 0F, 0F);
		GL11.glRotatef(-loco.wheelAngle[0], 0, 0, 1);
		this.wheelsetOut.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// WHEELSET REAR
		GL11.glPushMatrix();
		GL11.glTranslatef(23F/16F, 0F, 0F);
		GL11.glRotatef(-loco.wheelAngle[0], 0, 0, 1);
		this.wheelsetOut.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// WHEELSET INNER
		GL11.glPushMatrix();
		GL11.glRotatef(-loco.wheelAngle[0], 0, 0, 1);
		bindTexture(innerWheelTexture);
		this.wheelsetInner.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);

		// SIDEROD LEFT
		GL11.glPushMatrix();
		GL11.glTranslatef(4F/16F, 0F, 15F/16F);
		GL11.glRotatef(loco.wheelAngle[0], 0, 0, 1);
		bindTexture(siderodTexture);
		this.siderod.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);

		// MAINROD LEFT
		GL11.glRotatef(180F, 0, 0, 1);
		GL11.glRotatef((float) -Math.toDegrees(Math.asin(Math.sin(Math.toRadians(loco.wheelAngle[0]))*4/22)), 0, 0, 1);
		GL11.glTranslatef(22F/16F, 0F, 1F/16F);
		this.mainrodLeft.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// FLYROD LEFT
		GL11.glPushMatrix();
		GL11.glTranslatef(0F/16F, 2F/16F, 17F/16F);
		GL11.glRotatef(loco.wheelAngle[0], 0, 0, 1);
		float k_a = 90F - 16.8038F - 23.6960F*(float) Math.cos(Math.toRadians(loco.wheelAngle[0] - 93.7891F));
		float f_x = (float) (10F + Math.cos(Math.toRadians(loco.wheelAngle[0] - 90F))*2F - Math.cos(Math.toRadians(k_a))*5F);
		float f_y = (float) (-Math.sin(Math.toRadians(loco.wheelAngle[0] - 90F))*2F - 3.5F + Math.sin(Math.toRadians(k_a))*5F);
		GL11.glRotatef((float) Math.toDegrees(Math.atan2(f_y, f_x)), 0, 0, 1);
		this.flyrod.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// FLYROD RIGHT
		GL11.glPushMatrix();
		GL11.glTranslatef(-2F/16F, 0F/16F, -18F/16F);
		GL11.glRotatef(loco.wheelAngle[0], 0, 0, 1);
		k_a = 90F - 16.8038F - 23.6960F*(float) Math.cos(Math.toRadians(loco.wheelAngle[0] - 183.7891F));
		f_x = (float) (10F + Math.cos(Math.toRadians(loco.wheelAngle[0] - 180F))*2F - Math.cos(Math.toRadians(k_a))*5F);
		f_y = (float) (-Math.sin(Math.toRadians(loco.wheelAngle[0] - 180F))*2F - 3.5F + Math.sin(Math.toRadians(k_a))*5F);
		GL11.glRotatef((float) Math.toDegrees(Math.atan2(f_y, f_x)), 0, 0, 1);
		this.flyrod.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// SIDEROD RIGHT
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, -4F/16F, -14F/16F);
		GL11.glRotatef(loco.wheelAngle[0], 0, 0, 1);
		this.siderod.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);

		// MAINROD RIGHT
		GL11.glRotatef(180F, 0, 0, 1);
		GL11.glRotatef((float) -Math.toDegrees(Math.asin(Math.sin(Math.toRadians(loco.wheelAngle[0] + 90F))*4/22)), 0, 0, 1);
		GL11.glTranslatef(22F/16F, 0F, -1F/16F);
		this.mainrodRight.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glPopMatrix();

		// EXPANSION LINK LEFT
		GL11.glPushMatrix();
		GL11.glTranslatef(-10F/16F, 3.5F/16F, 19F/16F);
		GL11.glRotatef(16.8038F, 0, 0, 1);
		GL11.glRotatef(23.6960F*(float) Math.cos(Math.toRadians(loco.wheelAngle[0] - 93.7891F)), 0, 0, 1);
		this.exporodLeft.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// EXPANSION LINK RIGHT
		GL11.glPushMatrix();
		GL11.glTranslatef(-10F/16F, 3.5F/16F, -19F/16F);
		GL11.glRotatef(16.8038F, 0, 0, 1);
		GL11.glRotatef(23.6960F*(float) Math.cos(Math.toRadians(loco.wheelAngle[0] - 183.7891F)), 0, 0, 1);
		this.exporodRight.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		// PISTONS
		GL11.glPushMatrix();
		GL11.glTranslatef(-23F/16F, -3.5F/16F, 0F);
		// LEFT
		GL11.glPushMatrix();
		GL11.glTranslatef((float) (Math.cos(Math.toRadians(loco.wheelAngle[0]))*4/16F), 0F, 17F/16F);
		GL11.glRotatef(180.0F, 0, 1, 0);
		GL11.glRotatef(180.0F, 0, 0, 1);
		bindTexture(pistonTexture);
		this.pistonLeft.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		// RIGHT
		GL11.glPushMatrix();
		GL11.glTranslatef((float) (Math.cos(Math.toRadians(loco.wheelAngle[0] + 90))*4/16F), 0F, -17F/16F);
		GL11.glRotatef(180.0F, 0, 0, 1);
		this.pistonRight.render(loco, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (0F/16F), 0F);
		renderCouplings(this, loco);
		GL11.glPopMatrix();
		GL11.glPopMatrix();
	}

	private void renderGarlands(){
		GL11.glPushMatrix();
		GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);
		GL11.glDisable(3553 /*GL_TEXTURE_2D*/);
		//GL11.glDisable(2896 /*GL_LIGHTING*/);
		GL11.glLineWidth(5);
		GL11.glColor3f(0F, 0F, 0F);
		GL11.glBegin(GL11.GL_LINE_STRIP);
		byte b2 = 16;
		for(int i = 0; i <= b2; ++i){
			float f12 = (float) i/(float) b2;
			GL11.glVertex3f(1.56F, 2.6F + 2.3F*(f12*f12)*0.5F, -2.8F + 6.9F*f12);
		}
		GL11.glEnd();
		//GL11.glEnable(2896 /*GL_LIGHTING*/);
		GL11.glEnable(3553 /*GL_TEXTURE_2D*/);
		GL11.glPopAttrib();
		GL11.glPopMatrix();
	}
}
