package net.row.handlers;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.row.item.ItemTrack;
import net.row.registry.RoWConfig;
import net.row.registry.RoWItems;
import net.row.renderer.tileentity.RendererTrackNormal;
import net.row.tileentity.TileEntityTrackNormal;
import org.lwjgl.opengl.GL11;

public class HandlerTrackOverlay{
	public static final RendererTrackNormal trackRenderer = new RendererTrackNormal();
	public static final ResourceLocation texture = new ResourceLocation("row:textures/blocks_maps/tracks_ghost.png");

	private double pt, px, py, pz, dx, dy, dz;
	private int tx, ty, tz;
	TileEntityTrackNormal tile = new TileEntityTrackNormal();

	@SubscribeEvent
	public void onRenderEvent(RenderPlayerEvent.Pre event){
		if(Minecraft.getMinecraft().thePlayer != event.entityPlayer)
			return;
		if(event.entityPlayer.ridingEntity == null){
			if(event.entityPlayer.getCurrentEquippedItem() != null){
				if(event.entityPlayer.getCurrentEquippedItem().getItem().equals(RoWItems.itemTrack)){
					tx = (int) Math.floor(event.entityPlayer.posX);
					ty = (int) Math.floor(event.entityPlayer.posY);
					tz = (int) Math.floor(event.entityPlayer.posZ);
					while((event.entityPlayer.worldObj.isAirBlock(tx, ty, tz)
							|| ItemTrack.canReplaceBlock(event.entityPlayer.worldObj.getBlock(tx, ty, tz), true)) && ty > 0)
						--ty;
					if(ty < 0) return;
					tile.setWorldObj(event.entityPlayer.worldObj);
					tile.xCoord = tx;
					tile.yCoord = ty + 1;
					tile.zCoord = tz;
					int mId = event.entityPlayer.getCurrentEquippedItem().getItemDamage();
					float angle = MathHelper.wrapAngleTo180_float(event.entityPlayer.rotationYaw - (mId == 4 || mId == 5 ? 45F : 0F));
					int dir = (int) Math.floor(4F*angle/360F + 0.5F) & 3;
					if(mId >= 9 && mId <= 32 && (mId & 1) == 1)
						if(MathHelper.wrapAngleTo180_float(angle - dir*90) < 0)
							mId++;
					FMLClientHandler.instance().getClient().renderEngine.bindTexture(texture);
					GL11.glPushMatrix();
					pt = event.partialRenderTick;
					px = event.entityPlayer.prevPosX + (event.entityPlayer.posX - event.entityPlayer.prevPosX)*pt;
					py = event.entityPlayer.prevPosY + (event.entityPlayer.posY - event.entityPlayer.prevPosY)*pt;
					pz = event.entityPlayer.prevPosZ + (event.entityPlayer.posZ - event.entityPlayer.prevPosZ)*pt;
					dx = tile.xCoord + 0.5 - px;
					dy = tile.yCoord - py + 6F/16;
					dz = tile.zCoord + 0.5 - pz;
					GL11.glTranslated(dx, dy, dz);
					GL11.glRotatef(dir*(-90F), 0F, 1F, 0F);

					if(RoWConfig.enableNoDepth)
						GL11.glDisable(GL11.GL_DEPTH_TEST);
					if(RoWConfig.enableTransparent)
						GL11.glEnable(GL11.GL_BLEND);
					GL11.glColor4d(RoWConfig.trackPreviewColour[0],
							RoWConfig.trackPreviewColour[1],
							RoWConfig.trackPreviewColour[2],
							RoWConfig.trackPreviewColour[3]);
					trackRenderer.renderStatic(mId, tile);
					trackRenderer.renderDynamic(mId, tile);
					GL11.glDisable(GL11.GL_BLEND);
					GL11.glEnable(GL11.GL_DEPTH_TEST);

					GL11.glPopMatrix();
				}
			}
		}
	}
}
