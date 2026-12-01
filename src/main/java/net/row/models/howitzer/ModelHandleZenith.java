package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelHandleZenith extends ModelBase{

	public final ModelRenderer box42;
	public final ModelRenderer Krutilka1;
	public final ModelRenderer Ruchka1;

	public ModelHandleZenith(){
		textureWidth = 128;
		textureHeight = 64;

		box42 = new ModelRenderer(this, 1, 56);
		box42.addBox(0F, 0F, 0F, 7, 1, 1);
		box42.setRotationPoint(0F, -0.5F, -0.5F);

		Krutilka1 = new ModelRenderer(this, 21, 55);
		Krutilka1.addBox(-1F, 0F, 0F, 1, 3, 3);
		Krutilka1.setRotationPoint(0F, -1.5F, -1.5F);

		Ruchka1 = new ModelRenderer(this, 30, 59);
		Ruchka1.addBox(-3F, 0.5F, -1.5F, 2, 1, 1);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box42.render(f5);
		Krutilka1.render(f5);
		Ruchka1.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
