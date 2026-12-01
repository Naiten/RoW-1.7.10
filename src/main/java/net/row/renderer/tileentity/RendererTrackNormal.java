package net.row.renderer.tileentity;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.minecraftforge.common.util.ForgeDirection;
import net.row.helpers.RenderHelperRoW;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWConfig;
import net.row.tileentity.TileEntityTrackNormal;
import org.lwjgl.opengl.GL11;

// TODO fix gradients' models (triangles)
@SideOnly(Side.CLIENT)
public class RendererTrackNormal extends TileEntitySpecialRenderer{

	protected final WavefrontObject cross = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/crossing.obj"));
	protected final WavefrontObject road = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/crosswalk.obj"));
	protected final WavefrontObject dead = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/dead.obj"));
	protected final WavefrontObject single = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/single.obj"));
	protected final WavefrontObject diagonal = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/diagonal.obj"));
	protected final WavefrontObject radial = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/radial.obj"));

	protected final WavefrontObject rad30l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/rad30l.obj"));
	protected final WavefrontObject rad30r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/rad30r.obj"));
	protected final WavefrontObject rad60l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/rad60l.obj"));
	protected final WavefrontObject rad60r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/rad60r.obj"));
	protected final WavefrontObject rad90l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/rad90l.obj"));
	protected final WavefrontObject rad90r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/rad90r.obj"));

	protected final WavefrontObject par1l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/par1l.obj"));
	protected final WavefrontObject par1r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/par1r.obj"));
	protected final WavefrontObject par2l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/par2l.obj"));
	protected final WavefrontObject par2r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/par2r.obj"));
	protected final WavefrontObject par3l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/par3l.obj"));
	protected final WavefrontObject par3r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/par3r.obj"));

	protected final WavefrontObject psw1l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/psw1l.obj"));
	protected final WavefrontObject psw1r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/psw1r.obj"));
	protected final WavefrontObject psw2l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/psw2l.obj"));
	protected final WavefrontObject psw2r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/psw2r.obj"));
	protected final WavefrontObject psw3l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/psw3l.obj"));
	protected final WavefrontObject psw3r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/psw3r.obj"));

	protected final WavefrontObject rsw30r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw30r.obj"));
	protected final WavefrontObject rsw30l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw30l.obj"));
	protected final WavefrontObject rsw60r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw60r.obj"));
	protected final WavefrontObject rsw60l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw60l.obj"));
	protected final WavefrontObject rsw90r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw90r.obj"));
	protected final WavefrontObject rsw90l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw90l.obj"));

	protected final WavefrontObject rsw30_bcr = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw30_blade_curve_r.obj"));
	protected final WavefrontObject rsw30_bcl = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw30_blade_curve_l.obj"));
	protected final WavefrontObject rsw30_bsr = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw30_blade_straight_r.obj"));
	protected final WavefrontObject rsw30_bsl = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw30_blade_straight_l.obj"));

	protected final WavefrontObject rsw60_bcl = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw60_blade_curve_l.obj"));
	protected final WavefrontObject rsw60_bcr = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw60_blade_curve_r.obj"));
	protected final WavefrontObject rsw60_bsl = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw60_blade_straight_l.obj"));
	protected final WavefrontObject rsw60_bsr = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw60_blade_straight_r.obj"));

	protected final WavefrontObject rsw90_bcl = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw90_blade_curve_l.obj"));
	protected final WavefrontObject rsw90_bcr = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw90_blade_curve_r.obj"));
	protected final WavefrontObject rsw90_bsl = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw90_blade_straight_l.obj"));
	protected final WavefrontObject rsw90_bsr = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw90_blade_straight_r.obj"));

	protected final WavefrontObject rsw_link = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/switches/rsw_link.obj"));

	protected final WavefrontObject slope12 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/emb_slope_12.obj"));
	protected final WavefrontObject slope25 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/emb_slope_25.obj"));
	protected final WavefrontObject slope50 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/emb_slope_50.obj"));

	public static final WavefrontObject gag = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track/track_gag.obj"));

