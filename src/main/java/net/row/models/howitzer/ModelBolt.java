package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelBolt extends ModelBase{

	public final ModelRenderer Barrel1;
	public final ModelRenderer Barrel2;
	public final ModelRenderer Barrel3;
	public final ModelRenderer Barrel4;
	public final ModelRenderer Barrel5;
	public final ModelRenderer Barrel6;
	public final ModelRenderer Bolt;
	public final ModelRenderer Boltlever;
	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box30;
	public final ModelRenderer box31;
	public final ModelRenderer box33;
	public final ModelRenderer box36;
	public final ModelRenderer box39;

	public ModelBolt(){
		textureWidth = 128;
		textureHeight = 64;

		Barrel1 = new ModelRenderer(this, 1, 10);
		Barrel1.addBox(0F, -1F, 0.73F, 20, 2, 1);
		Barrel1.setRotationPoint(0F, 0F, -4F);
		Barrel1.rotateAngleY = -1.5707963267948966F;

		Barrel2 = new ModelRenderer(this, 1, 13);
		Barrel2.addBox(0F, -1F, 0.73F, 20, 2, 1);
		Barrel2.setRotationPoint(0F, 0F, -4F);
		Barrel2.rotateAngleX = (float) Math.PI/3;
		Barrel2.rotateAngleY = -1.5707963267948966F;

		Barrel3 = new ModelRenderer(this, 1, 16);
		Barrel3.addBox(0F, -1F, 0.73F, 20, 2, 1);
		Barrel3.setRotationPoint(0F, 0F, -4F);
		Barrel3.rotateAngleX = (float) Math.PI/3*2;
		Barrel3.rotateAngleY = -1.5707963267948966F;

		Barrel4 = new ModelRenderer(this, 1, 1);
		Barrel4.addBox(0F, -1F, 0.73F, 20, 2, 1);
		Barrel4.setRotationPoint(0F, 0F, -4F);
		Barrel4.rotateAngleX = (float) Math.PI;
		Barrel4.rotateAngleY = -1.5707963267948966F;

		Barrel5 = new ModelRenderer(this, 1, 4);
		Barrel5.addBox(0F, -1F, 0.73F, 20, 2, 1);
		Barrel5.setRotationPoint(0F, 0F, -4F);
		Barrel5.rotateAngleX = -(float) Math.PI/3;
		Barrel5.rotateAngleY = -1.5707963267948966F;

		Barrel6 = new ModelRenderer(this, 1, 7);
		Barrel6.addBox(0F, -1F, 0.73F, 20, 2, 1);
		Barrel6.setRotationPoint(0F, 0F, -4F);
		Barrel6.rotateAngleX = -(float) Math.PI/3*2;
		Barrel6.rotateAngleY = -1.5707963267948966F;

		Bolt = new ModelRenderer(this, 56, 15);
		Bolt.addBox(-3F, -3F, 0F, 5, 2, 2);
		Bolt.setRotationPoint(0F, 2F, -8F);

		Boltlever = new ModelRenderer(this, 71, 15);
		Boltlever.addBox(0F, 0F, 0F, 1, 3, 1);
		Boltlever.setRotationPoint(-3F, 0F, -6F);
		Boltlever.rotateAngleY = -3.9269908169872414F;

		box = new ModelRenderer(this, 111, 28);
		box.addBox(0F, 0F, 0F, 2, 3, 4);
		box.setRotationPoint(-1F, -4F, 8F);

		box0 = new ModelRenderer(this, 107, 24);
		box0.addBox(0F, 0F, 0F, 2, 3, 8);
		box0.setRotationPoint(-1F, -4F, -3F);

		box1 = new ModelRenderer(this, 108, 28);
		box1.addBox(0F, 0F, -4F, 1, 1, 2);
		box1.setRotationPoint(0F, -4F, -1F);
		box1.rotateAngleZ = -5.497787143782138F;

		box30 = new ModelRenderer(this, 48, 1);
		box30.addBox(-3F, -2F, -8F, 4, 1, 5);
		box30.setRotationPoint(1F, 3F, -1F);

		box31 = new ModelRenderer(this, 54, 21);
		box31.addBox(-3F, -2F, -8F, 4, 2, 2);
		box31.setRotationPoint(1F, 1F, 2F);

		box33 = new ModelRenderer(this, 48, 9);
		box33.addBox(0F, 0F, 0F, 1, 2, 1);
		box33.setRotationPoint(1F, -1F, -9F);

		box36 = new ModelRenderer(this, 48, 2);
		box36.addBox(0F, 0F, 0F, 1, 2, 1);
		box36.setRotationPoint(-2F, -1F, -9F);

		box39 = new ModelRenderer(this, 48, 8);
		box39.addBox(-3F, -2F, -8F, 4, 1, 5);
		box39.setRotationPoint(1F, 0F, -1F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Barrel1.render(f5);
		Barrel2.render(f5);
		Barrel3.render(f5);
		Barrel4.render(f5);
		Barrel5.render(f5);
		Barrel6.render(f5);
		Bolt.render(f5);
		Boltlever.render(f5);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box30.render(f5);
		box31.render(f5);
		box33.render(f5);
		box36.render(f5);
		box39.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
