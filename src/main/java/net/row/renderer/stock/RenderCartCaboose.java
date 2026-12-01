package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.row.models.carts.russian.BobberFrame;
import net.row.models.carts.russian.ntv.NTVSuspension;
import net.row.models.carts.russian.ntv.NTVWheelset;
import net.row.models.coupler.PrimaryCoupler;
import net.row.renderer.util.RenderUtils;
import net.row.stock.cart.CartCaboose;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderCartCaboose extends RoWRenderRollingStock{
	protected final BobberFrame frame = new BobberFrame();
	protected final ModelBase coupler = new PrimaryCoupler();
	protected final ModelBase wheelset = new NTVWheelset();
	protected final ModelBase suspension = new NTVSuspension();
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/bobber/bobber_frame.png");
	protected final ResourceLocation suspensionTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_suspension.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_wheelset.png");
	protected CartCaboose bobber;

	public RenderCartCaboose(){
		this.shadowSize = 1.5F;
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		bobber = (CartCaboose) stock;

		GL11.glPushMatrix();
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, 11F/16F, 0F);
		GL11.glRotatef(-yaw + 180.0F, 0, 1, 0);
		GL11.glRotatef(pitch, 1, 0, 0);

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0.475F, 0F);
		renderManager.renderEngine.bindTexture(frameTexture);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		frame.renderFurnace(stock, bobber.furnace.isFurnaceBurning(), 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glRotatef(90F, 0, 1, 0);
		GL11.glTranslatef(0F, -0.65F, 0F);

		GL11.glPushMatrix();
		GL11.glTranslatef(-24F/16F, 0F, 0F);
		renderManager.renderEngine.bindTexture(suspensionTexture);
		suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(48F/16F, 0F, 0F);
		suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(wheelTexture);
		GL11.glPushMatrix();
		GL11.glTranslatef(24F/16F, 6F/16F, 0F);
		GL11.glRotatef(bobber.wheelAngle[0], 0, 0, 1);
		wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-24F/16F, 6F/16F, 0F);
		GL11.glRotatef(bobber.wheelAngle[0], 0, 0, 1);
		wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (6F/16F), 0F);
		RenderUtils.renderCouplings(this, bobber);
		GL11.glPopMatrix();

		GL11.glPopMatrix();
	}
}
