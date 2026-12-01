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
import net.row.stock.loco.LocoSSW;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderLocoSSW extends RoWRenderRollingStock{
	private final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_body.obj"));
	private final WavefrontObject door_left = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_door_left.obj"));
	private final WavefrontObject door_right = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_door_right.obj"));
	private final WavefrontObject wheelset = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_wheelset.obj"));
	private final WavefrontObject reverser = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_reverser.obj"));
	private final WavefrontObject regulator = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_regulator.obj"));
	private final WavefrontObject brake_loco = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_brake_loco.obj"));
	private final WavefrontObject brake_train = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_brake_train.obj"));
	private final WavefrontObject button_horn = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_button_horn.obj"));
	private final WavefrontObject indicator = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_indicator.obj"));
	private final WavefrontObject gauge = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_gauge.obj"));
	private final WavefrontObject arrow_red = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_arrow_red.obj"));
	private final WavefrontObject arrow_black = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/loco/ssw/ssw_arrow_black.obj"));

	private final WavefrontObject lightBufferGlow = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightBufferGlow.obj"));
	private final WavefrontObject lightHeadGlow = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/LightHeadGlow.obj"));

	private final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/loco/ssw/ssw_frame.png");
	private final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/loco/ssw/ssw_wheelset.png");
	private final ResourceLocation lightTexture = new ResourceLocation("row:textures/stock/spares/lights.png");

	private LocoSSW locoSSW;

	public RenderLocoSSW(){
		this.shadowSize = 1.5F;
	}

	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float tick){
		locoSSW = (LocoSSW) stock;
		GL11.glPushMatrix();

		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, 18F/16F, 0F);
		GL11.glRotatef(-yaw - 90.0F, 0, 1, 0);
		GL11.glRotatef(pitch, 0, 0, 1);

		GL11.glTranslatef(24F/16F, 0, 0);
		LabelHelper.drawStockLabel(locoSSW.label, 14F/16F, 24F/16F);
		GL11.glTranslatef(-24F/16F, 0, 0);

		bindTexture(frameTexture);
		this.body.renderAll();

		GL11.glPushMatrix();
		GL11.glTranslatef(-12/16F, 0F, -21.5F/16F);
		GL11.glRotatef(-93F*locoSSW.RSDoor.getStageRelative(tick), 0, 1, 0);
		door_left.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-12/16F, 0F, +21.5F/16F);
		GL11.glRotatef(+93F*locoSSW.RSDoor.getStageRelative(tick), 0, 1, 0);
		door_right.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(10/16F, 0F, 3/16F);
		GL11.glRotatef(20F*(locoSSW.getReverse().ordinal() - 1F), 0, 1, 0);
		reverser.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(10/16F, 0F, -3/16F);
		GL11.glRotatef(20F*(locoSSW.getRegulator().ordinal()), 0, 1, 0);
		regulator.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(6.5F/16F, 0F, 20/16F);
		//GL11.glRotatef(20F * (locoSSW.getRegulator().ordinal()), 0, 1, 0);
		brake_loco.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(11.5F/16F, 0F, 19/16F);
		GL11.glRotatef(90F*locoSSW.brakeStage/locoSSW.brakeStageMax, 0, 1, 0);
		brake_train.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, -0.6F/16F*(locoSSW.hornStage > 15 ? 1F : 0F), 0F);
		button_horn.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(13.315F/16F, 28F/16F + 2.20F/16F*(-0.5F + (float) locoSSW.fuel/locoSSW.fuelCap), 2.5F/16F - 0.125F/16F);
		indicator.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(13.315F/16F, 28F/16F + 2.20F/16F*(-0.5F + 0F), -0.125F/16F);
		indicator.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(14F/16F, 33.5F/16F, -2F/16F);
		gauge.renderAll();
		GL11.glTranslatef(0F, 1F/16F, 0F);
		GL11.glPushMatrix();
		//GL11.glRotatef(100F*(UtilStock.mpti2kmph((float) Math.abs(locoSSW.projectedSpeed))/25F - 0.5F), 1, 0, 0);
		GL11.glRotatef(100F*(Math.min(UtilStock.mpti2kmph(Math.abs((float) locoSSW.projectedSpeed)), 25F)/25F - 0.5F),
				1, 0, 0);
		arrow_red.renderAll();
		GL11.glPopMatrix();
		GL11.glPushMatrix();
		GL11.glRotatef(100F*-0.5F, 1, 0, 0);
		arrow_black.renderAll();
		GL11.glPopMatrix();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(14F/16F, 33.5F/16F, 1.55F/16F);
		gauge.renderAll();
		GL11.glTranslatef(0F, 1F/16F, 0F);
		GL11.glRotatef(100F*(locoSSW.getPressure()/locoSSW.getPressureCap() - 0.5F), 1, 0, 0);
		arrow_red.renderAll();
		GL11.glPopMatrix();

		float wa = locoSSW.wheelAngle[0];
		bindTexture(wheelTexture);

		GL11.glPushMatrix();
		GL11.glTranslatef(22/16F, -11F/16F, 0F);
		GL11.glRotatef(wa, 0, 0, 1);
		this.wheelset.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-22/16F, -11F/16F, 0F);
		GL11.glRotatef(wa, 0, 0, 1);
		this.wheelset.renderAll();
		GL11.glPopMatrix();

		if(locoSSW.isLightOn){
			bindTexture(lightTexture);
			Minecraft.getMinecraft().entityRenderer.disableLightmap(0);
			GL11.glPushMatrix();
			GL11.glTranslatef(-45/16F, 8F/16F, 14/16F);
			lightBufferGlow.renderAll();
			GL11.glTranslatef(0F, 0F, -28/16F);
			lightBufferGlow.renderAll();
			GL11.glTranslatef(30F/16F, 29F/16F, 14/16F);
			lightHeadGlow.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glRotatef(180, 0, 1, 0);
			GL11.glTranslatef(-45/16F, 8F/16F, 14/16F);
			lightBufferGlow.renderAll();
			GL11.glTranslatef(0F, 0F, -28/16F);
			lightBufferGlow.renderAll();
			GL11.glTranslatef(30F/16F, 29F/16F, 14/16F);
			lightHeadGlow.renderAll();
			GL11.glPopMatrix();
			Minecraft.getMinecraft().entityRenderer.enableLightmap(0);
		}

		GL11.glTranslatef(0F, -11/16F, 0F);
		RenderUtils.renderCouplings(this, locoSSW);
		GL11.glPopMatrix();
	}
}
