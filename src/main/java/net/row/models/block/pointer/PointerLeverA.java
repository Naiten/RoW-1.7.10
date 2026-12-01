package net.row.models.block.pointer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class PointerLeverA extends ModelBase{
	public final ModelRenderer LeverA_1;
	public final ModelRenderer LeverA_2;
	public final ModelRenderer LeverA_3;

	public PointerLeverA(){
		textureWidth = 64;
		textureHeight = 64;
		LeverA_1 = new ModelRenderer(this, 1, 16);
		LeverA_1.addBox(0F, -4F, 0F, 1, 9, 1);
		LeverA_1.setRotationPoint(-1F, 0F, -1F);

		LeverA_2 = new ModelRenderer(this, 1, 11);
		LeverA_2.addBox(-1F, 0F, 0F, 1, 2, 1);
		LeverA_2.setRotationPoint(0F, 5F, -1F);
		LeverA_2.rotateAngleZ = -5.6374134839416845F;

		LeverA_3 = new ModelRenderer(this, 1, 1);
		LeverA_3.addBox(0F, 0F, 0F, 1, 7, 1);
		LeverA_3.setRotationPoint(-2F, 6F, -1F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		LeverA_1.render(f5);
		LeverA_2.render(f5);
		LeverA_3.render(f5);
	}

	private void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
