package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.row.models.block.ModelLampPole;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererLampPole extends TileEntitySpecialRenderer{
	protected final ModelLampPole lampPole = new ModelLampPole();
	protected final ResourceLocation lampTexture = new ResourceLocation("row:textures/blocks_maps/lamp_b.png");

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double x, double y, double z, float f){
		GL11.glPushMatrix();
		GL11.glTranslated(x, y, z);
		renderBlock(tileentity.getWorldObj(), tileentity.xCoord, tileentity.yCoord, tileentity.zCoord);
		GL11.glPopMatrix();
	}

	public void renderBlock(World world, int x, int y, int z){
		GL11.glTranslatef(0.5F, 0F, 0.5F);
		GL11.glTranslatef(0F, 3F, 0F);
		if((world.getBlock(x, y - 1, z) == Blocks.stone_slab
				|| world.getBlock(x, y - 1, z) == Blocks.wooden_slab)
				&& (world.getBlockMetadata(x, y-1, z) & 8) == 0){
			GL11.glTranslatef(0F, -0.5F, 0F);
		}
		bindTexture(lampTexture);
		lampPole.renderAll(0.0625F);
	}
}