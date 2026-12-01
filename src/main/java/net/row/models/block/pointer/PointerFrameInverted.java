package net.row.models.block.pointer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class PointerFrameInverted extends ModelBase{
	public final ModelRenderer axle;
	public final ModelRenderer bolt1;
	public final ModelRenderer bolt2;
	public final ModelRenderer bolt3;
	public final ModelRenderer bolt4;
	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box10;
	public final ModelRenderer box14;
	public final ModelRenderer box15;
	public final ModelRenderer box2;
	public final ModelRenderer box20;
	public final ModelRenderer box28;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer box7;
	public final ModelRenderer side1;
	public final ModelRenderer side2;
	public final ModelRenderer side3;
	public final ModelRenderer side4;
	public final ModelRenderer side5;
	public final ModelRenderer side6;
	public final ModelRenderer side7;
	public final ModelRenderer side8;

	public PointerFrameInverted(){
		textureWidth = 64;
		textureHeight = 64;
		axle = new ModelRenderer(this, 24, 47);
		axle.addBox(0F, 0F, 0F, 6, 1, 1);
		axle.setRotationPoint(-4F, 3F, 0F);
		axle.rotateAngleX = -0.7853981633974483F;

		bolt1 = new ModelRenderer(this, 1, 29);
		bolt1.addBox(0F, 0F, 0F, 1, 1, 1);
		bolt1.setRotationPoint(-3F, 3F, -3F);
		bolt1.rotateAngleY = -2.356194490192345F;

		bolt2 = new ModelRenderer(this, 1, 29);
		bolt2.addBox(0F, 0F, 0F, 1, 1, 1);
		bolt2.setRotationPoint(3F, 3F, -3F);
		bolt2.rotateAngleY = -5.497787143782138F;

		bolt3 = new ModelRenderer(this, 1, 29);
		bolt3.addBox(0F, 0F, 0F, 1, 1, 1);
		bolt3.setRotationPoint(3F, 3F, 3F);
		bolt3.rotateAngleY = -5.497787143782138F;

		bolt4 = new ModelRenderer(this, 1, 29);
		bolt4.addBox(0F, 0F, 0F, 1, 1, 1);
		bolt4.setRotationPoint(-3F, 3F, 3F);
		bolt4.rotateAngleY = -2.356194490192345F;

		box = new ModelRenderer(this, 12, 10);
		box.addBox(-2F, 0F, -10F, 4, 2, 20);
		box.setRotationPoint(4F, 0F, 6F);
		box.rotateAngleY = 3.141592653589793238F;

		box0 = new ModelRenderer(this, 12, 10);
		box0.addBox(-2F, 0F, -10F, 4, 2, 20);
		box0.setRotationPoint(-4F, 0F, 6F);
		box0.rotateAngleY = 3.141592653589793238F;

		box10 = new ModelRenderer(this, 38, 49);
		box10.addBox(0F, 0F, 0F, 2, 1, 2);
		box10.setRotationPoint(2F, 5F, -1F);
		box10.rotateAngleY = -1.5707963267948966F;

		box14 = new ModelRenderer(this, 49, 49);
		box14.addBox(0F, 0F, 0F, 2, 1, 2);
		box14.setRotationPoint(3F, 11F, -1F);

		box15 = new ModelRenderer(this, 57, 51);
		box15.addBox(0F, 0F, 0F, 1, 10, 2);
		box15.setRotationPoint(2F, 2F, -1F);

		box2 = new ModelRenderer(this, 39, 33);
		box2.addBox(0F, 0F, 0F, 10, 1, 2);
		box2.setRotationPoint(-5F, 2F, 2F);

		box20 = new ModelRenderer(this, 38, 53);
		box20.addBox(0F, 0F, 0F, 1, 5, 1);
		box20.setRotationPoint(3F, 6F, 0F);
		box20.rotateAngleY = -2.356194490192345F;

		box28 = new ModelRenderer(this, 26, 33);
		box28.addBox(0F, 0F, 0F, 2, 1, 4);
		box28.setRotationPoint(3F, 2F, -2F);

		box3 = new ModelRenderer(this, 39, 33);
		box3.addBox(0F, 0F, 0F, 10, 1, 2);
		box3.setRotationPoint(-5F, 2F, -4F);

		box4 = new ModelRenderer(this, 38, 49);
		box4.addBox(0F, 0F, 0F, 2, 1, 2);
		box4.setRotationPoint(-3F, 5F, -1F);

		box7 = new ModelRenderer(this, 27, 39);
		box7.addBox(0F, 0F, 0F, 1, 3, 4);
		box7.setRotationPoint(-3F, 2F, -2F);

		side1 = new ModelRenderer(this, 39, 37);
		side1.addBox(0F, -4F, -1F, 3, 4, 1);
		side1.setRotationPoint(0F, 6F, 1F);
		side1.rotateAngleX = -0.5061454830783556F;

		side2 = new ModelRenderer(this, 48, 39);
		side2.addBox(0F, -4F, -1F, 1, 2, 1);
		side2.setRotationPoint(-1F, 6F, 1F);
		side2.rotateAngleX = -0.5061454830783556F;

		side3 = new ModelRenderer(this, 53, 37);
		side3.addBox(0F, -4F, -1F, 2, 4, 1);
		side3.setRotationPoint(-3F, 6F, 1F);
		side3.rotateAngleX = -0.5061454830783556F;

		side4 = new ModelRenderer(this, 48, 53);
		side4.addBox(0F, 0F, -1F, 1, 8, 1);
		side4.setRotationPoint(2F, 2F, 2F);
		side4.rotateAngleX = -0.12217304763960307F;

		side5 = new ModelRenderer(this, 39, 43);
		side5.addBox(0F, -4F, 0F, 2, 4, 1);
		side5.setRotationPoint(-3F, 6F, -1F);
		side5.rotateAngleX = -5.759586531581287F;

		side6 = new ModelRenderer(this, 46, 45);
		side6.addBox(0F, -4F, 0F, 1, 2, 1);
		side6.setRotationPoint(-1F, 6F, -1F);
		side6.rotateAngleX = -5.759586531581287F;

		side7 = new ModelRenderer(this, 51, 43);
		side7.addBox(0F, -4F, 0F, 3, 4, 1);
		side7.setRotationPoint(0F, 6F, -1F);
		side7.rotateAngleX = -5.759586531581287F;

		side8 = new ModelRenderer(this, 43, 53);
		side8.addBox(0F, 0F, 0F, 1, 8, 1);
		side8.setRotationPoint(2F, 2F, -2F);
		side8.rotateAngleX = -6.161012259539984F;
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		axle.render(f5);
		bolt1.render(f5);
		bolt2.render(f5);
		bolt3.render(f5);
		bolt4.render(f5);
		box.render(f5);
		box0.render(f5);
		box10.render(f5);
		box14.render(f5);
		box15.render(f5);
		box2.render(f5);
		box20.render(f5);
		box28.render(f5);
		box3.render(f5);
		box4.render(f5);
		box7.render(f5);
		side1.render(f5);
		side2.render(f5);
		side3.render(f5);
		side4.render(f5);
		side5.render(f5);
		side6.render(f5);
		side7.render(f5);
		side8.render(f5);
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
