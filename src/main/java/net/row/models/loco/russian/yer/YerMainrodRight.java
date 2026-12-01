package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerMainrodRight extends ModelBase{

	public final ModelRenderer box0;
	public final ModelRenderer box3;
	public final ModelRenderer box50;
	public final ModelRenderer box7;

	public YerMainrodRight(){
		textureWidth = 64;
		textureHeight = 32;

		box0 = new ModelRenderer(this, 1, 14);
		box0.addBox(0F, 0F, 0F, 2, 1, 1);
		box0.setRotationPoint(-20F, -2F, -1F);
		box0.rotateAngleZ = -5.497787143782138F;

		box3 = new ModelRenderer(this, 1, 1);
		box3.addBox(0F, 0F, 0F, 4, 4, 1);
		box3.setRotationPoint(-24F, -2F, -1F);

		box50 = new ModelRenderer(this, 19, 5);
		box50.addBox(0F, 0F, 0F, 21, 2, 1);
		box50.setRotationPoint(-20F, -1F, -1F);
		box50.rotateAngleY = -6.230825429619756F;

		box7 = new ModelRenderer(this, 1, 14);
		box7.addBox(0F, -1F, 0F, 2, 1, 1);
		box7.setRotationPoint(-20F, 2F, -1F);
		box7.rotateAngleZ = -0.7853981633974483F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box0.render(f5);
		box3.render(f5);
		box50.render(f5);
		box7.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
