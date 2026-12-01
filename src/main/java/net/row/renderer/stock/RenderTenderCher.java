package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.row.models.block.ModelCube;
import net.row.models.carts.russian.CherTenderFrame;
import net.row.models.carts.russian.TubWheelset;
import net.row.models.coupler.CherCoupler;
import net.row.renderer.util.RenderUtils;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.tender.TenderCherepanov;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderTenderCher extends RoWRenderRollingStock{
	protected final ModelBase frame = new CherTenderFrame();
	protected final ModelBase coupler = new CherCoupler();
	protected final ModelBase wheelset = new TubWheelset();
	protected final ModelCube cube = new ModelCube();
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/tub/tub_frame.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/tub/tub_wheelset.png");
	protected final ResourceLocation coalTexture = new ResourceLocation("row:textures/stock/tender/ov/tender_ov_coal.png");
	protected TenderCherepanov tender;

	public RenderTenderCher(){
		this.shadowSize = 1.5F;
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float tick){
		tender = (TenderCherepanov) stock;
		GL11.glPushMatrix();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (4F/16F), 0F);
		GL11.glRotatef(-yaw + 180.0F, 0, 1, 0);
		GL11.glRotatef(pitch, 1, 0, 0);

		if(tender.fuel > 0 && tender.fuel <= tender.fuelCap){
			bindTexture(coalTexture);
			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 8.6F/16, 0.1F);
			GL11.glScalef(1.0F, 0.2F, 1.8F);
			for(byte i = 0; i*tender.fuelCap/4 < tender.fuel; ++i){
				cube.renderAll(0.0625F);
				GL11.glTranslatef(0F, 1F, 0.05F);
				GL11.glScalef(1F, 1F, 0.9F);
			}
			GL11.glPopMatrix();
		}


		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0.375F, 0F);
		bindTexture(frameTexture);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(wheelTexture);
		GL11.glTranslatef(0F, 3/16F, 0F);
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F, 9F/16F);
		GL11.glRotatef(tender.wheelAngle[0], 1, 0, 0);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F, -9F/16F);
		GL11.glRotatef(tender.wheelAngle[0], 1, 0, 0);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glTranslatef(0F, (-3F/16F), 0F);
		GL11.glRotatef(-90, 0, 1, 0);
		RenderUtils.renderCouplings(this, tender);
		GL11.glPopMatrix();
	}
}
