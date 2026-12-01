package net.row.renderer.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.block.BlockBench;
import net.row.helpers.RenderHelperRoW;

public class RendererBench implements ISimpleBlockRenderingHandler{
	private int blockMetadata;
	private static final WavefrontObject solitaryModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/bench/Bench_solitary.obj"));
	private static final WavefrontObject centerModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/bench/Bench_center.obj"));
	private static final WavefrontObject leftModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/bench/Bench_left.obj"));
	private static final WavefrontObject rightModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/bench/Bench_right.obj"));

	@Override
	public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer){
		blockMetadata = world.getBlockMetadata(x, y, z);
		boolean lower = BlockBench.isLowered(world, x, y, z);

		Tessellator.instance.setColorOpaque(255, 255, 255);
		Tessellator.instance.addTranslation(x + 0.5F, y - (lower?0.5F:0), z + 0.5F);
		Tessellator.instance.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		BlockBench bench = (BlockBench) block;
		if((blockMetadata & 12) == 12){
			RenderHelperRoW.renderRT(centerModel, (blockMetadata & 3)*90F, 0, 0, 0, bench.getRenderIcon(), Tessellator.instance);
		}else if((blockMetadata & 12) == 8){
			RenderHelperRoW.renderRT(leftModel, (blockMetadata & 3)*90F, 0, 0, 0, bench.getRenderIcon(), Tessellator.instance);
		}else if((blockMetadata & 12) == 4){
			RenderHelperRoW.renderRT(rightModel, (blockMetadata & 3)*90F, 0, 0, 0, bench.getRenderIcon(), Tessellator.instance);
		}else{
			RenderHelperRoW.renderRT(solitaryModel, (blockMetadata & 3)*90F, 0, 0, 0, bench.getRenderIcon(), Tessellator.instance);
		}
		Tessellator.instance.addTranslation(-x - 0.5F, -y + (lower?0.5F:0), -z - 0.5F);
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
		return BlockBench.renderType;
	}
}
