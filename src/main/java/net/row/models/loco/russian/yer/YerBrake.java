package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerBrake extends ModelBase{

	public final ModelRenderer box81;
	public final ModelRenderer box82;

	public YerBrake(){
		textureWidth = 512;
		textureHeight = 256;

		box81 = new ModelRenderer(this, 217, 158);
		box81.addBox(-1F, 0F, -1F, 2, 2, 2);
		box81.setRotationPoint(0F, 0F, 0F);

		box82 = new ModelRenderer(this, 214, 151);
		box82.addBox(-0.5F, 0.5F, 0F, 1, 1, 4);
		box82.setRotationPoint(0F, 0F, 0F);
		box82.rotateAngleY = 0.7853981633974483F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box81.render(f5);
		box82.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
