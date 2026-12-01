package net.row.renderer.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.minecraftforge.common.util.ForgeDirection;
import net.row.block.BlockTrackNormal;
import net.row.helpers.RenderHelperRoW;
import net.row.registry.RoWConfig;
import net.row.tileentity.TileEntityTrackNormal;

public class RendererTrack implements ISimpleBlockRenderingHandler{
	protected final WavefrontObject cross = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/crossing.obj"));
	protected final WavefrontObject single = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/single.obj"));
	protected final WavefrontObject dead = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/dead.obj"));
	protected final WavefrontObject diagonal = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/diagonal.obj"));
	protected final WavefrontObject road = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/road.obj"));

	protected final WavefrontObject slope12 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/emb_slope_12.obj"));
	protected final WavefrontObject slope25 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/emb_slope_25.obj"));
	protected final WavefrontObject slope50 = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/emb_slope_50.obj"));

	protected final WavefrontObject rad30l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rad30l.obj"));
	protected final WavefrontObject rad30r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rad30r.obj"));
	protected final WavefrontObject rad60l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rad60l.obj"));
	protected final WavefrontObject rad60r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rad60r.obj"));
	protected final WavefrontObject rad90l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rad90l.obj"));
	protected final WavefrontObject rad90r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rad90r.obj"));

	protected final WavefrontObject par1l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/par1l.obj"));
	protected final WavefrontObject par1r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/par1r.obj"));
	protected final WavefrontObject par2l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/par2l.obj"));
	protected final WavefrontObject par2r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/par2r.obj"));
	protected final WavefrontObject par3l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/par3l.obj"));
	protected final WavefrontObject par3r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/par3r.obj"));

	protected final WavefrontObject rsw30r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rsw30r.obj"));
	protected final WavefrontObject rsw30l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rsw30l.obj"));
	protected final WavefrontObject rsw60r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rsw60r.obj"));
	protected final WavefrontObject rsw60l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rsw60l.obj"));
	protected final WavefrontObject rsw90r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rsw90r.obj"));
	protected final WavefrontObject rsw90l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/rsw90l.obj"));

	protected final WavefrontObject psw1l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/psw1l.obj"));
	protected final WavefrontObject psw1r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/psw1r.obj"));
	protected final WavefrontObject psw2l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/psw2l.obj"));
	protected final WavefrontObject psw2r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/psw2r.obj"));
	protected final WavefrontObject psw3l = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/psw3l.obj"));
	protected final WavefrontObject psw3r = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/psw3r.obj"));

