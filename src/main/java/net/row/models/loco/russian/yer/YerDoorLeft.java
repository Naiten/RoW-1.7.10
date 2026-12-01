package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerDoorLeft extends ModelBase{

	public final ModelRenderer box89;

	public YerDoorLeft(){
		textureWidth = 512;
		textureHeight = 256;
		box89 = new ModelRenderer(this, 60, 142);
		box89.addBox(-10F, 0F, -1F, 10, 21, 1);
		//box89.setRotationPoint(48F, 21F, 21F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box89.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
