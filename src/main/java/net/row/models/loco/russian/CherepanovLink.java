package net.row.models.loco.russian;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class CherepanovLink extends ModelBase{
	final ModelRenderer Rod3;

	public CherepanovLink(){
		textureWidth = 64;
		textureHeight = 32;
		Rod3 = new ModelRenderer(this, 0, 13);
		Rod3.addBox(-1F, -1F, -17F, 2, 2, 17);
		Rod3.setRotationPoint(0F, 0F, 0F);
		Rod3.setTextureSize(256, 256);
		Rod3.mirror = true;
		setRotation(Rod3, 0F, 0F, 0F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Rod3.render(f5);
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
