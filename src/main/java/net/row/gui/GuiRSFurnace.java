package net.row.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.row.container.RSContainerSmelting;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.plugin.IRSFurnace;
import org.lwjgl.opengl.GL11;

public class GuiRSFurnace extends GuiContainer{
	private static final ResourceLocation texture = new ResourceLocation("textures/gui/container/furnace.png");
	private RoWRollingStock parent;

	public <T extends RoWRollingStock & IRSFurnace> GuiRSFurnace(InventoryPlayer invPlayer, T stock){
		super(new RSContainerSmelting(invPlayer, stock));
		parent = stock;
	}

	@Override
	protected void drawGuiContainerForegroundLayer(int param1, int param2){
		String s = I18n.format(((IRSFurnace)parent).getFurnace().getInventoryName());
		fontRendererObj.drawString(s, xSize/2 - fontRendererObj.getStringWidth(s)/2, 6, 4210752);
		fontRendererObj.drawString(I18n.format("container.inventory"), 8, ySize - 96 + 2, 4210752);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(float f, int i, int j){
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		mc.getTextureManager().bindTexture(texture);
		int k = (width - xSize)/2;
		int l = (height - ySize)/2;
		drawTexturedModalRect(k, l, 0, 0, xSize, ySize);

		if(((IRSFurnace)parent).getFurnace().isFurnaceBurning()){
			int scale = ((IRSFurnace)parent).getFurnace().getBurnTimeRemainingScaled(13);
			drawTexturedModalRect(k + 56, l + 36 + 12 - scale, 176, 12 - scale, 14, scale + 1);
			scale = ((IRSFurnace)parent).getFurnace().getCookProgressScaled(24);
			drawTexturedModalRect(k + 79, l + 34, 176, 14, scale + 1, 16);
		}
	}
}
