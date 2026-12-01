package net.row.models.loco.russian;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class CherepanovRod extends ModelBase{
	final ModelRenderer Rod1;
	final ModelRenderer Rod2;

	public CherepanovRod(){
		textureWidth = 64;
		textureHeight = 32;
		Rod1 = new ModelRenderer(this, 0, 0);
		Rod1.addBox(-1F, -1F, -30F, 2, 2, 10);
		Rod1.setRotationPoint(0F, 0F, 7F);
		Rod1.setTextureSize(256, 256);
		Rod1.mirror = true;
		setRotation(Rod1, 0F, 0F, 0F);
		Rod2 = new ModelRenderer(this, 0, 12);
		Rod2.addBox(-1.5F, -1.5F, -21.5F, 3, 3, 3);
		Rod2.setRotationPoint(0F, 0F, 7F);
		Rod2.setTextureSize(256, 256);
		Rod2.mirror = true;
		setRotation(Rod2, 0F, 0F, 0F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Rod1.render(f5);
		Rod2.render(f5);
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