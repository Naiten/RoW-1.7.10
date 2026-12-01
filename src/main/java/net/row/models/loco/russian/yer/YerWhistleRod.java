package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerWhistleRod extends ModelBase{

	public final ModelRenderer box74;
	public final ModelRenderer box75;
	public final ModelRenderer box76;
	public final ModelRenderer box77;

	public YerWhistleRod(){
		textureWidth = 512;
		textureHeight = 256;

		box74 = new ModelRenderer(this, 118, 0);
		box74.addBox(-0.5F, -0.5F, -23F, 1, 1, 46);
		box74.setRotationPoint(0F, 0F, 0F);

		box75 = new ModelRenderer(this, 173, 39);
		box75.addBox(-1F, -1F, 10F, 2, 2, 1);
		box75.setRotationPoint(0F, 0F, 0F);
		box75.rotateAngleZ = -0.7853981633974483F;

		box76 = new ModelRenderer(this, 173, 25);
		box76.addBox(-0.5F, -10F, -11F, 1, 10, 1);
		box76.setRotationPoint(0F, 0F, 0F);
		box76.rotateAngleZ = -3.1415926535897932F;

		box77 = new ModelRenderer(this, 173, 39);
		box77.addBox(-1F, -1F, -11F, 2, 2, 1);
		box77.setRotationPoint(0F, 0F, 0F);
		box77.rotateAngleZ = -0.7853981633974483F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box74.render(f5);
		box75.render(f5);
		box76.render(f5);
		box77.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
