package net.row.models.block.pointer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class PointerLeverB extends ModelBase{
	public final ModelRenderer ruchka2;
	public final ModelRenderer ruchka3;
	public final ModelRenderer ruchka4;
	public final ModelRenderer weight1;
	public final ModelRenderer weight2;
	public final ModelRenderer weight3;
	public final ModelRenderer weight4;

	public PointerLeverB(){
		textureWidth = 64;
		textureHeight = 64;
		ruchka2 = new ModelRenderer(this, 8, 3);
		ruchka2.addBox(0F, 0F, 0F, 1, 1, 10);
		ruchka2.setRotationPoint(-0.5F, 2F, 2F);
		ruchka2.rotateAngleX = -0.5235987755982988F;

		ruchka3 = new ModelRenderer(this, 11, 9);
		ruchka3.addBox(0F, 0F, 0F, 1, 1, 2);
		ruchka3.setRotationPoint(-0.5F, 2F, 0F);

		ruchka4 = new ModelRenderer(this, 7, 19);
		ruchka4.addBox(-1F, 0F, -1F, 2, 2, 2);
		ruchka4.setRotationPoint(0F, 2F, 0F);
		ruchka4.rotateAngleY = -0.7853981633974483F;

		weight1 = new ModelRenderer(this, 25, 26);
		weight1.addBox(0F, 4F, 11F, 2, 2, 1);
		weight1.setRotationPoint(-1F, -3F, -1F);
		weight1.rotateAngleX = -0.5235987755982988F;

		weight2 = new ModelRenderer(this, 25, 26);
		weight2.addBox(0F, 4F, 8F, 2, 2, 1);
		weight2.setRotationPoint(-1F, -3F, -1F);
		weight2.rotateAngleX = -0.5235987755982988F;

		weight3 = new ModelRenderer(this, 19, 16);
		weight3.addBox(0F, 1F, 8F, 2, 3, 4);
		weight3.setRotationPoint(-1F, -3F, -1F);
		weight3.rotateAngleX = -0.5235987755982988F;

		weight4 = new ModelRenderer(this, 18, 26);
		weight4.addBox(0F, 5F, 9F, 1, 1, 2);
		weight4.setRotationPoint(-0.5F, -3F, -1F);
		weight4.rotateAngleX = -0.5235987755982988F;
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		ruchka2.render(f5);
		ruchka3.render(f5);
		ruchka4.render(f5);
		weight1.render(f5);
		weight2.render(f5);
		weight3.render(f5);
		weight4.render(f5);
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
