package net.row.renderer.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.block.BlockLantern;
import net.row.helpers.RenderHelperRoW;

public class RendererLantern implements ISimpleBlockRenderingHandler{
	private int dir;
	private static final WavefrontObject model_floor = new WavefrontObject(new ResourceLocation("row", "models/blocks/lantern_floor.obj"));
	private static final WavefrontObject model_wall = new WavefrontObject(new ResourceLocation("row", "models/blocks/lantern_wall.obj"));
	private static final WavefrontObject model_ceiling = new WavefrontObject(new ResourceLocation("row", "models/blocks/lantern_ceiling.obj"));

	@Override
	public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer){
		dir = world.getBlockMetadata(x, y, z);
		Tessellator.instance.setColorOpaque(255, 255, 255);
		Tessellator.instance.addTranslation(x + 0.5F, y, z + 0.5F);
		Tessellator.instance.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		if(dir == 1)
			RenderHelperRoW.renderRT(model_floor, 0, 0, 0, 0, BlockLantern.getRenderIcon(), Tessellator.instance);
		else if(dir == 0)
			RenderHelperRoW.renderRT(model_ceiling, 0, 0, 0, 0, BlockLantern.getRenderIcon(), Tessellator.instance);
		else{
			float b = (dir == 3)?180:(dir == 4)?-90:(dir == 5)?90:0F;
			RenderHelperRoW.renderRT(model_wall, b, 0, 0, 0, BlockLantern.getRenderIcon(), Tessellator.instance);

		}
		Tessellator.instance.addTranslation(-x - 0.5F, -y, -z - 0.5F);
		return true;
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
		return BlockLantern.renderType;
	}
}
