package net.row.renderer.entity;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.row.entity.EntityTrackPreview;
import net.row.handlers.HandlerTrackOverlay;
import net.row.registry.RoWConfig;
import net.row.tileentity.TileEntityTrackNormal;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderTrackPreview extends Render{
	TileEntityTrackNormal tile = new TileEntityTrackNormal();

	public RenderTrackPreview(){
		shadowSize = 0F;
	}

	@Override
	public void doRender(Entity entity, double par2, double par4, double par6, float par8, float par9){
		tile.setWorldObj(entity.worldObj);
		tile.xCoord = (int) Math.floor(entity.posX);
		tile.yCoord = (int) Math.floor(entity.posY);
		tile.zCoord = (int) Math.floor(entity.posZ);

		int mId = ((EntityTrackPreview) entity).trackId;
		float angle = MathHelper.wrapAngleTo180_float(entity.rotationYaw - (mId == 4 || mId == 5 ? 45F : 0F));
		int dir = (int) Math.floor(4F*angle/360F + 0.5F) & 3;

		FMLClientHandler.instance().getClient().renderEngine
				.bindTexture(HandlerTrackOverlay.texture);

		GL11.glPushMatrix();
		GL11.glTranslated(par2, par4 + 6F/16, par6);
		GL11.glRotatef(dir*(-90F), 0F, 1F, 0F);
		if(RoWConfig.enableNoDepth)
			GL11.glDisable(GL11.GL_DEPTH_TEST);
		if(RoWConfig.enableTransparent)
			GL11.glEnable(GL11.GL_BLEND);
		GL11.glColor4d(RoWConfig.trackPreviewColour[0],
				RoWConfig.trackPreviewColour[1],
				RoWConfig.trackPreviewColour[2],
				RoWConfig.trackPreviewColour[3]);
		HandlerTrackOverlay.trackRenderer.renderStatic(mId, tile);
		HandlerTrackOverlay.trackRenderer.renderDynamic(mId, tile);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_DEPTH_TEST);

		GL11.glPopMatrix();
	}

	@Override
	protected ResourceLocation getEntityTexture(Entity entity){
		return null;
	}
}
