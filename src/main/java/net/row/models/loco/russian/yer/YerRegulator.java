package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerRegulator extends ModelBase{

	public final ModelRenderer box64;
	public final ModelRenderer box65;
	public final ModelRenderer box66;

	public YerRegulator(){
		textureWidth = 512;
		textureHeight = 256;

		box64 = new ModelRenderer(this, 174, 175);
		box64.addBox(0F, -1F, -1F, 2, 2, 2);
		box64.setRotationPoint(0F, 0F, 0F);
		box64.rotateAngleX = -0.7853981633974483F;

		box65 = new ModelRenderer(this, 184, 170);
		box65.addBox(0.5F, 0F, -0.5F, 1, 8, 1);
		box65.setRotationPoint(0F, 0F, 0F);

		box66 = new ModelRenderer(this, 189, 177);
		box66.addBox(1.5F, 7F, -0.5F, 2, 1, 1);
		box66.setRotationPoint(0F, 0F, 0F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box64.render(f5);
		box65.render(f5);
		box66.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
