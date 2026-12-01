package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.row.models.carts.russian.iii2l12.*;
import net.row.models.carts.russian.ntv.NTVWheelset;
import net.row.renderer.util.RenderUtils;
import net.row.stock.cart.CartIII2L12;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

import static net.row.renderer.util.RenderUtils.renderColourable;

@SideOnly(Side.CLIENT)
public class RenderCartIII2L14 extends RoWRenderRollingStock{
	protected final ModelBase frame = new III2L12Frame();
	protected final ModelBase susp = new III2L12Suspension();
	protected final ModelBase box = new III2L12Box();
	protected final ModelBase tambour_rear = new III2L12TambourRear();
	protected final ModelBase tambour_front = new III2L12TambourFront();
	protected final ModelBase shelves = new III2L12Shelves();
	protected final ModelBase vent = new III2L12Vent();
	protected final ModelBase window = new III2L12Window();
	protected final ModelBase seat_double = new III2L12SeatDouble();
	protected final ModelBase seat_single = new III2L12SeatSingle();
	protected final ModelBase door_out = new III2L12DoorOut();
	protected final ModelBase door_in = new III2L12DoorIn();
	protected final ModelBase door_a = new III2L12DoorA();
	protected final ModelBase door_b = new III2L12DoorB();
	protected final ModelBase wheelset = new NTVWheelset();
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/iii2l14/iii2l14_base.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_wheelset.png");
	protected CartIII2L12 cartIII2L12;
	private final ResourceLocation[] texture = new ResourceLocation[3];

	public RenderCartIII2L14(){
		this.shadowSize = 1.5F;
		texture[0] = new ResourceLocation("row:textures/stock/cart/iii2l14/iii2l14_base.png");
		texture[1] = new ResourceLocation("row:textures/stock/cart/iii2l14/iii2l14_colour.png");
		texture[2] = new ResourceLocation("row:textures/stock/cart/iii2l14/iii2l14_colour2.png");
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		cartIII2L12 = (CartIII2L12) stock;

		GL11.glPushMatrix();
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, 1F/16F, 0F);
		GL11.glRotatef(-yaw - 90.0F, 0, 1, 0);
		GL11.glRotatef(pitch, 0, 0, 1);

		GL11.glPushMatrix();
		bindTexture(frameTexture);
		this.frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		renderColourable(box, stock, renderManager, texture, stock.colourPrimary, stock.colourSecondary, true);
		renderColourable(tambour_front, stock, renderManager, texture, stock.colourPrimary, stock.colourSecondary, true);
		GL11.glRotatef(180F, 0, 1, 0);
		renderColourable(tambour_rear, stock, renderManager, texture, stock.colourPrimary, stock.colourSecondary, true);
		GL11.glRotatef(-180F, 0, 1, 0);
		GL11.glTranslatef(0.5F/16F, 0F, 0F);
		bindTexture(frameTexture);
		this.shelves.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(56/16F, 0F, 0F);
		this.susp.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(-112/16F, 0F, 0F);
		this.susp.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(65/16F, 0F, 0F);
		this.vent.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(-52/16F, 0F, 0F);
		this.vent.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(-52/16F, 0F, 0F);
		this.vent.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(-26/16F, -2/16F, 12/16F);
		this.vent.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		for(byte i = -3; i < 3; i++){
			GL11.glPushMatrix();
			GL11.glTranslatef((13 + 26*i)/16F, 0F, 24/16F);
			GL11.glRotatef(180F, 0, 1, 0);
			renderColourable(window, stock, renderManager, texture, stock.colourPrimary, stock.colourSecondary, false);
			GL11.glPopMatrix();
			GL11.glPushMatrix();
			GL11.glTranslatef((13 + 26*i)/16F, 0F, -24/16F);
			renderColourable(window, stock, renderManager, texture, stock.colourPrimary, stock.colourSecondary, false);
			GL11.glPopMatrix();
		}

		bindTexture(frameTexture);
		for(byte i = -2; i < 3; i++){
			GL11.glPushMatrix();
			GL11.glTranslatef(26*i/16F, 0F, -15/16F);
			GL11.glRotatef(180F, 0, 1, 0);
			this.seat_double.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			GL11.glPopMatrix();
			if(i != -2){
				GL11.glPushMatrix();
				GL11.glTranslatef(26*i/16F, 0F, 15/16F);
				this.seat_double.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
				GL11.glPopMatrix();
			}
		}

		GL11.glPushMatrix();
		GL11.glTranslatef(79/16F, 0F, 15/16F);
		this.seat_single.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(0F, 0F, -30/16F);
		this.seat_single.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(-158/16F, 0F, 0F);
		GL11.glRotatef(180F, 0, 1, 0);
		this.seat_single.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(-28/16F, 0F, -30/16F);
		this.seat_single.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(95/16F, 0F, 6/16F);
		GL11.glRotatef(90F, 0, 1, 0);
		this.door_out.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glPushMatrix();
		GL11.glTranslatef(-95/16F, 0F, -6/16F);
		GL11.glRotatef(-90F, 0, 1, 0);
		this.door_out.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(80/16F, 0F, 6/16F);
		GL11.glRotatef(90F, 0, 1, 0);
		this.door_in.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glPushMatrix();
		GL11.glTranslatef(-80/16F, 0F, -6/16F);
		GL11.glRotatef(-90F, 0, 1, 0);
		this.door_in.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(95/16F, 0F, 18/16F);
		this.door_a.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(0F, 0F, -36/16F);
		GL11.glRotatef(180F, 0, 1, 0);
		this.door_b.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-95/16F, 0F, 18/16F);
		this.door_b.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(0F, 0F, -36/16F);
		GL11.glRotatef(180F, 0, 1, 0);
		this.door_a.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(wheelTexture);

		GL11.glPushMatrix();
		GL11.glTranslatef(56F/16F, 6F/16F, 0F);
		GL11.glRotatef(cartIII2L12.wheelAngle[0], 0, 0, 1);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-56F/16F, 6F/16F, 0F);
		GL11.glRotatef(cartIII2L12.wheelAngle[0], 0, 0, 1);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (6F/16F), 0F);
		RenderUtils.renderCouplings(this, cartIII2L12);
		GL11.glPopMatrix();

		GL11.glPopMatrix();
	}
}
