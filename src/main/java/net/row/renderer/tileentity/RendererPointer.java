package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.row.helpers.RotationHelper;
import net.row.models.block.pointer.*;
import net.row.registry.RoWBlocks;
import net.row.tileentity.TileEntityPointer;
import net.row.tileentity.TileEntityTrackNormal;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererPointer extends TileEntitySpecialRenderer{
	protected final ModelBase frame = new PointerFrame();
	protected final ModelBase frame_inv = new PointerFrameInverted();
	protected final ModelBase levera = new PointerLeverA();
	protected final ModelBase leverb = new PointerLeverB();
	protected final ModelBase arrow = new PointerArrow();
	protected final ModelBase lamp = new PointerLightBox();
	protected final ResourceLocation pointerTexture = new ResourceLocation("row:textures/blocks_maps/pointer.png");

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double d, double d1, double d2, float f){
		GL11.glPushMatrix();
		GL11.glTranslatef((float) d, (float) d1, (float) d2);
		TileEntityPointer tile = (TileEntityPointer) tileentity;
		renderBlock(tile, tile.getWorldObj(), tile.xCoord, tile.yCoord, tile.zCoord);
		GL11.glPopMatrix();
	}

	public void renderBlock(TileEntityPointer tile, World world, int i, int j, int k){
		if(tile != null){
			boolean flag = true;
			int dir = tile.dir;
			int mtd = world.getBlockMetadata(i, j, k);
			int[] s = RotationHelper.rotateXZByDir((tile.inverted ? 2 : -2), -1, dir);
			int[] s2 = RotationHelper.rotateXZByDir((tile.inverted ? 2 : -2), -2, dir);
			float[] sh = RotationHelper.rotateXZByDir((tile.inverted ? -0.25F : 0.25F), 0, dir);
			float signAngle = 0;
			float p = 0;
			TileEntityTrackNormal tiler = null;
			if(world.getBlock(i + s[0], j, k + s[1]) == RoWBlocks.trackNormal){
				tiler = (TileEntityTrackNormal) world.getTileEntity(i + s[0], j, k + s[1]);
			}else if(world.getBlock(i + s2[0], j, k + s2[1]) == RoWBlocks.trackNormal){
				tiler = (TileEntityTrackNormal) world.getTileEntity(i + s2[0], j, k + s2[1]);
				if(tiler.type < 17 || (tiler.type > 20 && tiler.type < 27) || tiler.type > 32){
					tiler = null;
				}
			}
			if(tiler != null){
				p = tiler.progress;
				flag = (tiler.type & 1) == 1;
				if(tiler.type >= 15 && tiler.type <= 32){
					signAngle = -90F*p/10F*(flag ? -1 : 1);
				}
			}

			GL11.glPushMatrix();
			GL11.glTranslatef(0.5F, 0F, 0.5F);
			GL11.glTranslatef(sh[0], 0F, sh[1]);
			GL11.glRotatef(dir*-90F - 90F, 0F, 1F, 0F);
			bindTexture(pointerTexture);
			if(tile.inverted)
				frame.render(null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			else
				frame_inv.render(null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			GL11.glPushMatrix();
			GL11.glTranslatef(4F/16F, 0F, 0F);
			GL11.glRotatef(-signAngle - 90F, 0F, 1F, 0F);
			if(mtd == 0)
				arrow.render(null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			else{
				GL11.glRotatef(90F, 0F, 1F, 0F);
				lamp.render(null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			}
			GL11.glPopMatrix();
			GL11.glPushMatrix();
			GL11.glTranslatef(0F, 4F/16F, 0.5F/16F);
			GL11.glRotatef((-22F + 44F*p/10F)*(flag ? 1 : -1), 1F, 0F, 0F);
			levera.render(null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			GL11.glTranslatef(-0.5F/16F, 0F/16F, -0.5F/16F);
			GL11.glRotatef(-180F*(10 - p)/10F*(flag ? 1 : 0), 0F, 1F, 0F);
			GL11.glRotatef(-180F*p/10F*(flag ? 0 : 1), 0F, 1F, 0F);
			leverb.render(null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
			GL11.glPopMatrix();
			GL11.glPopMatrix();
		}
	}
}