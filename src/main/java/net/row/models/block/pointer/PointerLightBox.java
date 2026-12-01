package net.row.models.block.pointer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class PointerLightBox extends ModelBase{
	public final ModelRenderer light_1;
	public final ModelRenderer light_2;
	public final ModelRenderer light_3;
	public final ModelRenderer light_4;
	public final ModelRenderer lightpole;

	public PointerLightBox(){
		textureWidth = 64;
		textureHeight = 64;
		light_1 = new ModelRenderer(this, 10, 49);
		light_1.addBox(-1F, 0F, -1F, 2, 1, 2);
		light_1.setRotationPoint(0F, 21F, 0F);
		light_1.rotateAngleY = -0.7853981633974483F;

		light_2 = new ModelRenderer(this, 10, 49);
		light_2.addBox(-1F, 0F, -1F, 2, 1, 2);
		light_2.setRotationPoint(0F, 21F, 0F);

		light_3 = new ModelRenderer(this, 1, 53);
		light_3.addBox(0F, 0F, 0F, 6, 7, 4);
		light_3.setRotationPoint(-3F, 14F, -2F);

		light_4 = new ModelRenderer(this, 1, 49);
		light_4.addBox(0F, 0F, 0F, 2, 1, 2);
		light_4.setRotationPoint(-1F, 13F, -1F);

		lightpole = new ModelRenderer(this, 59, 6);
		lightpole.addBox(0F, 0F, 0F, 1, 18, 1);
		lightpole.setRotationPoint(-0.5F, 3F, -0.5F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		light_1.render(f5);
		light_2.render(f5);
		light_3.render(f5);
		light_4.render(f5);
		lightpole.render(f5);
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
