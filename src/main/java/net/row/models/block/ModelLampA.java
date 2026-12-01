package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.row.renderer.util.RenderUtils;

import static net.row.renderer.util.RenderUtils.setRotation;

public class ModelLampA extends ModelBase{
	final ModelRenderer Plate1;
	final ModelRenderer Plate2;
	final ModelRenderer Plate3;
	final ModelRenderer Plate4;
	final ModelRenderer Rod1;
	final ModelRenderer Rod2;
	final ModelRenderer Rod3;
	final ModelRenderer Rod4;
	final ModelRenderer Frame1;
	final ModelRenderer Frame2;
	final ModelRenderer Frame3;
	final ModelRenderer Frame4;
	final ModelRenderer Frame5;
	final ModelRenderer Frame6;
	final ModelRenderer Frame7;
	final ModelRenderer Frame8;
	final ModelRenderer Shape7;
	final ModelRenderer Shape8;
	final ModelRenderer Shape9;
	final ModelRenderer Shape10;
	final ModelRenderer Shape11;
	final ModelRenderer Shape12;
	final ModelRenderer Shape13;
	final ModelRenderer Shape14;

	public ModelLampA(){
		textureWidth = 32;
		textureHeight = 32;

		Plate1 = new ModelRenderer(this, 0, 0);
		Plate1.addBox(-1F, -3F, 0F, 2, 1, 1);
		Plate1.setRotationPoint(0F, -12F, 7F);
		Plate1.setTextureSize(32, 32);
		Plate2 = new ModelRenderer(this, 0, 2);
		Plate2.addBox(-1.5F, 2F, 0F, 3, 1, 1);
		Plate2.setRotationPoint(0F, -12F, 7F);
		Plate2.setTextureSize(32, 32);

		Plate3 = new ModelRenderer(this, 0, 4);
		Plate3.addBox(-2F, -2F, 0F, 4, 4, 1);
		Plate3.setRotationPoint(0F, -12F, 7F);
		Plate3.setTextureSize(32, 32);

		Plate4 = new ModelRenderer(this, 0, 9);
		Plate4.addBox(-0.5F, -4F, 0F, 1, 1, 1);
		Plate4.setRotationPoint(0F, -12F, 7F);
		Plate4.setTextureSize(32, 32);

		Rod1 = new ModelRenderer(this, 0, 11);
		Rod1.addBox(-0.5F, -0.5F, -8F, 1, 1, 8);
		Rod1.setRotationPoint(0F, -12F, 7F);
		Rod1.setTextureSize(32, 32);

		Rod2 = new ModelRenderer(this, 0, 11);
		Rod2.addBox(-1F, -1F, -1F, 2, 2, 0);
		Rod2.setRotationPoint(0F, -12F, 7F);
		Rod2.setTextureSize(32, 32);

		Rod3 = new ModelRenderer(this, 0, 13);
		Rod3.addBox(-0.5F, -0.5F, -7F, 1, 1, 0);
		Rod3.setRotationPoint(0F, -12F, 7F);
		Rod3.setTextureSize(32, 32);

		Rod4 = new ModelRenderer(this, 0, 12);
		Rod4.addBox(0F, -3.5F, -8F, 0, 3, 8);
		Rod4.setRotationPoint(0F, -12F, 7F);
		Rod4.setTextureSize(32, 32);

		Frame1 = new ModelRenderer(this, 0, 14);
		Frame1.addBox(-0.5F, 0F, -0.5F, 1, 1, 1);
		Frame1.setRotationPoint(0F, -12F, 0F);
		Frame1.setTextureSize(32, 32);

		Frame2 = new ModelRenderer(this, 0, 16);
		Frame2.addBox(-1F, 1F, -1F, 2, 1, 2);
		Frame2.setRotationPoint(0F, -12F, 0F);
		Frame2.setTextureSize(32, 32);

		Frame3 = new ModelRenderer(this, 0, 23);
		Frame3.addBox(-1.5F, 2F, -1.5F, 3, 1, 3);
		Frame3.setRotationPoint(0F, -12F, 0F);
		Frame3.setTextureSize(32, 32);

		Frame4 = new ModelRenderer(this, 12, 0);
		Frame4.addBox(-3F, 3F, -3F, 6, 1, 6);
		Frame4.setRotationPoint(0F, -12F, 0F);
		Frame4.setTextureSize(32, 32);

		Frame5 = new ModelRenderer(this, 10, 8);
		Frame5.addBox(-1.5F, 9F, -1.5F, 3, 1, 3);
		Frame5.setRotationPoint(0F, -12F, 0F);
		Frame5.setTextureSize(32, 32);

		Frame6 = new ModelRenderer(this, 10, 16);
		Frame6.addBox(-1F, 9.5F, -1F, 2, 1, 2);
		Frame6.setRotationPoint(0F, -12F, 0F);
		Frame6.setTextureSize(32, 32);

		Frame7 = new ModelRenderer(this, 4, 14);
		Frame7.addBox(-0.5F, 10F, -0.5F, 1, 1, 1);
		Frame7.setRotationPoint(0F, -12F, 0F);
		Frame7.setTextureSize(32, 32);

		Frame8 = new ModelRenderer(this, 10, 12);
		Frame8.addBox(-1F, 7.5F, -1F, 2, 2, 2);
		Frame8.setRotationPoint(0F, -12F, 0F);
		Frame8.setTextureSize(32, 32);

		Shape7 = new ModelRenderer(this, 30, 10);
		Shape7.addBox(0F, 0F, 0F, 1, 6, 0);
		Shape7.setRotationPoint(-2.5F, -8F, -2.5F);
		Shape7.setTextureSize(32, 32);

		Shape8 = new ModelRenderer(this, 28, 10);
		Shape8.addBox(-1F, 0F, 0F, 1, 6, 0);
		Shape8.setRotationPoint(2.5F, -8F, -2.5F);
		Shape8.setTextureSize(32, 32);

		Shape9 = new ModelRenderer(this, 26, 10);
		Shape9.addBox(0F, 0F, 0F, 1, 6, 0);
		Shape9.setRotationPoint(-2.5F, -8F, 2.5F);
		Shape9.setTextureSize(32, 32);

		Shape10 = new ModelRenderer(this, 24, 10);
		Shape10.addBox(-1F, 0F, 0F, 1, 6, 0);
		Shape10.setRotationPoint(2.5F, -8F, 2.5F);
		Shape10.setTextureSize(32, 32);

		Shape11 = new ModelRenderer(this, 30, 15);
		Shape11.addBox(0F, 0F, 0F, 0, 6, 1);
		Shape11.setRotationPoint(-2.5F, -8F, -2.5F);
		Shape11.setTextureSize(32, 32);

		Shape12 = new ModelRenderer(this, 28, 15);
		Shape12.addBox(0F, 0F, 0F, 0, 6, 1);
		Shape12.setRotationPoint(2.5F, -8F, -2.5F);
		Shape12.setTextureSize(32, 32);

		Shape13 = new ModelRenderer(this, 26, 15);
		Shape13.addBox(0F, 0F, -1F, 0, 6, 1);
		Shape13.setRotationPoint(2.5F, -8F, 2.5F);
		Shape13.setTextureSize(32, 32);

		Shape14 = new ModelRenderer(this, 24, 15);
		Shape14.addBox(0F, 0F, -1F, 0, 6, 1);
		Shape14.setRotationPoint(-2.5F, -8F, 2.5F);
		Shape14.setTextureSize(32, 32);

		setRotation(Rod2, 0F, 0F, 0.7853982F);
		setRotation(Rod3, 0F, 0F, 0.7853982F);
		setRotation(Shape7, 0.1745329F, 0F, -0.1745329F);
		setRotation(Shape8, 0.1745329F, 0F, 0.1745329F);
		setRotation(Shape9, -0.1745329F, 0F, -0.1745329F);
		setRotation(Shape10, -0.1745329F, 0F, 0.1745329F);
		setRotation(Shape11, 0.1745329F, 0F, -0.1745329F);
		setRotation(Shape12, 0.1745329F, 0F, 0.1745329F);
		setRotation(Shape13, -0.1745329F, 0F, 0.1745329F);
		setRotation(Shape14, -0.1745329F, 0F, -0.1745329F);
	}

	public void renderAll(float scale){
		Plate1.render(scale);
		Plate2.render(scale);
		Plate3.render(scale);
		Plate4.render(scale);
		Rod1.render(scale);
		Rod2.render(scale);
		Rod3.render(scale);
		Rod4.render(scale);
		Frame1.render(scale);
		Frame2.render(scale);
		Frame3.render(scale);
		Frame4.render(scale);
		Frame5.render(scale);
		Frame6.render(scale);
		Frame7.render(scale);
		Frame8.render(scale);
		Shape7.render(scale);
		Shape8.render(scale);
		Shape9.render(scale);
		Shape10.render(scale);
		Shape11.render(scale);
		Shape12.render(scale);
		Shape13.render(scale);
		Shape14.render(scale);
	}
}