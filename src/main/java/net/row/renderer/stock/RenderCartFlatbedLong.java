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
import net.row.stock.cart.CartFlatbedLong;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderCartFlatbedLong extends RoWRenderRollingStock{
	protected ModelBase frame = new NTVFrame();
	protected final ModelBase wheelset = new NTVWheelset();
	protected final ModelBase suspension = new NTVSuspension();
	private final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/cart/flatbed/FlatbedBodyLong.obj"));
	private final WavefrontObject load = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/cart/flatbed/FlatbedLongLoad.obj"));
	private final WavefrontObject posts = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/cart/flatbed/FlatbedLongPosts.obj"));
	protected final ResourceLocation bodyTexture = new ResourceLocation("row:textures/stock/cart/flatbed/body_long.png");
	protected final ResourceLocation loadTexture = new ResourceLocation("row:textures/stock/cart/flatbed/load_long.png");
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/bobber/bobber_frame.png");
	protected final ResourceLocation suspensionTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_suspension.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_wheelset.png");
	protected CartFlatbedLong flatbedLong;

	public RenderCartFlatbedLong(){
		this.shadowSize = 1.5F;
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		flatbedLong = (CartFlatbedLong) stock;
		GL11.glPushMatrix();

		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (1F/16F), 0F);
		GL11.glRotatef(-yaw + 90.0F, 0, 1, 0);
		GL11.glRotatef(-pitch, 0, 0, 1);

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 17F/16F, 0F);
		renderManager.renderEngine.bindTexture(bodyTexture);
		body.renderAll();
		GL11.glTranslatef(0F, -5F/16F, 0F);
		renderManager.renderEngine.bindTexture(loadTexture);
		load.renderAll();
		posts.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-44F/16F, 0F, 0F);
		this.renderManager.renderEngine.bindTexture(suspensionTexture);
		this.suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(88F/16F, 0F, 0F);
		this.suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(44F/16F, 6F/16F, 0F);
		GL11.glRotatef(-flatbedLong.wheelAngle[0], 0, 0, 1);
		this.renderManager.renderEngine.bindTexture(wheelTexture);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-44F/16F, 6F/16F, 0F);
		GL11.glRotatef(-flatbedLong.wheelAngle[0], 0, 0, 1);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (6F/16F), 0F);
		RenderUtils.renderCouplings(this, flatbedLong);
		GL11.glPopMatrix();

		GL11.glPopMatrix();
	}
}
