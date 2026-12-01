package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelAxle extends ModelBase{

	public final ModelRenderer box43;

	public ModelAxle(){
		textureWidth = 128;
		textureHeight = 64;

		box43 = new ModelRenderer(this, 12, 52);
		box43.addBox(0F, 0F, 0F, 10, 1, 1);
		box43.setRotationPoint(-5F, -0.5F, -0.5F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box43.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
