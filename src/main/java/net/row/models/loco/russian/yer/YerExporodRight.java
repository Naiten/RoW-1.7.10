package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerExporodRight extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box2;

	public YerExporodRight(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 1, 27);
		box.addBox(0F, -1F, 0F, 2, 2, 2);
		box.setRotationPoint(-1F, 0F, -1F);

		box0 = new ModelRenderer(this, 10, 26);
		box0.addBox(-2F, 0F, 0F, 2, 3, 2);
		box0.setRotationPoint(1F, 1F, -1F);
		box0.rotateAngleZ = -6.161012259539984F;

		box1 = new ModelRenderer(this, 10, 20);
		box1.addBox(-2F, -3F, 0F, 2, 3, 2);
		box1.setRotationPoint(1F, -1F, -1F);
		box1.rotateAngleZ = -0.12217304763960307F;

		box2 = new ModelRenderer(this, 1, 22);
		box2.addBox(-2F, -5F, 0F, 2, 2, 1);
		box2.setRotationPoint(1F, -1F, 0F);
		box2.rotateAngleZ = -0.12217304763960307F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box2.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
