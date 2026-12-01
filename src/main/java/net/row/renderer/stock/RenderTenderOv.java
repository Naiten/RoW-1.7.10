package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.helpers.LabelHelper;
import net.row.renderer.util.RenderUtils;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.tender.TenderOv;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

@SideOnly(Side.CLIENT)
public class RenderTenderOv extends RoWRenderRollingStock{
	private final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/tender/ov/tender_ov_body.obj"));
	private final WavefrontObject wheelset = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/tender/ov/tender_ov_wheelset.obj"));
	private final List<WavefrontObject> coal = new ArrayList<WavefrontObject>();

	private final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/tender/ov/tender_ov_frame.png");
	private final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/tender/ov/tender_ov_wheelset.png");
	private final ResourceLocation coalTexture = new ResourceLocation("row:textures/stock/tender/ov/tender_ov_coal.png");
	private TenderOv tender;

	public RenderTenderOv(){
		this.shadowSize = 1.5F;
		for(byte i = 1; i <= 7; i++){
			coal.add((WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/tender/ov/tender_ov_coal_" + i + ".obj")));
		}
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float tick){
		tender = (TenderOv) stock;
		GL11.glPushMatrix();

		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, 8F/16F, 0F);
		GL11.glRotatef(-yaw + 90.0F, 0, 1, 0);
		GL11.glRotatef(-pitch, 0, 0, 1);

		LabelHelper.drawStockLabel(tender.label, 22F/16F, 25F/16F);

		bindTexture(frameTexture);
		body.renderAll();

		if(tender.fuel > 0 && tender.fuel <= tender.fuelCap){
			bindTexture(coalTexture);
			coal.get((int) (Math.ceil(coal.size()*tender.fuel/(float) tender.fuelCap) - 1)).renderAll();
		}

		bindTexture(wheelTexture);
		GL11.glTranslatef(0F, -1F/16F, 0F);

		GL11.glPushMatrix();
		GL11.glTranslatef(2/16F, -0.5F/16F*0, 0F);
		GL11.glRotatef(-tender.wheelAngle[0], 0, 0, 1);
		wheelset.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(27/16F, -0.5F/16F*0, 0F);
		GL11.glRotatef(-tender.wheelAngle[0], 0, 0, 1);
		wheelset.renderAll();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-26/16F, -0.5F/16F*0, 0F);
		GL11.glRotatef(-tender.wheelAngle[0], 0, 0, 1);
		wheelset.renderAll();
		GL11.glPopMatrix();

		RenderUtils.renderCouplings(this, tender);
		GL11.glPopMatrix();
	}
}
