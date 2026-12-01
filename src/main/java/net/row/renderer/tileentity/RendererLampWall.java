package net.row.renderer.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.row.models.block.ModelLampA;
import net.row.models.block.ModelLampB;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RendererLampWall extends TileEntitySpecialRenderer{
	protected final ModelLampA lampA = new ModelLampA();
	protected final ModelLampB lampB = new ModelLampB();
	protected final ResourceLocation lampATexture = new ResourceLocation("row:textures/blocks_maps/lamp_a.png");
	protected final ResourceLocation lampBTexture = new ResourceLocation("row:textures/blocks_maps/lamp_b.png");

	@Override
	public void renderTileEntityAt(TileEntity tileentity, double x, double y, double z, float f){
		GL11.glPushMatrix();
		GL11.glTranslated(x, y, z);
		renderBlock(tileentity.getWorldObj(), tileentity.xCoord, tileentity.yCoord, tileentity.zCoord);
		GL11.glPopMatrix();
	}

	public void renderBlock(World world, int i, int j, int k){
		GL11.glTranslatef(0.5F, 0F, 0.5F);
		GL11.glRotatef(-90F*world.getBlockMetadata(i, j, k) + 180, 0F, 1F, 0F);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		if(world.getBlockMetadata(i, j, k) > 3){
			GL11.glTranslatef(0F, 1F/16F, 0F);
			bindTexture(lampATexture);
			lampA.renderAll(0.0625F);
		}else{
			GL11.glRotatef(180F, 1F, 0F, 0F);
			GL11.glRotatef(180F, 0F, 1F, 0F);
			bindTexture(lampBTexture);
			lampB.renderAll(0.0625F);
		}
	}
}