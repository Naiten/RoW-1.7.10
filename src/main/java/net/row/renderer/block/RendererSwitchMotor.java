package net.row.renderer.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.block.BlockSwitchMotor;
import net.row.helpers.RenderHelperRoW;

public class RendererSwitchMotor implements ISimpleBlockRenderingHandler{
	private int blockMetadata;
	private static final WavefrontObject motorModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/switchMotor.obj"));

	@Override
	public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer){
		blockMetadata = world.getBlockMetadata(x, y, z);
		Tessellator.instance.setColorOpaque(255, 255, 255);
		Tessellator.instance.addTranslation(x + 0.5F, y, z + 0.5F);
		Tessellator.instance.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		RenderHelperRoW.renderRT(motorModel, (blockMetadata & 3)*90F, 0, 0, 0, ((BlockSwitchMotor) block).getRenderIcon(), Tessellator.instance);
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
		return BlockSwitchMotor.renderType;
	}
}
