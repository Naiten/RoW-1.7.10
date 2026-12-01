package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelClockPoleMinute extends ModelBase{

	final ModelRenderer Shape2;

	public ModelClockPoleMinute(){
		textureWidth = 32;
		textureHeight = 32;

		Shape2 = new ModelRenderer(this, 0, 14);
		Shape2.addBox(-0.5F, -6.5F, -9F, 1, 8, 0);
		Shape2.setRotationPoint(0F, 0F, 0F);
		Shape2.setTextureSize(32, 32);
	}

	public void renderAll(float scale){
		Shape2.render(scale);
	}
}
