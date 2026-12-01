package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerFlyrod extends ModelBase{

	public final ModelRenderer box0;
	public final ModelRenderer box1;

	public YerFlyrod(){
		textureWidth = 64;
		textureHeight = 32;

		box0 = new ModelRenderer(this, 1, 17);
		box0.addBox(-1.5F, -1.5F, 0F, 3, 3, 1);
		box0.setRotationPoint(0F, 0F, 0F);

		box1 = new ModelRenderer(this, 21, 13);
		box1.addBox(-10F, 0F, 0F, 10, 1, 1);
		box1.setRotationPoint(0F, -0.5F, 0F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box0.render(f5);
		box1.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
