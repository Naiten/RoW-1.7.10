package net.row.models.loco.russian;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class CherepanovLeading extends ModelBase{
	final ModelRenderer Axle;
	final ModelRenderer Washer1;
	final ModelRenderer Washer2;
	final ModelRenderer Shape1;
	final ModelRenderer Shape2;
	final ModelRenderer Shape3;
	final ModelRenderer Shape4;
	final ModelRenderer Shape5;
	final ModelRenderer Shape6;
	final ModelRenderer Shape7;
	final ModelRenderer Shape11;
	final ModelRenderer Shape12;
	final ModelRenderer Shape13;
	final ModelRenderer Shape14;
	final ModelRenderer Shape15;
	final ModelRenderer Shape16;
	final ModelRenderer Shape17;

	public CherepanovLeading(){
		textureWidth = 256;
		textureHeight = 256;
		Axle = new ModelRenderer(this, 14, 0);
		Axle.addBox(-1F, -1F, -16F, 2, 2, 32);
		Axle.setRotationPoint(0F, 0F, 0F);
		Axle.setTextureSize(256, 256);
		Axle.mirror = true;
		setRotation(Axle, 0F, ((float) Math.PI/2F), 0F);
		Washer1 = new ModelRenderer(this, 0, 28);
		Washer1.addBox(0F, -2F, -2F, 1, 4, 4);
		Washer1.setRotationPoint(14F, 0F, 0F);
		Washer1.setTextureSize(256, 256);
		Washer1.mirror = true;
		setRotation(Washer1, 0F, 0F, 0F);
		Washer2 = new ModelRenderer(this, 0, 28);
		Washer2.addBox(0F, -2F, -2F, 1, 4, 4);
		Washer2.setRotationPoint(-15F, 0F, 0F);
		Washer2.setTextureSize(256, 256);
		Washer2.mirror = true;
		setRotation(Washer2, 0F, 0F, 0F);
		Shape1 = new ModelRenderer(this, 0, 16);
		Shape1.addBox(-2F, -5F, -14F, 4, 10, 2);
		Shape1.setRotationPoint(0F, 0F, 0F);
		Shape1.setTextureSize(256, 256);
		Shape1.mirror = true;
		setRotation(Shape1, 0F, ((float) Math.PI/2F), 0F);
		Shape2 = new ModelRenderer(this, 0, 0);
		Shape2.addBox(-4F, -4F, -14F, 8, 8, 2);
		Shape2.setRotationPoint(0F, 0F, 0F);
		Shape2.setTextureSize(256, 256);
		Shape2.mirror = true;
		setRotation(Shape2, 0F, ((float) Math.PI/2F), 0F);
		Shape3 = new ModelRenderer(this, 0, 10);
		Shape3.addBox(-5F, -2F, -14F, 10, 4, 2);
		Shape3.setRotationPoint(0F, 0F, 0F);
		Shape3.setTextureSize(256, 256);
		Shape3.mirror = true;
		setRotation(Shape3, 0F, ((float) Math.PI/2F), 0F);
		Shape4 = new ModelRenderer(this, 20, 0);
		Shape4.addBox(-6F, -2F, -12F, 12, 4, 1);
		Shape4.setRotationPoint(0F, 0F, 0F);
		Shape4.setTextureSize(256, 256);
		Shape4.mirror = true;
		setRotation(Shape4, 0F, ((float) Math.PI/2F), 0F);
		Shape5 = new ModelRenderer(this, 24, 5);
		Shape5.addBox(-5F, -4F, -12F, 10, 8, 1);
		Shape5.setRotationPoint(0F, 0F, 0F);
		Shape5.setTextureSize(256, 256);
		Shape5.mirror = true;
		setRotation(Shape5, 0F, ((float) Math.PI/2F), 0F);
		Shape6 = new ModelRenderer(this, 12, 16);
		Shape6.addBox(-4F, -5F, -12F, 8, 10, 1);
		Shape6.setRotationPoint(0F, 0F, 0F);
		Shape6.setTextureSize(256, 256);
		Shape6.mirror = true;
		setRotation(Shape6, 0F, ((float) Math.PI/2F), 0F);
		Shape7 = new ModelRenderer(this, 30, 14);
		Shape7.addBox(-2F, -6F, -12F, 4, 12, 1);
		Shape7.setRotationPoint(0F, 0F, 0F);
		Shape7.setTextureSize(256, 256);
		Shape7.mirror = true;
		setRotation(Shape7, 0F, ((float) Math.PI/2F), 0F);
		Shape11 = new ModelRenderer(this, 0, 16);
		Shape11.addBox(-2F, -5F, 12F, 4, 10, 2);
		Shape11.setRotationPoint(0F, 0F, 0F);
		Shape11.setTextureSize(256, 256);
		Shape11.mirror = true;
		setRotation(Shape11, 0F, ((float) Math.PI/2F), 0F);
		Shape12 = new ModelRenderer(this, 0, 0);
		Shape12.addBox(-4F, -4F, 12F, 8, 8, 2);
		Shape12.setRotationPoint(0F, 0F, 0F);
		Shape12.setTextureSize(256, 256);
		Shape12.mirror = true;
		setRotation(Shape12, 0F, ((float) Math.PI/2F), 0F);
		Shape13 = new ModelRenderer(this, 0, 10);
		Shape13.addBox(-5F, -2F, 12F, 10, 4, 2);
		Shape13.setRotationPoint(0F, 0F, 0F);
		Shape13.setTextureSize(256, 256);
		Shape13.mirror = true;
		setRotation(Shape13, 0F, ((float) Math.PI/2F), 0F);
		Shape14 = new ModelRenderer(this, 20, 0);
		Shape14.addBox(-6F, -2F, 11F, 12, 4, 1);
		Shape14.setRotationPoint(0F, 0F, 0F);
		Shape14.setTextureSize(256, 256);
		Shape14.mirror = true;
		setRotation(Shape14, 0F, ((float) Math.PI/2F), 0F);
		Shape15 = new ModelRenderer(this, 24, 5);
		Shape15.addBox(-5F, -4F, 11F, 10, 8, 1);
		Shape15.setRotationPoint(0F, 0F, 0F);
		Shape15.setTextureSize(256, 256);
		Shape15.mirror = true;
		setRotation(Shape15, 0F, ((float) Math.PI/2F), 0F);
		Shape16 = new ModelRenderer(this, 12, 16);
		Shape16.addBox(-4F, -5F, 11F, 8, 10, 1);
		Shape16.setRotationPoint(0F, 0F, 0F);
		Shape16.setTextureSize(256, 256);
		Shape16.mirror = true;
		setRotation(Shape16, 0F, ((float) Math.PI/2F), 0F);
		Shape17 = new ModelRenderer(this, 30, 14);
		Shape17.addBox(-2F, -6F, 11F, 4, 12, 1);
		Shape17.setRotationPoint(0F, 0F, 0F);
		Shape17.setTextureSize(256, 256);
		Shape17.mirror = true;
		setRotation(Shape17, 0F, ((float) Math.PI/2F), 0F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Axle.render(f5);
		Washer1.render(f5);
		Washer2.render(f5);
		Shape1.render(f5);
		Shape2.render(f5);
		Shape3.render(f5);
		Shape4.render(f5);
		Shape5.render(f5);
		Shape6.render(f5);
		Shape7.render(f5);
		Shape11.render(f5);
		Shape12.render(f5);
		Shape13.render(f5);
		Shape14.render(f5);
		Shape15.render(f5);
		Shape16.render(f5);
		Shape17.render(f5);
	}

	private void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
