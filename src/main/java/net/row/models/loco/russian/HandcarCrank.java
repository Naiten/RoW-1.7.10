package net.row.models.loco.russian;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class HandcarCrank extends ModelBase{
	public final ModelRenderer box;
	public final ModelRenderer box16;
	public final ModelRenderer box2;
	public final ModelRenderer box25;
	public final ModelRenderer box4;
	public final ModelRenderer box50;
	public final ModelRenderer box51;
	public final ModelRenderer box52;
	public final ModelRenderer box53;
	public final ModelRenderer box54;
	public final ModelRenderer box55;
	public final ModelRenderer box56;
	public final ModelRenderer box57;
	public final ModelRenderer box58;
	public final ModelRenderer box59;
	public final ModelRenderer box6;
	public final ModelRenderer box60;

	public HandcarCrank(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 1, 2);
		box.addBox(0F, 0F, 0F, 1, 1, 15);
		box.setRotationPoint(12F, -1F, -8F);
		box.rotateAngleZ = -5.497787143782138F;

		box16 = new ModelRenderer(this, 0, 12);
		box16.addBox(0F, 0F, 0F, 4, 1, 1);
		box16.setRotationPoint(-10F, -1F, -3F);
		box16.rotateAngleY = -0.5235987755982988F;

		box2 = new ModelRenderer(this, 1, 8);
		box2.addBox(0F, 0F, 0F, 2, 1, 1);
		box2.setRotationPoint(-12F, -1F, -3F);

		box25 = new ModelRenderer(this, 1, 4);
		box25.addBox(0F, -2F, 0F, 2, 2, 1);
		box25.setRotationPoint(-12F, 1F, -3F);
		box25.rotateAngleZ = -0.7853981633974483F;

		box4 = new ModelRenderer(this, 1, 19);
		box4.addBox(0F, 0F, 0F, 14, 1, 1);
		box4.setRotationPoint(-7F, -1F, -1F);

		box50 = new ModelRenderer(this, 1, 4);
		box50.addBox(0F, -2F, 0F, 2, 2, 1);
		box50.setRotationPoint(-12F, 1F, 1F);
		box50.rotateAngleZ = -0.7853981633974483F;

		box51 = new ModelRenderer(this, 1, 8);
		box51.addBox(0F, 0F, 0F, 2, 1, 1);
		box51.setRotationPoint(-12F, -1F, 1F);

		box52 = new ModelRenderer(this, 0, 12);
		box52.addBox(0F, 0F, -1F, 4, 1, 1);
		box52.setRotationPoint(-10F, -1F, 2F);
		box52.rotateAngleY = -5.759586531581287F;

		box53 = new ModelRenderer(this, 1, 4);
		box53.addBox(0F, -2F, 0F, 2, 2, 1);
		box53.setRotationPoint(12F, 1F, 1F);
		box53.rotateAngleZ = -0.7853981633974483F;

		box54 = new ModelRenderer(this, 1, 4);
		box54.addBox(0F, -2F, 0F, 2, 2, 1);
		box54.setRotationPoint(12F, 1F, -3F);
		box54.rotateAngleZ = -0.7853981633974483F;

		box55 = new ModelRenderer(this, 1, 8);
		box55.addBox(0F, 0F, 0F, 2, 1, 1);
		box55.setRotationPoint(10F, -1F, 1F);

		box56 = new ModelRenderer(this, 0, 12);
		box56.addBox(-4F, 0F, 0F, 4, 1, 1);
		box56.setRotationPoint(10F, -1F, -3F);
		box56.rotateAngleY = -5.759586531581287F;

		box57 = new ModelRenderer(this, 1, 8);
		box57.addBox(0F, 0F, 0F, 2, 1, 1);
		box57.setRotationPoint(10F, -1F, -3F);

		box58 = new ModelRenderer(this, 0, 12);
		box58.addBox(-4F, 0F, -1F, 4, 1, 1);
		box58.setRotationPoint(10F, -1F, 2F);
		box58.rotateAngleY = -0.5235987755982988F;

		box59 = new ModelRenderer(this, 1, 8);
		box59.addBox(-1F, 1F, 0F, 2, 1, 1);
		box59.setRotationPoint(0F, -1F, -1F);

		box6 = new ModelRenderer(this, 1, 2);
		box6.addBox(0F, 0F, 0F, 1, 1, 15);
		box6.setRotationPoint(-12F, -1F, -8F);
		box6.rotateAngleZ = -5.497787143782138F;

		box60 = new ModelRenderer(this, 1, 8);
		box60.addBox(-1F, 1F, 0F, 2, 1, 1);
		box60.setRotationPoint(4F, -3F, -1F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box16.render(f5);
		box2.render(f5);
		box25.render(f5);
		box4.render(f5);
		box50.render(f5);
		box51.render(f5);
		box52.render(f5);
		box53.render(f5);
		box54.render(f5);
		box55.render(f5);
		box56.render(f5);
		box57.render(f5);
		box58.render(f5);
		box59.render(f5);
		box6.render(f5);
		box60.render(f5);
	}

	private void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
