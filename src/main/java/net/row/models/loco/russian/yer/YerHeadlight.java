package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerHeadlight extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box2;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer box5;
	public final ModelRenderer box6;
	public final ModelRenderer box7;
	public final ModelRenderer box8;
	public final ModelRenderer box9;

	public YerHeadlight(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 34, 0);
		box.addBox(0F, 0F, 0F, 6, 11, 9);
		box.setRotationPoint(-6F, 0F, -4.5F);

		box0 = new ModelRenderer(this, 0, 0);
		box0.addBox(0F, 0F, 0F, 4, 1, 7);
		box0.setRotationPoint(-5F, 11F, -3.5F);

		box1 = new ModelRenderer(this, 16, 0);
		box1.addBox(0F, 0F, 0F, 2, 3, 3);
		box1.setRotationPoint(-4F, 12F, -1.5F);

		box2 = new ModelRenderer(this, 3, 11);
		box2.addBox(0F, 0F, 0F, 6, 1, 1);
		box2.setRotationPoint(-5F, -1F, -3F);
		box2.rotateAngleZ = -0.29670597283903605F;

		box3 = new ModelRenderer(this, 3, 11);
		box3.addBox(0F, 0F, 0F, 6, 1, 1);
		box3.setRotationPoint(-5F, -1F, 2F);
		box3.rotateAngleZ = -0.29670597283903605F;

		box4 = new ModelRenderer(this, 50, 25);
		box4.addBox(0F, 0F, 0F, 1, 1, 6);
		box4.setRotationPoint(-7F, 2F, -2F);
		box4.rotateAngleX = -1.5707963267948966F;

		box5 = new ModelRenderer(this, 21, 1);
		box5.addBox(0F, 0F, 0F, 5, 1, 6);
		box5.setRotationPoint(-5F, -1F, -3F);

		box6 = new ModelRenderer(this, 50, 25);
		box6.addBox(0F, 0F, 0F, 1, 1, 6);
		box6.setRotationPoint(-7F, 2F, 3F);
		box6.rotateAngleX = -1.5707963267948966F;

		box7 = new ModelRenderer(this, 22, 8);
		box7.addBox(0F, 0F, 0F, 1, 8, 4);
		box7.setRotationPoint(-7F, 1F, -2F);

		box8 = new ModelRenderer(this, 46, 24);
		box8.addBox(0F, 0F, 0F, 1, 1, 4);
		box8.setRotationPoint(-7F, 3F, 4F);
		box8.rotateAngleX = -1.5707963267948966F;

		box9 = new ModelRenderer(this, 46, 24);
		box9.addBox(0F, 0F, 0F, 1, 1, 4);
		box9.setRotationPoint(-7F, 3F, -3F);
		box9.rotateAngleX = -1.5707963267948966F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box2.render(f5);
		box3.render(f5);
		box4.render(f5);
		box5.render(f5);
		box6.render(f5);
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
