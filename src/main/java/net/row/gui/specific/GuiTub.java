package net.row.gui.specific;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.row.container.specific.ContainerTub;
import net.row.stock.cart.CartCherepanovTub;
import org.lwjgl.opengl.GL11;

public class GuiTub extends GuiContainer{

	public GuiTub(InventoryPlayer invPlayer, CartCherepanovTub tub){
		super(new ContainerTub(invPlayer, tub));
		xSize = 176;
		ySize = 149;
	}

	@Override
	protected void drawGuiContainerForegroundLayer(int param1, int param2){
		fontRendererObj.drawString(StatCollector.translateToLocal("item.row.stock.cart_cherepanov_tub.name"), 8, 6, 4210752);
		fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 8, ySize - 96 + 2, 4210752);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(float f, int i, int j){
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		this.mc.getTextureManager().bindTexture(new ResourceLocation("row:textures/gui/gui_tub.png"));
		int posx = (width - xSize)/2;
		int posy = (height - ySize)/2;
		drawTexturedModalRect(posx, posy, 0, 0, xSize, ySize);
	}
}
