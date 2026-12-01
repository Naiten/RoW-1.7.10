package net.row.renderer.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.block.BlockGagTrack;
import net.row.helpers.RenderHelperRoW;
import net.row.registry.RoWConfig;

public class RendererGagTrack implements ISimpleBlockRenderingHandler{
	public static final WavefrontObject gagISBRH = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/track_isbrh/track_gag.obj"));

	@Override
	public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer){
		if(!RoWConfig.drawBoxes) return false;
		Tessellator.instance.setColorOpaque(255, 255, 255);
		Tessellator.instance.addTranslation(x + 0.5F, y, z + 0.5F);
		Tessellator.instance.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		RenderHelperRoW.renderRT(gagISBRH, 0F, 0, 0, 0, BlockGagTrack.getRenderIcon(), Tessellator.instance);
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
		return BlockGagTrack.renderType;
	}
}
