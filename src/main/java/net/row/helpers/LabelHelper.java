package net.row.helpers;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class LabelHelper{
	private static final FontRenderer fontrenderer = Minecraft.getMinecraft().fontRenderer;

	public static void drawStockLabel(String label, float labelHeight, float stockWidth){
		GL11.glPushMatrix();
		//Right side
		GL11.glTranslatef(0, labelHeight, 0);
		GL11.glScalef(-1F/32F, -1F/32F, 1F/32F);
		GL11.glTranslatef(0, 0, -(stockWidth + 0.05F/16F)*32);
		GL11.glDisable(GL11.GL_LIGHTING);
		fontrenderer.drawString(label, -fontrenderer.getStringWidth(label)/2 + 1, 1, 0xFF000000, false);
		GL11.glTranslatef(0F, 0F, -0.05F/16F);
		fontrenderer.drawString(label, -fontrenderer.getStringWidth(label)/2, 0, 0xFFFFFFFF, false);
		GL11.glTranslatef(0F, 0F, +0.05F/16F);

		//Left side
		GL11.glRotatef(180.0F, 0, 1, 0);
		GL11.glTranslatef(0, 0, -(stockWidth + 0.05F/16F)*32*2);
		fontrenderer.drawString(label, -fontrenderer.getStringWidth(label)/2 + 1, 1, 0xFF000000, false);
		GL11.glTranslatef(0F, 0F, -0.05F/16F);
		fontrenderer.drawString(label, -fontrenderer.getStringWidth(label)/2, 0, 0xFFFFFFFF, false);
		GL11.glEnable(GL11.GL_LIGHTING);
		GL11.glPopMatrix();
	}
}