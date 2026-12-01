package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelClockPoleBase extends ModelBase{
	final ModelRenderer Shape1;
	final ModelRenderer Shape2;
	final ModelRenderer Shape3;
	final ModelRenderer Shape4;
	final ModelRenderer Shape5;
	final ModelRenderer Shape6;
	final ModelRenderer Shape7;
	final ModelRenderer Shape8;
	final ModelRenderer Shape9;
	final ModelRenderer Shape10;
	final ModelRenderer Shape11;

	public ModelClockPoleBase(){
		textureWidth = 128;
		textureHeight = 128;

		Shape1 = new ModelRenderer(this, 64, 0);
		Shape1.addBox(-6F, 0F, -6F, 12, 11, 12);
		Shape1.setRotationPoint(0F, 13F, 0F);
		Shape1.setTextureSize(64, 32);

		Shape2 = new ModelRenderer(this, 64, 23);
		Shape2.addBox(-5F, 0F, -5F, 10, 2, 10);
		Shape2.setRotationPoint(0F, 11F, 0F);
		Shape2.setTextureSize(64, 32);

		Shape3 = new ModelRenderer(this, 64, 35);
		Shape3.addBox(-4F, 0F, -4F, 8, 1, 8);
		Shape3.setRotationPoint(0F, 10F, 0F);
		Shape3.setTextureSize(64, 32);

		Shape4 = new ModelRenderer(this, 112, 0);
		Shape4.addBox(-2F, 0F, -2F, 4, 38, 4);
		Shape4.setRotationPoint(0F, -28F, 0F);
		Shape4.setTextureSize(64, 32);

		Shape5 = new ModelRenderer(this, 0, 0);
		Shape5.addBox(-8F, 0F, -8F, 16, 16, 16);
		Shape5.setRotationPoint(0F, -47F, 0F);
		Shape5.setTextureSize(64, 32);

		Shape6 = new ModelRenderer(this, 0, 32);
		Shape6.addBox(-7F, 0F, -7F, 14, 18, 14);
		Shape6.setRotationPoint(0F, -48F, 0F);
		Shape6.setTextureSize(64, 32);

		Shape7 = new ModelRenderer(this, 0, 64);
		Shape7.addBox(-5F, 0F, -5F, 10, 21, 10);
		Shape7.setRotationPoint(0F, -49F, 0F);
		Shape7.setTextureSize(64, 32);

		Shape8 = new ModelRenderer(this, 0, 95);
		Shape8.addBox(-3F, 0F, -3F, 6, 23, 6);
		Shape8.setRotationPoint(0F, -50F, 0F);
		Shape8.setTextureSize(64, 32);

		Shape9 = new ModelRenderer(this, 64, 49);
		Shape9.addBox(-1F, 0F, -1F, 2, 1, 2);
		Shape9.setRotationPoint(0F, -51F, 0F);
		Shape9.setTextureSize(64, 32);

		Shape10 = new ModelRenderer(this, 64, 44);
		Shape10.addBox(-1.5F, 0F, -1.5F, 3, 2, 3);
		Shape10.setRotationPoint(0F, -53F, 0F);
		Shape10.setTextureSize(64, 32);

		Shape11 = new ModelRenderer(this, 64, 52);
		Shape11.addBox(-0.5F, 0F, -0.5F, 1, 1, 1);
		Shape11.setRotationPoint(0F, -54F, 0F);
		Shape11.setTextureSize(64, 32);
	}

	public void renderAll(float scale){
		Shape1.render(scale);
		Shape2.render(scale);
		Shape3.render(scale);
		Shape4.render(scale);
		Shape5.render(scale);
		Shape6.render(scale);
		Shape7.render(scale);
		Shape8.render(scale);
		Shape9.render(scale);
		Shape10.render(scale);
		Shape11.render(scale);
	}
}
