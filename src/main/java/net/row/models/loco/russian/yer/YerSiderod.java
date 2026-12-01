package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerSiderod extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box2;
	public final ModelRenderer box26;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer box5;
	public final ModelRenderer box50;
	public final ModelRenderer box6;
	public final ModelRenderer box7;
	public final ModelRenderer box8;
	public final ModelRenderer box9;

	public YerSiderod(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 1, 14);
		box.addBox(0F, 0F, 0F, 2, 1, 1);
		box.setRotationPoint(-21F, -2F, -1F);
		box.rotateAngleZ = -5.497787143782138F;

		box0 = new ModelRenderer(this, 1, 14);
		box0.addBox(0F, 0F, 0F, 2, 1, 1);
		box0.setRotationPoint(2F, -2F, -1F);
		box0.rotateAngleZ = -5.497787143782138F;

		box1 = new ModelRenderer(this, 1, 7);
		box1.addBox(0F, 0F, 0F, 4, 4, 1);
		box1.setRotationPoint(-25F, -2F, -1F);

		box2 = new ModelRenderer(this, 1, 7);
		box2.addBox(0F, 0F, 0F, 4, 4, 1);
		box2.setRotationPoint(21F, -2F, -1F);

		box26 = new ModelRenderer(this, 21, 1);
		box26.addBox(0F, 0F, 0F, 19, 2, 1);
		box26.setRotationPoint(-21F, -1F, -1F);

		box3 = new ModelRenderer(this, 1, 1);
		box3.addBox(0F, 0F, 0F, 4, 4, 1);
		box3.setRotationPoint(-2F, -2F, -1F);

		box4 = new ModelRenderer(this, 1, 14);
		box4.addBox(0F, 0F, 0F, 2, 1, 1);
		box4.setRotationPoint(21F, -2F, 0F);
		box4.rotateAngleY = 3.141592653589793F;
		box4.rotateAngleZ = 5.497787143782138F;

		box5 = new ModelRenderer(this, 1, 14);
		box5.addBox(0F, 0F, 0F, 2, 1, 1);
		box5.setRotationPoint(-2F, -2F, 0F);
		box5.rotateAngleY = 3.141592653589793F;
		box5.rotateAngleZ = 5.497787143782138F;

		box50 = new ModelRenderer(this, 21, 5);
		box50.addBox(0F, 0F, 0F, 19, 2, 1);
		box50.setRotationPoint(2F, -1F, -1F);

		box6 = new ModelRenderer(this, 1, 14);
		box6.addBox(0F, -1F, 0F, 2, 1, 1);
		box6.setRotationPoint(-21F, 2F, -1F);
		box6.rotateAngleZ = -0.7853981633974483F;

		box7 = new ModelRenderer(this, 1, 14);
		box7.addBox(0F, -1F, 0F, 2, 1, 1);
		box7.setRotationPoint(2F, 2F, -1F);
		box7.rotateAngleZ = -0.7853981633974483F;

		box8 = new ModelRenderer(this, 1, 14);
		box8.addBox(0F, -1F, 0F, 2, 1, 1);
		box8.setRotationPoint(-2F, 2F, 0F);
		box8.rotateAngleY = 3.141592653589793F;
		box8.rotateAngleZ = 0.7853981633974483F;

		box9 = new ModelRenderer(this, 1, 14);
		box9.addBox(0F, -1F, 0F, 2, 1, 1);
		box9.setRotationPoint(21F, 2F, 0F);
		box9.rotateAngleY = 3.141592653589793F;
		box9.rotateAngleZ = 0.7853981633974483F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box2.render(f5);
		box26.render(f5);
		box3.render(f5);
		box4.render(f5);
		box5.render(f5);
		box50.render(f5);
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
