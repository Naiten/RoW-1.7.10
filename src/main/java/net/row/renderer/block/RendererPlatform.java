package net.row.renderer.block;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.block.BlockPlatform;
import net.row.helpers.RenderHelperRoW;

public class RendererPlatform implements ISimpleBlockRenderingHandler{
	private int blockMetadata;
	private int attachedBlockMetadata;
	private int xOffset;
	private int yOffset;
	private int zOffset;
	private float rotation;
	private Block attachedBlock;
	private IIcon topIcon;
	private IIcon sidesIcon;
	private static final WavefrontObject topModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/platform/Platform_edge_top.obj"));
	private static final WavefrontObject sidesModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/platform/Platform_edge_sides.obj"));
	private static final WavefrontObject tallSidesModel = new WavefrontObject(new ResourceLocation("row", "models/blocks/platform/Platform_edge_sides_tall.obj"));

	@Override
	public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId, RenderBlocks renderer){
		blockMetadata = world.getBlockMetadata(x, y, z);
		topIcon = world.getBlock(x, y, z).getIcon(1, 0);
		if((blockMetadata & 3) == 2){xOffset = -1;}else if((blockMetadata & 3) == 0){xOffset = 1;}else{xOffset = 0;}
		if((blockMetadata & 3) == 3){zOffset = -1;}else if((blockMetadata & 3) == 1){zOffset = 1;}else{zOffset = 0;}
		if(Minecraft.getMinecraft().theWorld.getBlock(x, y - 1, z).equals(block)){yOffset = -1;}else{yOffset = 0;}

		attachedBlock = world.getBlock(x + xOffset, y + yOffset, z + zOffset);
		attachedBlockMetadata = world.getBlockMetadata(x + xOffset, y + yOffset, z + zOffset);
		if(attachedBlock.equals(Blocks.air)){
			attachedBlock = block;
		}
		sidesIcon = attachedBlock.getIcon(2, attachedBlockMetadata);
		Tessellator.instance.addTranslation(x + 0.5F, y - ((float) (blockMetadata & 4))/8, z + 0.5F);
		Tessellator.instance.setColorOpaque(255, 255, 255);
		Tessellator.instance.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		RenderHelperRoW.renderRT(topModel, (blockMetadata & 3)*90F, 0, 0, 0, topIcon, Tessellator.instance);
		if((blockMetadata & 12) == 0){
			RenderHelperRoW.renderRT(tallSidesModel, (blockMetadata & 3)*90F, 0, 0, 0, sidesIcon, Tessellator.instance);
		}else{
			RenderHelperRoW.renderRT(sidesModel, (blockMetadata & 3)*90F, 0, 0, 0, sidesIcon, Tessellator.instance);
		}
		Tessellator.instance.addTranslation(-x - 0.5F, -y + ((float) (blockMetadata & 4))/8, -z - 0.5F);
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
		return BlockPlatform.renderType;
	}
}
