package net.row.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.row.container.RSContainerCrafting;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

public class GuiRSCrafting extends GuiContainer{
	private static final ResourceLocation texture = new ResourceLocation("textures/gui/container/crafting_table.png");

	public GuiRSCrafting(InventoryPlayer invPlayer, RoWRollingStock stock){
		super(new RSContainerCrafting(invPlayer, stock));
	}

	@Override
	protected void drawGuiContainerForegroundLayer(int param1, int param2){
		fontRendererObj.drawString(I18n.format("container.crafting"), 28, 6, 4210752);
		fontRendererObj.drawString(I18n.format("container.inventory"), 8, ySize - 96 + 2, 4210752);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(float f, int i, int j){
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		mc.getTextureManager().bindTexture(texture);
		drawTexturedModalRect((width - xSize)/2, (height - ySize)/2, 0, 0, xSize, ySize);
	}
}