	@Override
	public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer){
		if(RoWConfig.useTESR) return true;
		TileEntityTrackNormal tile = (TileEntityTrackNormal) world.getTileEntity(x, y, z);
		int dir = world.getBlockMetadata(x, y, z);
		Tessellator.instance.setColorOpaque(255, 255, 255);
		Tessellator.instance.addTranslation(x + 0.5F, y, z + 0.5F);
		Tessellator.instance.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		renderStatic(tile.type, dir, tile);
		Tessellator.instance.addTranslation(-x - 0.5F, -y, -z - 0.5F);
		return true;
	}

	public void renderStatic(int id, int dir, TileEntity te){
		if(id == 0 || id == 1){ // straight
			byte ln = (byte) ((id == 0) ? 1 : 16);
			for(byte e = 0; e < ln; e++){
				RenderHelperRoW.renderRT(single, 90F*dir, 0, 0, e, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
			}
		}else if(id == 2){ // crossing
			RenderHelperRoW.renderRT(cross, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
		}else if(id == 3){ // dead end
			RenderHelperRoW.renderRT(dead, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
		}else if(id == 4 || id == 5){ // diagonal
			byte ln = (byte) ((id == 4) ? 1 : 16);
			for(byte e = 0; e < ((id == 4) ? 1 : 16); e++){
				RenderHelperRoW.renderRT(diagonal, 45 + 90F*dir, 0, 0, e*1.3748F*1.0285F, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
			}
		}else if(id == 6 || id == 7 || id == 8){ // gradients
			/*int l = (id == 6) ? 12 : 25*(id - 6);
			Block base = te.getWorldObj().getBlock(te.xCoord, te.yCoord - 1, te.zCoord);
			IIcon ico = base.getIcon(te.getWorldObj(), te.xCoord, te.yCoord - 1, te.zCoord, ForgeDirection.UP.ordinal());
			if(ico != null){
				int colour = base.colorMultiplier(te.getWorldObj(), te.xCoord, te.yCoord - 1, te.zCoord);
				float f0 = (float) (colour >> 16 & 255)/255.0F;
				float f1 = (float) (colour >> 8 & 255)/255.0F;
				float f2 = (float) (colour & 255)/255.0F;
				float f4 = 1F;
				//if(this.field_147501_a == null){
				//	this.func_147497_a(TileEntityRendererDispatcher.instance);
				//}
				Tessellator.instance.setColorOpaque_F(f0*f4, f1*f4, f2*f4);
				switch(id){
					case 6:
						RenderHelperRoW.renderRT(slope12, 90F*dir, 0, 0, 0, ico, Tessellator.instance);
						break;
					case 7:
						RenderHelperRoW.renderRT(slope25, 90F*dir, 0, 0, 0, ico, Tessellator.instance);
						break;
					case 8:
						RenderHelperRoW.renderRT(slope50, 90F*dir, 0, 0, 0, ico, Tessellator.instance);
						break;
				}
			}
			//GL11.glRotatef((float) Math.toDegrees(Math.atan2(1, l)), 1F, 0F, 0F);
			//GL11.glTranslatef(0F, 0F, 0.5F);
			float scale = (float) Math.cos(Math.atan2(1, l));
			scale = (float) Math.sqrt(l*l + 2)/l;
			//GL11.glScalef(1F, 1F, scale);
			for(byte y = 0; y < l; y++){
				//single.renderAll();
				//GL11.glTranslatef(0F, 0F, 1F);
			}
			//GL11.glScalef(1F, 1F, l/scale);
			//GL11.glPopMatrix();*/
		}else if(id >= 9 && id <= 32){ // radial & parallel curves & switches
			switch(id){
				case 9:
					RenderHelperRoW.renderRT(rad30r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 10:
					RenderHelperRoW.renderRT(rad30l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 11:
					RenderHelperRoW.renderRT(rad60r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 12:
					RenderHelperRoW.renderRT(rad60l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 13:
					RenderHelperRoW.renderRT(rad90r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 14:
					RenderHelperRoW.renderRT(rad90l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 15:
					RenderHelperRoW.renderRT(rsw30r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					renderAfterStraight(13, 3, dir);
					break;
				case 16:
					RenderHelperRoW.renderRT(rsw30l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					renderAfterStraight(13, 3, dir);
					break;
				case 17:
					RenderHelperRoW.renderRT(rsw60r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					renderAfterStraight(18, 2, dir);
					break;
				case 18:
					RenderHelperRoW.renderRT(rsw60l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					renderAfterStraight(18, 2, dir);
					break;
				case 19:
					RenderHelperRoW.renderRT(rsw90r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					renderAfterStraight(22, 3, dir);
					break;
				case 20:
					RenderHelperRoW.renderRT(rsw90l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					renderAfterStraight(22, 3, dir);
					break;
				case 21:
					RenderHelperRoW.renderRT(par1r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 22:
					RenderHelperRoW.renderRT(par1l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 23:
					RenderHelperRoW.renderRT(par2r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 24:
					RenderHelperRoW.renderRT(par2l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 25:
					RenderHelperRoW.renderRT(par3r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 26:
					RenderHelperRoW.renderRT(par3l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 27:
					RenderHelperRoW.renderRT(psw1r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 28:
					RenderHelperRoW.renderRT(psw1l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 29:
					RenderHelperRoW.renderRT(psw2r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 30:
					RenderHelperRoW.renderRT(psw2l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 31:
					RenderHelperRoW.renderRT(psw3r, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
				case 32:
					RenderHelperRoW.renderRT(psw3l, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
					break;
			}
		}else if(id == 33){ // grade crossing
			RenderHelperRoW.renderRT(road, 90F*dir, 0, 0, 0, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
		}
	}

	public void renderAfterStraight(int s, int l, int dir){
		for(int i = s; i < s + l; i++){
			RenderHelperRoW.renderRT(single, 90F*dir, 0, 0, i, BlockTrackNormal.getRenderIcon(), Tessellator.instance);
		}
	}

	@Override
	public void renderInventoryBlock(Block block, int metadata, int modelId, RenderBlocks renderer){
	}

	@Override
	public boolean shouldRender3DInInventory(int modelId){
		return false;
	}

	@Override
	public int getRenderId(){
		return BlockTrackNormal.renderType;
	}
}
