package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.obj.WavefrontObject;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererClockWall extends TileEntitySpecialRenderer{
	private static final WavefrontObject body = new WavefrontObject(new ResourceLocation("row", "models/blocks/clock_wall_body.obj"));
	private static final WavefrontObject hour = new WavefrontObject(new ResourceLocation("row", "models/blocks/clock_wall_hour.obj"));
	private static final WavefrontObject minute = new WavefrontObject(new ResourceLocation("row", "models/blocks/clock_wall_minute.obj"));
	private static final ResourceLocation texture = new ResourceLocation("row:textures/blocks_maps/clock_wall.png");

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double x, double y, double z, float f){
		GL11.glPushMatrix();
		GL11.glTranslated(x, y, z);
		renderBlock(tileentity.getWorldObj(), tileentity.xCoord, tileentity.yCoord, tileentity.zCoord);
		GL11.glPopMatrix();
	}

	public void renderBlock(World world, int i, int j, int k){
		float time = (float) world.getWorldTime();
		GL11.glTranslatef(0.5F, 0F, 0.5F);
		GL11.glRotatef(-90F*world.getBlockMetadata(i, j, k) + 90, 0F, 1F, 0F);
		GL11.glTranslatef(0F, 1F/16F, 0F);
		bindTexture(texture);
		body.renderAll();

		GL11.glTranslatef(-2F/16, 4F/16, 0F);
		GL11.glPushMatrix();
		GL11.glRotatef(-(time - 6000)/12000F*360F, 0.0F, 0.0F, 1.0F);
		hour.renderAll();
		GL11.glPopMatrix();
		GL11.glPushMatrix();
		GL11.glRotatef(-(time - 6000)/12000F*12*360F, 0.0F, 0.0F, 1.0F);
		minute.renderAll();
		GL11.glPopMatrix();

		GL11.glRotatef(180F, 0F, 1F, 0F);
		GL11.glPushMatrix();
		GL11.glRotatef(-(time - 6000)/12000F*360F, 0.0F, 0.0F, 1.0F);
		hour.renderAll();
		GL11.glPopMatrix();
		GL11.glPushMatrix();
		GL11.glRotatef(-(time - 6000)/12000F*12*360F, 0.0F, 0.0F, 1.0F);
		minute.renderAll();
		GL11.glPopMatrix();
	}
}