package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerReverse extends ModelBase{

	public final ModelRenderer box60;
	public final ModelRenderer box61;

	public YerReverse(){
		textureWidth = 512;
		textureHeight = 256;

		box60 = new ModelRenderer(this, 198, 150);
		box60.addBox(0F, -2.5F, -2.5F, 1, 5, 5);

		box61 = new ModelRenderer(this, 207, 151);
		box61.addBox(1F, -2.5F, -2.5F, 2, 1, 1);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box60.render(f5);
		box61.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