	protected final ResourceLocation texture = new ResourceLocation("row:textures/blocks_maps/tracks.png");
	protected static final ResourceLocation tx50 = new ResourceLocation("row:textures/pixel_transparent.png");
	public static final ResourceLocation tx100 = new ResourceLocation("row:textures/pixel_opaque.png");
	public final boolean[] useDisplayList = new boolean[30];
	public final int[] modelList = new int[30];
	protected final Tessellator tessellator = Tessellator.instance;

	public RendererTrackNormal(){
		for(byte l = 0; l < useDisplayList.length; l++){
			useDisplayList[l] = false;
			modelList[l] = GL11.glGenLists(1);
		}
	}

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double dx, double dy, double dz, float f){
		TileEntityTrackNormal tile = (TileEntityTrackNormal) tileentity;
		if(tile != null){
			if(tile.type < 0)
				return;
			tileentity.getWorldObj().theProfiler.startSection("railwayTracksRender");
			World world = tile.getWorldObj();
			int i = tile.xCoord;
			int j = tile.yCoord;
			int k = tile.zCoord;
			tessellator.setColorOpaque_I(RoWBlocks.trackNormal.getMixedBrightnessForBlock(world, i, j, k));
			int l = world.getLightBrightnessForSkyBlocks(i, j, k, 0);
			OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float) l%0x10000, (float) l/0x10000);
			GL11.glPushMatrix();
			GL11.glTranslatef((float) dx, (float) dy, (float) dz);
			GL11.glTranslatef(0.5F, 0F, 0.5F);
			int dir = world.getBlockMetadata(i, j, k);
			GL11.glRotatef(dir*(-90F), 0F, 1F, 0F);
			FMLClientHandler.instance().getClient().renderEngine.bindTexture(texture);
			if(RoWConfig.useTESR || tile.type == 6 || tile.type == 7 || tile.type == 8)
				renderStatic(tile.type, tile);
			renderDynamic(tile.type, tile);
			GL11.glPopMatrix();
			// rgba
			if(RoWConfig.drawBoxes)
				renderTrackBox(dx, dy, dz, 0x0000FFFF);
			tileentity.getWorldObj().theProfiler.endSection();
		}
	}

	public static void renderTrackBox(double dx, double dy, double dz, int colour){
		FMLClientHandler.instance().getClient().renderEngine.bindTexture(tx100);
		GL11.glPushMatrix();
		GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);

		GL11.glTranslated(dx + .5F, dy, dz + .5F);

		if(RoWConfig.enableTransparent)
			GL11.glEnable(GL11.GL_BLEND);
		// rgba
		GL11.glColor4f(
				(colour & 0xFF000000)*1F/0xFF000000,
				(colour & 0x00FF0000)*1F/0x00FF0000,
				(colour & 0x0000FF00)*1F/0x0000FF00,
				(colour & 0x000000FF)*1F/0x000000FF);
		gag.renderAll();

		GL11.glDisable(GL11.GL_BLEND);
		GL11.glPopAttrib();
		GL11.glPopMatrix();
	}

	public void renderStatic(int id, TileEntityTrackNormal te){
		GL11.glPushMatrix();
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		float p = te.progress/10F;
		if(id == 0 || id == 1){ // straight
			byte ln = (byte) ((id == 0) ? 1 : 16);
			for(byte e = 0; e < ln; e++){
				single.renderAll();
				GL11.glTranslatef(0F, 0F, 1F);
			}
		}else if(id == 33){ // grade crossing
			road.renderAll();
		}else if(id == 2){ // crossing
			cross.renderAll();
		}else if(id == 3){ // dead end
			dead.renderAll();
		}else if(id == 4 || id == 5){ // diagonal
			GL11.glRotatef(45F, 0F, 1F, 0F);
			GL11.glScalef(1F, 1F, 1.0285F);
			for(byte e = 0; e < ((id == 4) ? 1 : 16); e++){
				diagonal.renderAll();
				GL11.glTranslatef(0F, 0F, 1.3748F);
			}
		}else if(id == 6 || id == 7 || id == 8){ // gradients
			int l = (id == 6) ? 12 : 25*(id - 6);
			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, -0.5F);
			Block base = te.getWorldObj().getBlock(te.xCoord, te.yCoord - 1, te.zCoord);
			IIcon ico = base.getIcon(te.getWorldObj(), te.xCoord, te.yCoord - 1, te.zCoord, ForgeDirection.UP.ordinal());
			if(ico != null){
				// this.bindTexture(gravel);
				int colour = base.colorMultiplier(te.getWorldObj(), te.xCoord, te.yCoord - 1, te.zCoord);
				float f0 = (float) (colour >> 16 & 255)/255.0F;
				float f1 = (float) (colour >> 8 & 255)/255.0F;
				float f2 = (float) (colour & 255)/255.0F;
				float f4 = 0.8F;
				// GL11.glColor3f(f0, f1, f2);
				if(this.field_147501_a == null){
					this.func_147497_a(TileEntityRendererDispatcher.instance);
				}
				bindTexture(TextureMap.locationBlocksTexture);
				tessellator.startDrawing(GL11.GL_TRIANGLES);
				// tessellator.setColorOpaque_I(world.getBlock(i, j - 1, k).colorMultiplier(world, i, j - 1, k));
				tessellator.setColorOpaque_F(f0*f4, f1*f4, f2*f4);
				switch(id){
					case 6:
						RenderHelperRoW.renderRT(slope12, 0, 0, 0, 0, ico, tessellator);
						break;
					case 7:
						RenderHelperRoW.renderRT(slope25, 0, 0, 0, 0, ico, tessellator);
						break;
					case 8:
						RenderHelperRoW.renderRT(slope50, 0, 0, 0, 0, ico, tessellator);
						break;
				}
				tessellator.draw();
				bindTexture(texture);
			}
			GL11.glRotatef((float) Math.toDegrees(Math.atan2(1, l)), 1F, 0F, 0F);
			GL11.glTranslatef(0F, 0F, 0.5F);
			//float scale = (float) Math.cos(Math.atan2(1, l));
			float scale = (float) Math.sqrt(l*l + 2)/l;
			GL11.glScalef(1F, 1F, scale);
			for(byte y = 0; y < l; y++){
				single.renderAll();
				GL11.glTranslatef(0F, 0F, 1F);
			}
			GL11.glScalef(1F, 1F, l/scale);
			GL11.glPopMatrix();
		}else if(id >= 9 && id <= 32){ // radial & parallel
			switch(id){
				case 9:
					rad30r.renderAll();
					break;
				case 10:
					rad30l.renderAll();
					break;
				case 11:
					rad60r.renderAll();
					break;
				case 12:
					rad60l.renderAll();
					break;
				case 13:
					rad90r.renderAll();
					break;
				case 14:
					rad90l.renderAll();
					break;

				case 15:
					rsw30r.renderAll();
					renderAfterStraight(13, 3);
					break;
				case 16:
					rsw30l.renderAll();
					renderAfterStraight(13, 3);
					break;
				case 17:
					rsw60r.renderAll();
					renderAfterStraight(18, 2);
					break;
				case 18:
					rsw60l.renderAll();
					renderAfterStraight(18, 2);
					break;
				case 19:
					rsw90r.renderAll();
					renderAfterStraight(22, 3);
					break;
				case 20:
					rsw90l.renderAll();
					renderAfterStraight(22, 3);
					break;

				case 21:
					par1r.renderAll();
					break;
				case 22:
					par1l.renderAll();
					break;
				case 23:
					par2r.renderAll();
					break;
				case 24:
					par2l.renderAll();
					break;
				case 25:
					par3r.renderAll();
					break;
				case 26:
					par3l.renderAll();
					break;

				case 27:
					psw1r.renderAll();
					break;
				case 28:
					psw1l.renderAll();
					break;
				case 29:
					psw2r.renderAll();
					break;
				case 30:
					psw2l.renderAll();
					break;
				case 31:
					psw3r.renderAll();
					break;
				case 32:
					psw3l.renderAll();
					break;
			}
		}
		GL11.glPopMatrix();
	}

	public void renderDynamic(int id, TileEntityTrackNormal te){
		GL11.glPushMatrix();
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		float p = te.progress/10F;
		if(id == 15){
			GL11.glPushMatrix();
			GL11.glTranslatef(13/16F, 0F, 56/16F);
			GL11.glRotatef(p*2.2F, 0F, 1F, 0F);
			rsw30_bsr.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(-10/16F, 0F, 56/16F);
			GL11.glRotatef((1 - p)*-2.2F, 0F, 1F, 0F);
			rsw30_bcr.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, 16/16F);
			GL11.glTranslatef(-(p*2 - 1)/16F, 0F, 0F);
			rsw_link.renderAll();
			GL11.glPopMatrix();
		}
		if(id == 16){
			GL11.glPushMatrix();
			GL11.glTranslatef(-13/16F, 0F, 56/16F);
			GL11.glRotatef(p*-2.2F, 0F, 1F, 0F);
			rsw30_bsl.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(10/16F, 0F, 56/16F);
			GL11.glRotatef((1 - p)*2.2F, 0F, 1F, 0F);
			rsw30_bcl.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, 16/16F);
			GL11.glTranslatef((p*2 - 1)/16F, 0F, 0F);
			rsw_link.renderAll();
			GL11.glPopMatrix();
		}
		if(id == 17 || id == 27 || id == 29 || id == 31){
			GL11.glPushMatrix();
			GL11.glTranslatef(13/16F, 0F, 84/16F);
			GL11.glRotatef(p*2.2F, 0F, 1F, 0F);
			rsw60_bsr.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(-9.5F/16F, 0F, 84/16F);
			GL11.glRotatef((1 - p)*-2.2F, 0F, 1F, 0F);
			rsw60_bcr.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, 32/16F);
			GL11.glTranslatef(-(p*2 - 1)/16F, 0F, 0F);
			rsw_link.renderAll();
			GL11.glPopMatrix();
		}
		if(id == 18 || id == 28 || id == 30 || id == 32){
			GL11.glPushMatrix();
			GL11.glTranslatef(-13/16F, 0F, 86/16F);
			GL11.glRotatef(p*-2.2F, 0F, 1F, 0F);
			rsw60_bsl.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(9.5F/16F, 0F, 86/16F);
			GL11.glRotatef((1 - p)*2.2F, 0F, 1F, 0F);
			rsw60_bcl.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, 32/16F);
			GL11.glTranslatef((p*2 - 1)/16F, 0F, 0F);
			rsw_link.renderAll();
			GL11.glPopMatrix();
		}
		if(id == 19){
			GL11.glPushMatrix();
			GL11.glTranslatef(13/16F, 0F, 92/16F);
			GL11.glRotatef(p*2.4F, 0F, 1F, 0F);
			rsw90_bsr.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(-10F/16F, 0F, 92/16F);
			GL11.glRotatef((1 - p)*-2.4F, 0F, 1F, 0F);
			rsw90_bcr.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, 32/16F);
			GL11.glTranslatef(-(p*2 - 1)/16F, 0F, 0F);
			rsw_link.renderAll();
			GL11.glPopMatrix();
		}
		if(id == 20){
			GL11.glPushMatrix();
			GL11.glTranslatef(-13/16F, 0F, 92/16F);
			GL11.glRotatef(p*-2.4F, 0F, 1F, 0F);
			rsw90_bsl.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(10F/16F, 0F, 92/16F);
			GL11.glRotatef((1 - p)*2.4F, 0F, 1F, 0F);
			rsw90_bcl.renderAll();
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 0F, 32/16F);
			GL11.glTranslatef((p*2 - 1)/16F, 0F, 0F);
			rsw_link.renderAll();
			GL11.glPopMatrix();
		}
		GL11.glPopMatrix();
	}

	public void renderAfterStraight(int s, int l){
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F, s);
		for(byte i = 0; i < l; i++){
			single.renderAll();
			GL11.glTranslatef(0F, 0F, 1F);
		}
		GL11.glPopMatrix();
	}
}
