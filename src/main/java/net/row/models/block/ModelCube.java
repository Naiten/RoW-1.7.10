package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelCube extends ModelBase{
	final ModelRenderer Shape1;

	public ModelCube(){
		textureWidth = 16;
		textureHeight = 16;

		Shape1 = new ModelRenderer(this, 0, 0);
		Shape1.addBox(0F, 0F, 0F, 16, 16, 16);
		Shape1.setRotationPoint(-8F, -8F, -8F);
		Shape1.setTextureSize(64, 32);
	}

	public void renderAll(float scale){
		Shape1.render(scale);
	}
}
