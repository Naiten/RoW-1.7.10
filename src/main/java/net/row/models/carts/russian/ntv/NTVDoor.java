package net.row.models.carts.russian.ntv;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class NTVDoor extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box1;
	public final ModelRenderer box21;
	public final ModelRenderer box23;
	public final ModelRenderer Part_A;
	public final ModelRenderer Part_B;

	public NTVDoor(){
		textureWidth = 512;
		textureHeight = 128;

		box = new ModelRenderer(this, 259, 76);
		box.addBox(0F, 0F, 0F, 32, 32, 1);
		box.setRotationPoint(16F, 18F, 26F);
		box.rotateAngleY = 3.141592653589793F;

		box1 = new ModelRenderer(this, 327, 100);
		box1.addBox(0F, 0F, 0F, 1, 7, 1);
		box1.setRotationPoint(-14F, 22F, 27F);
		box1.rotateAngleY = 3.141592653589793F;

		box21 = new ModelRenderer(this, 326, 110);
		box21.addBox(-1F, -1F, 0F, 2, 2, 1);
		box21.setRotationPoint(17F, 19F, 24.75F);
		box21.rotateAngleZ = 0.7853981633974483F;

		box23 = new ModelRenderer(this, 326, 110);
		box23.addBox(-1F, -1F, 0F, 2, 2, 1);
		box23.setRotationPoint(-17F, 19F, 24.75F);
		box23.rotateAngleZ = 0.7853981633974483F;

		Part_A = new ModelRenderer(this, 316, 111);
		Part_A.addBox(0F, 0F, 0F, 3, 1, 1);
		Part_A.setRotationPoint(-13.5F, 18.5F, 26.5F);
		Part_A.rotateAngleY = 3.141592653589793F;

		Part_B = new ModelRenderer(this, 316, 111);
		Part_B.addBox(0F, 0F, 0F, 3, 1, 1);
		Part_B.setRotationPoint(16.5F, 18.5F, 26.5F);
		Part_B.rotateAngleY = 3.141592653589793F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box1.render(f5);
		box21.render(f5);
		box23.render(f5);
		Part_A.render(f5);
		Part_B.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
