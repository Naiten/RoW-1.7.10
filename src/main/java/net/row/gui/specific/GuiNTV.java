package net.row.gui.specific;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.row.container.specific.ContainerNTV;
import net.row.stock.cart.CartNTV;
import org.lwjgl.opengl.GL11;

public class GuiNTV extends GuiContainer{

	static final ResourceLocation bgLeft = new ResourceLocation("row:textures/gui/gui_ntv_left.png");
	static final ResourceLocation bgRight = new ResourceLocation("row:textures/gui/gui_ntv_right.png");

	public GuiNTV(InventoryPlayer inventory, CartNTV ntv){
		super(new ContainerNTV(inventory, ntv));
		xSize = 302;
		ySize = 256;
	}

	@Override
	protected void drawGuiContainerForegroundLayer(int param1, int param2){
		fontRendererObj.drawString(StatCollector.translateToLocal("item.row.stock.cart_ntv.name"), 8, 6, 4210752);
		fontRendererObj.drawString(StatCollector.translateToLocal("container.inventory"), 71, 140, 4210752);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(float f, int i, int j){
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		mc.getTextureManager().bindTexture(bgLeft);
		drawTexturedModalRect((width - xSize)/2, (height - ySize)/2, 0, 0, 256, ySize);
		mc.getTextureManager().bindTexture(bgRight);
		drawTexturedModalRect((width - xSize)/2 + 256, (height - ySize)/2, 0, 0, xSize - 256, ySize);
	}
}
