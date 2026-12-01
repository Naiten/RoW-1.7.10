package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.models.carts.russian.ntv.NTVFrame;
import net.row.models.carts.russian.ntv.NTVSuspension;
import net.row.models.carts.russian.ntv.NTVWheelset;
import net.row.renderer.util.RenderUtils;
import net.row.stock.cart.CartFlatbed;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderCartFlatbed extends RoWRenderRollingStock{
	protected final ModelBase frame = new NTVFrame();
	protected final ModelBase wheelset = new NTVWheelset();
	protected final ModelBase suspension = new NTVSuspension();
	protected final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/cart/flatbed/FlatbedBody.obj"));
	protected final ResourceLocation bodyTexture = new ResourceLocation("row:textures/stock/cart/flatbed/body_short.png");
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_frame.png");
	protected final ResourceLocation suspensionTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_suspension.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_wheelset.png");
	protected CartFlatbed flatbed;

	public RenderCartFlatbed(){
		this.shadowSize = 1.5F;
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		flatbed = (CartFlatbed) stock;

		GL11.glPushMatrix();
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (1F/16F), 0F);
		GL11.glRotatef(-yaw + 90.0F, 0, 1, 0);
		GL11.glRotatef(-pitch, 0, 0, 1);

		this.renderManager.renderEngine.bindTexture(frameTexture);
		this.frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 17F/16F, 0F);
		this.renderManager.renderEngine.bindTexture(bodyTexture);
		this.body.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-30F/16F, 0F, 0F);
		this.renderManager.renderEngine.bindTexture(suspensionTexture);
		this.suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(60F/16F, 0F, 0F);
		this.suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(30F/16F, 6F/16F, 0F);
		GL11.glRotatef(-flatbed.wheelAngle[0], 0, 0, 1);
		this.renderManager.renderEngine.bindTexture(wheelTexture);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-30F/16F, 6F/16F, 0F);
		GL11.glRotatef(-flatbed.wheelAngle[0], 0, 0, 1);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 6F/16F, 0F);
		RenderUtils.renderCouplings(this, flatbed);
		GL11.glPopMatrix();

		GL11.glPopMatrix();
	}
}
