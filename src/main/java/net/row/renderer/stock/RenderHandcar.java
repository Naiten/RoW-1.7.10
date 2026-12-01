package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.row.models.loco.russian.*;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoHandcar;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderHandcar extends RoWRenderRollingStock{
	protected final ModelBase frame = new HandcarFrame();
	protected final ModelBase crank = new HandcarCrank();
	protected final ModelBase wheelset = new HandcarWheelset();
	protected final ModelBase gear = new HandcarGear();
	protected final ModelBase rod = new HandcarRod();
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/handcar/handcar_frame.png");
	protected final ResourceLocation crankTexture = new ResourceLocation("row:textures/stock/cart/handcar/handcar_crank.png");
	protected final ResourceLocation rodTexture = new ResourceLocation("row:textures/stock/cart/handcar/handcar_rod.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/handcar/handcar_wheelset.png");
	protected final ResourceLocation gearTexture = new ResourceLocation("row:textures/stock/cart/handcar/handcar_gear.png");
	protected LocoHandcar handcar;

	public RenderHandcar(){
		this.shadowSize = 1.5F;
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		handcar = (LocoHandcar) stock;
		float interpolatedYaw = stock.prevRotationYaw +
				MathHelper.wrapAngleTo180_float(stock.rotationYaw - stock.prevRotationYaw)*partialTick;

		GL11.glPushMatrix();
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (11F/16F), 0F);
		GL11.glRotatef(-interpolatedYaw - 90.0F, 0, 1, 0);
		GL11.glRotatef(180.0F, 0, 0, 1);
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0.375F, 0F);
		bindTexture(frameTexture);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(crankTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (-15F/16F), (1/16F));
		GL11.glRotatef((float) (Math.sin(Math.toRadians(handcar.wheelAngle[1]))*20F), 0, 0, 1);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.crank.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		bindTexture(rodTexture);
		GL11.glTranslatef((-4.5F/16F), (1F/16F), (-2/16F));
		GL11.glRotatef((float) (140F - Math.sin(Math.toRadians(handcar.wheelAngle[1]))*20F + (Math.cos(Math.toRadians(handcar.wheelAngle[1])) + 1)*7F), 0, 0, 1);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.rod.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		GL11.glPopMatrix();

		bindTexture(wheelTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef((12F/16F), (6F/16F), 0F);
		GL11.glRotatef(handcar.wheelAngle[0], 0, 0, 1);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-(12F/16F), (6F/16F), 0F);
		GL11.glRotatef(handcar.wheelAngle[0], 0, 0, 1);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(gearTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef((6F/16F), (3F/16F), 0F);
		GL11.glRotatef(handcar.wheelAngle[1], 0, 0, 1);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.gear.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPopMatrix();
	}
}
