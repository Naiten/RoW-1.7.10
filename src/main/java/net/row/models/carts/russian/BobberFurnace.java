package net.row.models.carts.russian;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class BobberFurnace extends ModelBase{
	final ModelRenderer Oven1;

	public BobberFurnace(){
		textureWidth = 512;
		textureHeight = 512;

		Oven1 = new ModelRenderer(this, 300, 394);
		Oven1.addBox(-8F, 0F, -8F, 16, 24, 16);
		Oven1.setRotationPoint(16F, -25F, -24F);
		Oven1.setTextureSize(512, 512);
		Oven1.mirror = true;
		setRotation(Oven1, 0F, 0F, 0F);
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
