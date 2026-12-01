package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.row.models.block.ModelCrate;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererCrate extends TileEntitySpecialRenderer{
	protected final ModelCrate crate = new ModelCrate();
	protected final ResourceLocation texture = new ResourceLocation("row:textures/blocks_maps/crate.png");

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double x, double y, double z, float f){
		GL11.glPushMatrix();
		GL11.glTranslated(x, y, z);
		bindTexture(texture);
		renderBlock(tileentity.getWorldObj().getBlockMetadata(
				tileentity.xCoord, tileentity.yCoord, tileentity.zCoord));
		GL11.glPopMatrix();
	}

	public void renderBlock(int meta){
		GL11.glTranslatef(0.5F, 0.0F, 0.5F);
		crate.renderAll(0.0625F);
		if(meta == 1){
			GL11.glTranslatef(0.0F, 0.5F, 0.0F);
			crate.renderAll(0.0625F);
		}
	}

	public ResourceLocation getTexture(){
		return texture;
	}
}