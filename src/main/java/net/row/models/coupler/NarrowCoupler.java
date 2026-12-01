package net.row.models.coupler;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class NarrowCoupler extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box2;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer rod1;
	public final ModelRenderer rod2;
	public final ModelRenderer rod3;
	public final ModelRenderer rod4;
	public final ModelRenderer rod5;
	public final ModelRenderer rod6;

	public NarrowCoupler(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 39, 25);
		box.addBox(0F, 0F, 0F, 6, 4, 1);
		box.setRotationPoint(-3F, -2F, 0F);

		box0 = new ModelRenderer(this, 24, 3);
		box0.addBox(0F, 0F, 0F, 6, 4, 1);
		box0.setRotationPoint(-3F, -2F, -8F);

		box2 = new ModelRenderer(this, 43, 3);
		box2.addBox(-2F, 0F, 0F, 2, 2, 3);
		box2.setRotationPoint(1F, -1F, -7F);

		box3 = new ModelRenderer(this, 26, 0);
		box3.addBox(0F, 0F, 0F, 4, 1, 1);
		box3.setRotationPoint(-2F, 2F, -8F);

		box4 = new ModelRenderer(this, 26, 9);
		box4.addBox(0F, 0F, 0F, 4, 1, 1);
		box4.setRotationPoint(-2F, -3F, -8F);

		rod1 = new ModelRenderer(this, 19, 20);
		rod1.addBox(-2F, 0F, 3F, 2, 3, 7);
		rod1.setRotationPoint(1F, -1.5F, -9F);
		rod1.rotateAngleY = 6.14355896702004F;

		rod2 = new ModelRenderer(this, 0, 8);
		rod2.addBox(0F, 0F, 3F, 2, 3, 7);
		rod2.setRotationPoint(-1F, -1.5F, -9F);
		rod2.rotateAngleY = 0.13962634015954636F;

		rod3 = new ModelRenderer(this, 0, 20);
		rod3.addBox(0F, 0F, 0F, 2, 3, 7);
		rod3.setRotationPoint(-1F, -1.5F, -6F);

		rod4 = new ModelRenderer(this, 21, 15);
		rod4.addBox(0F, 0F, 0F, 14, 1, 3);
		rod4.setRotationPoint(-7F, -0.5F, -4F);

		rod5 = new ModelRenderer(this, 3, 1);
		rod5.addBox(0F, 0F, 0F, 1, 3, 1);
		rod5.setRotationPoint(5F, -1.5F, -3F);

		rod6 = new ModelRenderer(this, 3, 1);
		rod6.addBox(0F, 0F, 0F, 1, 3, 1);
		rod6.setRotationPoint(-6F, -1.5F, -3F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box2.render(f5);
		box3.render(f5);
		box4.render(f5);
		rod1.render(f5);
		rod2.render(f5);
		rod3.render(f5);
		rod4.render(f5);
		rod5.render(f5);
		rod6.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
