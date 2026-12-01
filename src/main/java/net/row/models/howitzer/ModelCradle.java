package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelCradle extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box12;
	public final ModelRenderer box13;
	public final ModelRenderer box14;
	public final ModelRenderer box17;
	public final ModelRenderer box18;
	public final ModelRenderer box19;
	public final ModelRenderer box2;
	public final ModelRenderer box20;
	public final ModelRenderer box21;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer box5;
	public final ModelRenderer box6;
	public final ModelRenderer box61;
	public final ModelRenderer box7;
	public final ModelRenderer box8;
	public final ModelRenderer box9;

	public ModelCradle(){
		textureWidth = 128;
		textureHeight = 64;

		box = new ModelRenderer(this, 123, 14);
		box.addBox(0F, -6F, -1F, 1, 6, 1);
		box.setRotationPoint(2F, 1F, 0F);
		box.rotateAngleX = -0.5934119456780721F;

		box0 = new ModelRenderer(this, 123, 14);
		box0.addBox(0F, -7F, 0F, 1, 6, 1);
		box0.setRotationPoint(2F, 2F, 0F);
		box0.rotateAngleX = -5.934119456780721F;

		box1 = new ModelRenderer(this, 116, 14);
		box1.addBox(0F, -1F, -1F, 1, 2, 2);
		box1.setRotationPoint(-3F, 0F, 0F);
		box1.rotateAngleX = -3.9269908169872414F;

		box12 = new ModelRenderer(this, 69, 7);
		box12.addBox(0F, 0F, 0F, 2, 2, 2);
		box12.setRotationPoint(-1F, -4F, 12F);

		box13 = new ModelRenderer(this, 102, 14);
		box13.addBox(0F, -6F, -1F, 1, 1, 2);
		box13.setRotationPoint(-3F, 0F, 0F);

		box14 = new ModelRenderer(this, 102, 14);
		box14.addBox(0F, -6F, -1F, 1, 1, 2);
		box14.setRotationPoint(-3F, 0F, 0F);
		box14.rotateAngleX = -0.33161255787892263F;

		box17 = new ModelRenderer(this, 102, 14);
		box17.addBox(0F, -6F, -1F, 1, 1, 2);
		box17.setRotationPoint(-3F, 0F, 0F);
		box17.rotateAngleX = -0.6632251157578453F;

		box18 = new ModelRenderer(this, 102, 14);
		box18.addBox(0F, -6F, -1F, 1, 1, 2);
		box18.setRotationPoint(-3F, 0F, 0F);
		box18.rotateAngleX = -5.951572749300664F;

		box19 = new ModelRenderer(this, 123, 14);
		box19.addBox(0F, -7F, 0F, 1, 6, 1);
		box19.setRotationPoint(-3F, 2F, 0F);
		box19.rotateAngleX = -5.934119456780721F;

		box2 = new ModelRenderer(this, 72, 3);
		box2.addBox(0F, 0F, -4F, 1, 1, 2);
		box2.setRotationPoint(0F, -4F, 17F);
		box2.rotateAngleZ = -5.497787143782138F;

		box20 = new ModelRenderer(this, 123, 14);
		box20.addBox(0F, -6F, -1F, 1, 6, 1);
		box20.setRotationPoint(-3F, 1F, 0F);
		box20.rotateAngleX = -0.5934119456780721F;

		box21 = new ModelRenderer(this, 117, 19);
		box21.addBox(0F, 0F, -1F, 1, 1, 3);
		box21.setRotationPoint(-3F, -3F, 0F);

		box3 = new ModelRenderer(this, 102, 14);
		box3.addBox(0F, -6F, -1F, 1, 1, 2);
		box3.setRotationPoint(2F, 0F, 0F);

		box4 = new ModelRenderer(this, 78, 0);
		box4.addBox(0F, -5F, -10F, 24, 3, 1);
		box4.setRotationPoint(-11F, 0F, -10F);
		box4.rotateAngleY = -1.5707963267948966F;

		box5 = new ModelRenderer(this, 78, 5);
		box5.addBox(0F, -5F, -10F, 24, 3, 1);
		box5.setRotationPoint(-8F, 0F, -10F);
		box5.rotateAngleY = -1.5707963267948966F;

		box6 = new ModelRenderer(this, 76, 10);
		box6.addBox(0F, -5F, -10F, 24, 1, 2);
		box6.setRotationPoint(-9F, 0F, -10F);
		box6.rotateAngleY = -1.5707963267948966F;

		box61 = new ModelRenderer(this, 109, 14);
		box61.addBox(0F, -1F, -1F, 1, 2, 2);
		box61.setRotationPoint(2F, 0F, 0F);
		box61.rotateAngleX = -3.9269908169872414F;

		box7 = new ModelRenderer(this, 102, 14);
		box7.addBox(0F, -6F, -1F, 1, 1, 2);
		box7.setRotationPoint(2F, 0F, 0F);
		box7.rotateAngleX = -0.6632251157578453F;

		box8 = new ModelRenderer(this, 102, 14);
		box8.addBox(0F, -6F, -1F, 1, 1, 2);
		box8.setRotationPoint(2F, 0F, 0F);
		box8.rotateAngleX = -0.33161255787892263F;

		box9 = new ModelRenderer(this, 102, 14);
		box9.addBox(0F, -6F, -1F, 1, 1, 2);
		box9.setRotationPoint(2F, 0F, 0F);
		box9.rotateAngleX = -5.951572749300664F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box12.render(f5);
		box13.render(f5);
		box14.render(f5);
		box17.render(f5);
		box18.render(f5);
		box19.render(f5);
		box2.render(f5);
		box20.render(f5);
		box21.render(f5);
		box3.render(f5);
		box4.render(f5);
		box5.render(f5);
		box6.render(f5);
		box61.render(f5);
		box7.render(f5);
		box8.render(f5);
		box9.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
