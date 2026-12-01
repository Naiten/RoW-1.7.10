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
import net.row.stock.cart.CartNT;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

import static net.row.renderer.util.RenderUtils.*;

@SideOnly(Side.CLIENT)
public class RenderCartNT extends RoWRenderRollingStock{
	protected final ModelBase frame = new NTVFrame();
	protected final ModelBase wheelset = new NTVWheelset();
	protected final ModelBase suspension = new NTVSuspension();

	protected final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/cart/nt/nt_body.obj"));
	protected final WavefrontObject body_mod = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/cart/nt/nt_body_brake.obj"));
	protected final ResourceLocation bodyTexture = new ResourceLocation("row:textures/stock/cart/tank/cart_nt_body.png");
	protected final ResourceLocation suspensionTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_suspension.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_wheelset.png");
	protected CartNT cart;

	private final ResourceLocation[] texture = new ResourceLocation[3];

	public RenderCartNT(){
		this.shadowSize = 1.5F;
		texture[0] = new ResourceLocation("row:textures/stock/cart/tank/cart_nt_base.png");
		texture[1] = new ResourceLocation("row:textures/stock/cart/tank/cart_nt_colour.png");
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		cart = (CartNT) stock;
		GL11.glPushMatrix();

		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (1F/16F), 0F);
		GL11.glRotatef(-yaw - 90.0F, 0, 1, 0);
		GL11.glRotatef(pitch, 0, 0, 1);

		GL11.glPushMatrix();
		this.renderManager.renderEngine.bindTexture(bodyTexture);
		GL11.glTranslatef(0F, 17F/16F, 0F);
		if(cart.modified == 1)
			renderColourable(body_mod, stock, renderManager, texture, cart.colourPrimary, stock.colourSecondary, false);
		else
			renderColourable(body, stock, renderManager, texture, cart.colourPrimary, stock.colourSecondary, false);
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
		GL11.glRotatef(cart.wheelAngle[0], 0, 0, 1);
		this.renderManager.renderEngine.bindTexture(wheelTexture);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-30F/16F, 6F/16F, 0F);
		GL11.glRotatef(cart.wheelAngle[0], 0, 0, 1);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (6F/16F), 0F);
		renderCouplings(this, cart);
		GL11.glPopMatrix();

		GL11.glPopMatrix();
	}
}
