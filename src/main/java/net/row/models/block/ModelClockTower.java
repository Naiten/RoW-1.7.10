package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelClockTower extends ModelBase{
	public final ModelRenderer Shape1;
	public final ModelRenderer Shape2;
	public final ModelRenderer Shape3;

	public ModelClockTower(){
		textureWidth = 128;
		textureHeight = 128;

		Shape1 = new ModelRenderer(this, 16, 16);
		Shape1.addBox(-24F, -24F, -8F, 48, 48, 0);
		Shape1.setRotationPoint(0F, 0F, 0F);
		Shape1.setTextureSize(128, 128);

		Shape2 = new ModelRenderer(this, 0, 64);
		Shape2.addBox(-8F, -24F, 0F, 16, 32, 0);
		Shape2.setRotationPoint(0F, 0F, -8.1F);
		Shape2.setTextureSize(128, 128);

		Shape3 = new ModelRenderer(this, 32, 64);
		Shape3.addBox(-8F, -24F, 0F, 16, 32, 0);
		Shape3.setRotationPoint(0F, 0F, -8.2F);
		Shape3.setTextureSize(128, 128);
	}

	public void renderAll(float scale){
		Shape1.render(scale);
		Shape2.render(scale); // hour
		Shape3.render(scale); // minute
	}
}
