package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelShot_2 extends ModelBase{

	public final ModelRenderer box;

	public ModelShot_2(){
		textureWidth = 8;
		textureHeight = 8;

		box = new ModelRenderer(this, 0, 0);
		box.addBox(0F, 0F, 0F, 2, 2, 2);
		box.setRotationPoint(-1F, -1F, -1F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
