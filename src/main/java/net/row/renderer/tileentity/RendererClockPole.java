package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.row.models.block.ModelClockPoleBase;
import net.row.models.block.ModelClockPoleHour;
import net.row.models.block.ModelClockPoleMinute;
import net.row.models.block.ModelClockPoleRim;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererClockPole extends TileEntitySpecialRenderer{
	protected final ModelClockPoleBase base = new ModelClockPoleBase();
	protected final ModelClockPoleRim rim = new ModelClockPoleRim();
	protected final ModelClockPoleHour hour = new ModelClockPoleHour();
	protected final ModelClockPoleMinute minute = new ModelClockPoleMinute();
	protected final ResourceLocation baseTexture = new ResourceLocation("row:textures/blocks_maps/clock_pole_base.png");
	protected final ResourceLocation rimTexture = new ResourceLocation("row:textures/blocks_maps/clock_pole_rim.png");

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double x, double y, double z, float f){
		GL11.glPushMatrix();
		GL11.glTranslated(x, y, z);
		renderBlock(tileentity.getWorldObj(), tileentity.xCoord, tileentity.yCoord, tileentity.zCoord);
		GL11.glPopMatrix();
	}

	public void renderBlock(World world, int x, int y, int z){
		float time = (float) world.getWorldTime();
		GL11.glTranslatef(0.5F, 1.5F, 0.5F);
		if((world.getBlock(x, y - 1, z) == Blocks.stone_slab
				|| world.getBlock(x, y - 1, z) == Blocks.wooden_slab)
				&& (world.getBlockMetadata(x, y-1, z) & 8) == 0){
			GL11.glTranslatef(0F, -0.5F, 0F);
		}
		GL11.glRotatef(180, 1F, 0F, 0F);
		bindTexture(baseTexture);
		base.renderAll(0.0625F);
		bindTexture(rimTexture);
		GL11.glTranslatef(0.0F, -2.4375F, 0.0F);
		for(byte u = 0; u <= 3; u++){
			GL11.glRotatef(u*90F, 0.0F, 1.0F, 0.0F);
			rim.renderAll(0.0625F);

			GL11.glPushMatrix();
			GL11.glRotatef((time - 6000)/12000F*360F, 0.0F, 0.0F, 1.0F);
			hour.renderAll(0.0625F);
			GL11.glPopMatrix();

			GL11.glPushMatrix();
			GL11.glRotatef((time - 6000)/12000F*12F*360F, 0.0F, 0.0F, 1.0F);
			minute.renderAll(0.0625F);
			GL11.glPopMatrix();
		}
	}
}