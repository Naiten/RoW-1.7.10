package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelHandleAzimuth extends ModelBase{

	public final ModelRenderer box32;
	public final ModelRenderer Krutilka2;
	public final ModelRenderer Ruchka2;

	public ModelHandleAzimuth(){
		textureWidth = 128;
		textureHeight = 64;

		box32 = new ModelRenderer(this, 1, 59);
		box32.addBox(0F, 0F, 0F, 8, 1, 1);
		box32.setRotationPoint(0.0F, -0.5F, -0.5F);

		Krutilka2 = new ModelRenderer(this, 21, 55);
		Krutilka2.addBox(-1F, 0F, 0F, 1, 3, 3);
		Krutilka2.setRotationPoint(0.0F, -1.5F, -1.5F);

		Ruchka2 = new ModelRenderer(this, 30, 59);
		Ruchka2.addBox(-3F, 0.5F, 0.5F, 2, 1, 1);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box32.render(f5);
		Krutilka2.render(f5);
		Ruchka2.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
