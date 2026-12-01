package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.row.models.coupler.CherCoupler;
import net.row.models.loco.russian.*;
import net.row.renderer.util.RenderUtils;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoCherepanov;
import org.lwjgl.opengl.GL11;

import static net.row.renderer.util.RenderUtils.renderColourable;

@SideOnly(Side.CLIENT)
public class RenderLocoCher extends RoWRenderRollingStock{
	protected ModelBase frame = new CherepanovFrame();
	protected ModelBase drivingWheel = new CherepanovDriving();
	protected ModelBase leadingWheel = new CherepanovLeading();
	protected ModelBase rod = new CherepanovRod();
	protected ModelBase link = new CherepanovLink();
	protected ModelBase coupler = new CherCoupler();
	protected final ResourceLocation[] tex_frame = new ResourceLocation[3];
	protected final ResourceLocation stuffTexture = new ResourceLocation("row:textures/stock/loco/cherepanov/stuff.png");
	protected final ResourceLocation drivingWheelTexture = new ResourceLocation("row:textures/stock/loco/cherepanov/wheelset_driving.png");
	protected final ResourceLocation leadingWheelTexture = new ResourceLocation("row:textures/stock/loco/cherepanov/wheelset_leading.png");
	protected LocoCherepanov cher;

	public RenderLocoCher(){
		this.shadowSize = 1.5F;
		this.frame = new CherepanovFrame();
		tex_frame[0] = new ResourceLocation("row:textures/stock/loco/cherepanov/frame_b.png");
		tex_frame[1] = new ResourceLocation("row:textures/stock/loco/cherepanov/frame_p.png");
		tex_frame[2] = new ResourceLocation("row:textures/stock/loco/cherepanov/frame_s.png");
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float tick){
		cher = (LocoCherepanov) stock;
		GL11.glPushMatrix();
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslated(0F, 4/16F, 0F);
		GL11.glRotatef(-yaw + 180, 0, 1, 0);
		GL11.glRotatef(pitch, 1, 0, 0);
		//renderGarlands();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 6/16F, 0F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		renderColourable(frame, stock, this.renderManager, tex_frame, cher.colourPrimary, stock.colourSecondary, false);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0.25F, 0.1875F, 0F);
		GL11.glRotatef(2F, 1, 0, 0);
		GL11.glTranslatef(0F, 0F, 0.25F + (float) Math.sin(cher.wheelAngle[1]/180*Math.PI)*0.25F);
		bindTexture(stuffTexture);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.rod.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-0.25F, 0.1875F, 0F);
		GL11.glRotatef(2F, 1, 0, 0);
		GL11.glTranslatef(0F, 0F, 0.25F - (float) Math.sin(cher.wheelAngle[1]/180*Math.PI)*0.25F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.rod.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0.25F, 0.1875F, 0.4375F);
		GL11.glRotatef(2F, 1, 0, 0);
		GL11.glRotatef((float) (-Math.toDegrees(Math.atan(4F*Math.cos(Math.toRadians(cher.wheelAngle[1]))/17F))), 1, 0, 0);
		GL11.glTranslatef(0F, (float) Math.cos(cher.wheelAngle[1]/180*Math.PI)*0.25F, (float) Math.sin(cher.wheelAngle[1]/180*Math.PI)*0.25F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.link.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-0.25F, 0.1875F, 0.4375F);
		GL11.glRotatef(2F, 1, 0, 0);
		GL11.glRotatef((float) (Math.toDegrees(Math.atan(4F*Math.cos(Math.toRadians(cher.wheelAngle[1]))/17F))), 1, 0, 0);
		GL11.glTranslatef(0F, (float) -Math.cos(cher.wheelAngle[1]/180*Math.PI)*0.25F, (float) -Math.sin(cher.wheelAngle[1]/180*Math.PI)*0.25F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.link.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0.1875F, 0.4375F);
		GL11.glRotatef(cher.wheelAngle[1], 1, 0, 0);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		bindTexture(drivingWheelTexture);
		this.drivingWheel.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F, -1F);
		GL11.glRotatef(cher.wheelAngle[0], 1, 0, 0);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		bindTexture(leadingWheelTexture);
		this.leadingWheel.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glRotatef(-90, 0, 1, 0);
		RenderUtils.renderCouplings(this, cher);
		GL11.glPopMatrix();
	}

	private void renderGarlands(){
		/*GL11.glLineWidth(50);
		GL11.glColor3f(0F,0F,0F);
		GL11.glBegin(GL11.GL_LINES);
		GL11.glVertex3f(.25F,0.25F, 0F);
		GL11.glVertex3f(5F,5F, 5F);
		GL11.glEnd();*/

		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawing(3);
		tessellator.setColorOpaque_I(0);
		byte b2 = 16;

		for(int i = 0; i <= b2; ++i){
			float f12 = (float) i/(float) b2;
			tessellator.addVertex(5*(double) f12, 2*(double) (f12*f12 + f12)*0.5D + 0.25D, 5*(double) f12);
		}
		tessellator.draw();
	}
}
