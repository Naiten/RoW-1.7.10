package net.row.renderer.item;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IItemRenderer;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.obj.WavefrontObject;
import net.row.models.block.ModelCrate;
import org.lwjgl.opengl.GL11;

public class RenderMosin implements IItemRenderer{
	public final ModelBase model;
	protected final WavefrontObject body = (WavefrontObject) AdvancedModelLoader.loadModel(new ResourceLocation("row:models/mosin/body.obj"));
	ResourceLocation texture = new ResourceLocation("row:textures/cannon/mosin.png");

	public RenderMosin(){
		super();
		this.model = new ModelCrate();
	}

	@Override
	public boolean handleRenderType(ItemStack item, ItemRenderType type){
		return (type != ItemRenderType.INVENTORY) && (type != ItemRenderType.ENTITY);//type == ItemRenderType.EQUIPPED;
	}

	@Override
	public boolean shouldUseRenderHelper(ItemRenderType type, ItemStack item, ItemRendererHelper helper){
		return false;
	}

	@Override
	public void renderItem(ItemRenderType type, ItemStack item, Object... data){
		EntityClientPlayerMP player = (EntityClientPlayerMP) data[1];
		GL11.glPushMatrix();
		GL11.glRotatef(180F, 1F, 0F, 0F);
		GL11.glRotatef(70F, 0F, 0F, 1F);
		GL11.glTranslatef(0, -12/16F, 0);
		int l = player.getItemInUseCount();
		if(l != 0){
			GL11.glRotatef(80F, 0F, 0F, 1F);
			GL11.glTranslatef(0F, 3.5F/16F, -2/16F);
		}
		Minecraft.getMinecraft().renderEngine.bindTexture(texture);
		body.renderAll();
		GL11.glPopMatrix();
	}
}