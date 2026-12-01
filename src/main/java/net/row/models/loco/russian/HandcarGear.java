package net.row.models.loco.russian;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class HandcarGear extends ModelBase{
	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box2;
	public final ModelRenderer box3;

	public HandcarGear(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 22, 7);
		box.addBox(0F, 0F, 0F, 4, 8, 1);
		box.setRotationPoint(-2F, -4F, 0F);

		box0 = new ModelRenderer(this, 17, 8);
		box0.addBox(0F, 0F, 0F, 1, 4, 1);
		box0.setRotationPoint(-4F, -2F, 0F);

		box1 = new ModelRenderer(this, 12, 8);
		box1.addBox(0F, 0F, 0F, 1, 6, 1);
		box1.setRotationPoint(-3F, -3F, 0F);

		box2 = new ModelRenderer(this, 12, 8);
		box2.addBox(0F, 0F, 0F, 1, 6, 1);
		box2.setRotationPoint(2F, -3F, 0F);

		box3 = new ModelRenderer(this, 17, 8);
		box3.addBox(0F, 0F, 0F, 1, 4, 1);
		box3.setRotationPoint(3F, -2F, 0F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box2.render(f5);
		box3.render(f5);
	}

	private void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
