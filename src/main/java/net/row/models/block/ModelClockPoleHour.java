package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelClockPoleHour extends ModelBase{

	final ModelRenderer Shape1;
	final ModelRenderer Shape2;

	public ModelClockPoleHour(){
		textureWidth = 32;
		textureHeight = 32;

		Shape1 = new ModelRenderer(this, 0, 12);
		Shape1.addBox(-1F, -1F, -9F, 2, 2, 0);
		Shape1.setRotationPoint(0F, 0F, 0F);
		Shape1.setTextureSize(32, 32);

		Shape2 = new ModelRenderer(this, 0, 14);
		Shape2.addBox(-0.5F, -4.5F, -9F, 1, 6, 0);
		Shape2.setRotationPoint(0F, 0F, 0F);
		Shape2.setTextureSize(32, 32);
	}

	public void renderAll(float scale){
		Shape1.render(scale);
		Shape2.render(scale);
	}
}
