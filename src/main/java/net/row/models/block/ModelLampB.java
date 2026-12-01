package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelLampB extends ModelBase{
	public final ModelRenderer box;
	public final ModelRenderer box1;
	public final ModelRenderer box2;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer box5;
	public final ModelRenderer box6;
	public final ModelRenderer box7;
	public final ModelRenderer chain;
	public final ModelRenderer frame1;
	public final ModelRenderer frame2;
	public final ModelRenderer frame3;
	public final ModelRenderer frame4;
	public final ModelRenderer frame5;
	public final ModelRenderer frame6;
	public final ModelRenderer frame7;
	public final ModelRenderer frame8;
	public final ModelRenderer glass1;
	public final ModelRenderer glass2;
	public final ModelRenderer glass3;
	public final ModelRenderer glass4;
	public final ModelRenderer hook1;
	public final ModelRenderer hook2;
	public final ModelRenderer hook3;
	public final ModelRenderer hook4_nomove;
	public final ModelRenderer side1;
	public final ModelRenderer side2;
	public final ModelRenderer side3;
	public final ModelRenderer side4;

	public ModelLampB(){
		textureWidth = 64;
		textureHeight = 64;

		box = new ModelRenderer(this, 32, 3);
		box.addBox(3F, 0F, 3F, 1, 3, 1);
		box.setRotationPoint(0F, -1F, -5F);
		box.rotateAngleY = -0.7853981633974483F;

		box1 = new ModelRenderer(this, 31, 1);
		box1.addBox(0F, 0F, 0F, 8, 1, 8);
		box1.setRotationPoint(-4F, 7F, -4F);

		box2 = new ModelRenderer(this, 28, 11);
		box2.addBox(0F, 0F, 0F, 4, 1, 4);
		box2.setRotationPoint(-2F, 9F, -2F);

		box3 = new ModelRenderer(this, 39, 11);
		box3.addBox(0F, 0F, 0F, 6, 1, 6);
		box3.setRotationPoint(-3F, 8F, -3F);

		box4 = new ModelRenderer(this, 10, 31);
		box4.addBox(0F, 0F, 0F, 6, 1, 6);
		box4.setRotationPoint(-3F, 0F, -3F);

		box5 = new ModelRenderer(this, 21, 10);
		box5.addBox(-1F, 0F, -1F, 2, 2, 2);
		box5.setRotationPoint(0F, 9F, 0F);
		box5.rotateAngleY = -0.7853981633974483F;

		box6 = new ModelRenderer(this, 17, 43);
		box6.addBox(0F, 0F, 0F, 2, 2, 2);
		box6.setRotationPoint(-1F, 1F, -1F);

		box7 = new ModelRenderer(this, 21, 10);
		box7.addBox(-1F, 0F, -1F, 2, 2, 2);
		box7.setRotationPoint(0F, 9F, 0F);

		chain = new ModelRenderer(this, 32, 3);
		chain.addBox(3F, 0F, 3F, 1, 3, 1);
		chain.setRotationPoint(0F, 10.5F, -5F);
		chain.rotateAngleY = -0.7853981633974483F;

		frame1 = new ModelRenderer(this, 17, 49);
		frame1.addBox(-2F, -3F, 1F, 4, 1, 1);
		frame1.setRotationPoint(0F, 4F, 1F);
		frame1.rotateAngleX = -6.14355896702004F;

		frame2 = new ModelRenderer(this, 28, 43);
		frame2.addBox(-2F, -3F, -2F, 1, 1, 4);
		frame2.setRotationPoint(-1F, 4F, 0F);
		frame2.rotateAngleZ = -6.14355896702004F;

		frame3 = new ModelRenderer(this, 17, 52);
		frame3.addBox(1F, -3F, -2F, 4, 1, 1);
		frame3.setRotationPoint(-3F, 4F, -1F);
		frame3.rotateAngleX = -0.13962634015954636F;

		frame4 = new ModelRenderer(this, 28, 49);
		frame4.addBox(1F, -3F, 1F, 1, 1, 4);
		frame4.setRotationPoint(1F, 4F, -3F);
		frame4.rotateAngleZ = -0.13962634015954636F;

		frame5 = new ModelRenderer(this, 0, 0);
		frame5.addBox(1F, 3F, 1F, 1, 1, 6);
		frame5.setRotationPoint(1F, 4F, -4F);
		frame5.rotateAngleZ = -0.13962634015954636F;

		frame6 = new ModelRenderer(this, 15, 3);
		frame6.addBox(-2F, 3F, 1F, 6, 1, 1);
		frame6.setRotationPoint(-1F, 4F, 1F);
		frame6.rotateAngleX = -6.14355896702004F;

		frame7 = new ModelRenderer(this, 0, 7);
		frame7.addBox(-2F, 3F, -2F, 1, 1, 6);
		frame7.setRotationPoint(-1F, 4F, -1F);
		frame7.rotateAngleZ = -6.14355896702004F;

		frame8 = new ModelRenderer(this, 15, 6);
		frame8.addBox(0F, 3F, -2F, 6, 1, 1);
		frame8.setRotationPoint(-3F, 4F, -1F);
		frame8.rotateAngleX = -0.13962634015954636F;

		glass1 = new ModelRenderer(this, 1, 47);
		glass1.addBox(0F, -5F, -2F, 6, 5, 1);
		glass1.setRotationPoint(-3F, 7F, -1F);
		glass1.rotateAngleX = -0.13962634015954636F;

		glass2 = new ModelRenderer(this, 1, 36);
		glass2.addBox(1F, -5F, 1F, 1, 5, 6);
		glass2.setRotationPoint(1F, 7F, -4F);
		glass2.rotateAngleZ = -0.13962634015954636F;

		glass3 = new ModelRenderer(this, 1, 30);
		glass3.addBox(-2F, -5F, 1F, 6, 5, 1);
		glass3.setRotationPoint(-1F, 7F, 1F);
		glass3.rotateAngleX = -6.14355896702004F;

		glass4 = new ModelRenderer(this, 1, 53);
		glass4.addBox(-2F, -5F, -2F, 1, 5, 6);
		glass4.setRotationPoint(-1F, 7F, -1F);
		glass4.rotateAngleZ = -6.14355896702004F;

		hook1 = new ModelRenderer(this, 9, 11);
		hook1.addBox(0.5F, 0F, 0F, 1, 1, 6);
		hook1.setRotationPoint(-1F, 12F, 2F);
		hook1.rotateAngleX = -5.707226654021458F;

		hook2 = new ModelRenderer(this, 8, 19);
		hook2.addBox(0.5F, 0F, 0F, 1, 1, 9);
		hook2.setRotationPoint(-1F, 12F, -2F);

		hook3 = new ModelRenderer(this, 8, 20);
		hook3.addBox(0.5F, 0F, 0F, 1, 2, 1);
		hook3.setRotationPoint(-1F, 12F, -2F);
		hook3.rotateAngleX = -0.5235987755982988F;

		hook4_nomove = new ModelRenderer(this, 1, 18);
		hook4_nomove.addBox(0F, 0F, 0F, 2, 8, 1);
		hook4_nomove.setRotationPoint(-1F, 7F, 7F);

		side1 = new ModelRenderer(this, 19, 55);
		side1.addBox(-2F, -3F, 1F, 1, 7, 1);
		side1.setRotationPoint(-1F, 4F, 1F);
		side1.rotateAngleX = -6.14355896702004F;
		side1.rotateAngleZ = -6.14355896702004F;

		side2 = new ModelRenderer(this, 24, 55);
		side2.addBox(-2F, -3F, -2F, 1, 7, 1);
		side2.setRotationPoint(-1F, 4F, -1F);
		side2.rotateAngleX = -0.13962634015954636F;
		side2.rotateAngleZ = -6.14355896702004F;

		side3 = new ModelRenderer(this, 34, 55);
		side3.addBox(1F, -3F, -2F, 1, 7, 1);
		side3.setRotationPoint(1F, 4F, -1F);
		side3.rotateAngleX = -0.13962634015954636F;
		side3.rotateAngleZ = -0.13962634015954636F;

		side4 = new ModelRenderer(this, 29, 55);
		side4.addBox(1F, -3F, 1F, 1, 7, 1);
		side4.setRotationPoint(1F, 4F, 1F);
		side4.rotateAngleX = -6.14355896702004F;
		side4.rotateAngleZ = -0.13962634015954636F;
	}

	public void renderAll(float scale){
		box.render(scale);
		box1.render(scale);
		box2.render(scale);
		box3.render(scale);
		box4.render(scale);
		box5.render(scale);
		box6.render(scale);
		box7.render(scale);
		chain.render(scale);
		frame1.render(scale);
		frame2.render(scale);
		frame3.render(scale);
		frame4.render(scale);
		frame5.render(scale);
		frame6.render(scale);
		frame7.render(scale);
		frame8.render(scale);
		glass1.render(scale);
		glass2.render(scale);
		glass3.render(scale);
		glass4.render(scale);
		hook1.render(scale);
		hook2.render(scale);
		hook3.render(scale);
		hook4_nomove.render(scale);
		side1.render(scale);
		side2.render(scale);
		side3.render(scale);
		side4.render(scale);
	}
}
