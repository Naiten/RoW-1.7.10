package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.row.models.block.ModelClockTower;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererClockTower extends TileEntitySpecialRenderer{
	protected final ModelClockTower model = new ModelClockTower();

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double x, double y, double z, float f){
		GL11.glPushMatrix();
		GL11.glTranslated(x, y, z);
		renderBlock(tileentity.getWorldObj(), tileentity.xCoord, tileentity.yCoord, tileentity.zCoord);
		GL11.glPopMatrix();
	}

	public void renderBlock(World world, int i, int j, int k){
		float time = (float) world.getWorldTime();
		GL11.glTranslatef(0.5F, 0.5F, 0.5F);
		GL11.glRotatef(-world.getBlockMetadata(i, j, k)*90F + 180F, 0F, 1F, 0F);
		GL11.glTranslatef(0F, 0F, 15.5F/16);
		bindTexture(new ResourceLocation("row:textures/blocks_maps/clock_tower_base.png"));
		model.Shape1.rotateAngleZ = (float) Math.PI;
		model.Shape2.rotateAngleZ = (float) ((time)/12000F*2F*Math.PI); // hour
		model.Shape3.rotateAngleZ = (float) ((time)/12000F*24F*Math.PI + Math.PI); // minute
		model.renderAll(0.0625F);
	}
}