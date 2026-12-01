package net.row.renderer.util;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderUtils{
	protected final static WavefrontObject buffer = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/BnC_buffer.obj"));
	protected final static WavefrontObject screw = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/stock/spares/BnC_screw.obj"));
	protected final static ResourceLocation tex_buffer = new ResourceLocation("row:textures/stock/spares/BnC_buffer.png");
	protected final static ResourceLocation tex_screw = new ResourceLocation("row:textures/stock/spares/BnC_screw.png");

	public static void renderColourable(ModelBase model, Entity par1, RenderManager r, ResourceLocation[] tex, int p, int s, boolean f){
		float light = 1.0F;
		int color = 0xFFFFFF;
		for(int pass = 0; pass < (f ? 3 : 2); pass++){ // run to 3 for secondary colour
			r.renderEngine.bindTexture(tex[pass]);
			switch(pass){
				case 1:
					color = p;
					break;
				case 2:
					color = s;
			}
			float c1 = (color >> 16 & 0xFF)/255.0F;
			float c2 = (color >> 8 & 0xFF)/255.0F;
			float c3 = (color & 0xFF)/255.0F;
			GL11.glColor4f(c1*light, c2*light, c3*light, 1.0F);
			model.render(par1, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		}
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
	}

	public static void renderColourable(WavefrontObject model, Entity par1, RenderManager r, ResourceLocation[] tex, int p, int s, boolean f){
		float light = 1.0F;
		int color = 0xFFFFFF;
		for(int pass = 0; pass < (f ? 3 : 2); pass++){
			r.renderEngine.bindTexture(tex[pass]);
			switch(pass){
				case 1:
					color = p;
					break;
				case 2:
					color = s;
			}
			float c1 = (color >> 16 & 0xFF)/255.0F;
			float c2 = (color >> 8 & 0xFF)/255.0F;
			float c3 = (color & 0xFF)/255.0F;
			GL11.glColor4f(c1*light, c2*light, c3*light, 1.0F);
			model.renderAll();
		}
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
	}

	public static void renderCouplings(Render r, RoWRollingStock cart){
		renderCouplingByType(r, cart.couplerFrontPos, cart.couplerFrontType, 1);
		renderCouplingByType(r, cart.couplerRearPos, cart.couplerRearType, -1);
	}

	public static void renderCouplingByType(Render r, RotativePoint coupler, RoWRollingStock.CouplerType type, int flag){
		if(type == RoWRollingStock.CouplerType.BnC_RUSS){
			GL11.glPushMatrix();
			GL11.glRotatef(90F*flag, 0, 1, 0);
			GL11.glTranslatef(0F, type.height, -coupler.getRelZ()*flag + type.plate2beam);
			FMLClientHandler.instance().getClient().getTextureManager().bindTexture(tex_screw);
			screw.renderAll();
			FMLClientHandler.instance().getClient().getTextureManager().bindTexture(tex_buffer);
			GL11.glTranslatef(-14/16F, 0F, 0F);
			buffer.renderAll();
			GL11.glTranslatef(28/16F, 0F, 0F);
			buffer.renderAll();
			GL11.glPopMatrix();
		}else if(type == RoWRollingStock.CouplerType.CHER){
			GL11.glPushMatrix();
			GL11.glRotatef(90F*flag, 0, 1, 0);
			GL11.glTranslatef(0F, type.height, -coupler.getRelZ()*flag + type.plate2beam);
			FMLClientHandler.instance().getClient().getTextureManager().bindTexture(tex_screw);
			screw.renderAll();
			FMLClientHandler.instance().getClient().getTextureManager().bindTexture(tex_buffer);
			GL11.glTranslatef(-8/16F, 0F, 0F);
			buffer.renderAll();
			GL11.glTranslatef(16/16F, 0F, 0F);
			buffer.renderAll();
			GL11.glPopMatrix();
		}
	}

	public static void renderOverhead(Entity entity, String s, float h, float dx, float dy, float dz){
		RenderManager rm = RenderManager.instance;
		float f = 1.6F;
		float f1 = 0.016666668F*f;
		double distanceToPlayerSq = entity.getDistanceSqToEntity(rm.livingPlayer);
		float renderRange = 64F;

		if(distanceToPlayerSq < renderRange*renderRange){
			FontRenderer fontrenderer = rm.getFontRenderer();
			GL11.glPushMatrix();
			GL11.glTranslatef(dx + 0.0F, dy + entity.height + h, dz);
			GL11.glNormal3f(0.0F, 1.0F, 0.0F);
			GL11.glRotatef(-rm.playerViewY, 0.0F, 1.0F, 0.0F);
			GL11.glRotatef(rm.playerViewX, 1.0F, 0.0F, 0.0F);
			GL11.glScalef(-f1, -f1, f1);
			GL11.glDisable(GL11.GL_LIGHTING);
			GL11.glTranslatef(0.0F, 0.25F/f1, 0.0F);
			GL11.glDepthMask(false);
			GL11.glEnable(GL11.GL_BLEND);
			OpenGlHelper.glBlendFunc(770, 771, 1, 0);
			Tessellator tessellator = Tessellator.instance;
			GL11.glDisable(GL11.GL_TEXTURE_2D);

			tessellator.startDrawingQuads();
			int w = fontrenderer.getStringWidth(s)/2;
			tessellator.setColorRGBA_F(0.0F, 0.0F, 0.0F, 1.0F);
			tessellator.addVertex((double) (-w - 1), -1.0D, 0.0D);
			tessellator.addVertex((double) (-w - 1), 8.0D, 0.0D);
			tessellator.addVertex((double) (w + 1), 8.0D, 0.0D);
			tessellator.addVertex((double) (w + 1), -1.0D, 0.0D);
			tessellator.draw();

			GL11.glEnable(GL11.GL_TEXTURE_2D);
			GL11.glDepthMask(true);
			fontrenderer.drawString(s, -fontrenderer.getStringWidth(s)/2, 0, 0xFFFFFFFF);
			GL11.glEnable(GL11.GL_LIGHTING);
			GL11.glDisable(GL11.GL_BLEND);
			GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
			GL11.glPopMatrix();
		}
	}

	public static void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}
}
