package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelPedestal extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box38;
	public final ModelRenderer box54;
	public final ModelRenderer box55;
	public final ModelRenderer box56;
	public final ModelRenderer box57;
	public final ModelRenderer box58;
	public final ModelRenderer box59;
	public final ModelRenderer box60;
	public final ModelRenderer tumba1;
	public final ModelRenderer tumba2;
	public final ModelRenderer tumba3;
	public final ModelRenderer tumba4;
	public final ModelRenderer tumba5;
	public final ModelRenderer tumba6;
	public final ModelRenderer tumba7;
	public final ModelRenderer tumba8;
	public final ModelRenderer noga1;
	public final ModelRenderer noga2;
	public final ModelRenderer noga3;
	public final ModelRenderer noga4;

	public ModelPedestal(){
		textureWidth = 128;
		textureHeight = 64;

		box = new ModelRenderer(this, 64, 47);
		box.addBox(0F, 0F, 0F, 16, 1, 16);
		box.setRotationPoint(-8F, 0F, -8F);

		box38 = new ModelRenderer(this, 113, 52);
		box38.addBox(0F, 0F, -1F, 3, 8, 2);
		box38.setRotationPoint(4F, 0F, 0F);
		box38.rotateAngleZ = -5.98647933434055F;

		box54 = new ModelRenderer(this, 113, 52);
		// box54.addBox(0F, 0F, -1F, 3, 8, 2);
		box54.setRotationPoint(0F, 0F, 4F);
		box54.rotateAngleZ = -5.98647933434055F;
		box54.rotateAngleY = -1.57079632679489F;

		box55 = new ModelRenderer(this, 113, 52);
		// box55.addBox(0F, 0F, -1F, 3, 8, 2);
		box55.setRotationPoint(0F, 0F, -4F);
		box55.rotateAngleY = -4.71238898038469F;
		box55.rotateAngleZ = -5.98647933434055F;

		box56 = new ModelRenderer(this, 113, 52);
		box56.addBox(0F, 0F, -1F, 3, 8, 2);
		box56.setRotationPoint(-4F, 0F, 0F);
		box56.rotateAngleY = -3.141592653589793F;
		box56.rotateAngleZ = 5.98647933434055F;

		box57 = new ModelRenderer(this, 124, 60);
		box57.addBox(0F, 0F, 0F, 1, 1, 1);
		box57.setRotationPoint(-7F, 1F, -7F);

		box58 = new ModelRenderer(this, 124, 60);
		box58.addBox(0F, 0F, 0F, 1, 1, 1);
		box58.setRotationPoint(6F, 1F, -7F);

		box59 = new ModelRenderer(this, 124, 60);
		box59.addBox(0F, 0F, 0F, 1, 1, 1);
		box59.setRotationPoint(-7F, 1F, 6F);

		box60 = new ModelRenderer(this, 124, 60);
		box60.addBox(0F, 0F, 0F, 1, 1, 1);
		box60.setRotationPoint(6F, 1F, 6F);

		tumba1 = new ModelRenderer(this, 61, 48);
		tumba1.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba1.setRotationPoint(0F, 1F, 0F);

		tumba2 = new ModelRenderer(this, 62, 48);
		tumba2.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba2.setRotationPoint(0F, 1F, 0F);
		tumba2.rotateAngleY = -0.7853981633974483F;

		tumba3 = new ModelRenderer(this, 63, 48);
		tumba3.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba3.setRotationPoint(0F, 1F, 0F);
		tumba3.rotateAngleY = -1.5707963267948966F;

		tumba4 = new ModelRenderer(this, 65, 48);
		tumba4.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba4.setRotationPoint(0F, 1F, 0F);
		tumba4.rotateAngleY = -2.356194490192345F;

		tumba5 = new ModelRenderer(this, 61, 48);
		tumba5.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba5.setRotationPoint(0F, 1F, 0F);
		tumba5.rotateAngleY = -3.141592653589793F;

		tumba6 = new ModelRenderer(this, 63, 48);
		tumba6.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba6.setRotationPoint(0F, 1F, 0F);
		tumba6.rotateAngleY = -3.9269908169872414F;

		tumba7 = new ModelRenderer(this, 65, 48);
		tumba7.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba7.setRotationPoint(0F, 1F, 0F);
		tumba7.rotateAngleY = -4.71238898038469F;

		tumba8 = new ModelRenderer(this, 64, 48);
		tumba8.addBox(2F, 0F, -2F, 3, 10, 4);
		tumba8.setRotationPoint(0F, 1F, 0F);
		tumba8.rotateAngleY = -5.497787143782138F;

		noga1 = new ModelRenderer(this, 113, 40);
		noga1.addBox(0F, 0F, 0F, 2, 8, 3);
		noga1.setRotationPoint(-1F, 1F, -7F);
		noga1.rotateAngleX = -6.021385919380437F;

		noga2 = new ModelRenderer(this, 113, 52);
		noga2.addBox(0F, 0F, -1F, 3, 8, 2);
		noga2.setRotationPoint(-7F, 1F, 0F);
		noga2.rotateAngleZ = -0.2617993877991494F;

		noga3 = new ModelRenderer(this, 113, 40);
		noga3.addBox(0F, 0F, -3F, 2, 8, 3);
		noga3.setRotationPoint(-1F, 1F, 7F);
		noga3.rotateAngleX = -0.2617993877991494F;

		noga4 = new ModelRenderer(this, 113, 52);
		noga4.addBox(-3F, 0F, -1F, 3, 8, 2);
		noga4.setRotationPoint(7F, 1F, 0F);
		noga4.rotateAngleZ = -6.021385919380437F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		// box38.renderCouplings(f5);
		// box54.renderCouplings(f5);
		// box55.renderCouplings(f5);
		// box56.renderCouplings(f5);
		box57.render(f5);
		box58.render(f5);
		box59.render(f5);
		box60.render(f5);
		tumba1.render(f5);
		tumba2.render(f5);
		tumba3.render(f5);
		tumba4.render(f5);
		tumba5.render(f5);
		tumba6.render(f5);
		tumba7.render(f5);
		tumba8.render(f5);
		noga1.render(f5);
		noga2.render(f5);
		noga3.render(f5);
		noga4.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
