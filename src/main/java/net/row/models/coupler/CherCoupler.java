package net.row.models.coupler;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class CherCoupler extends ModelBase{
	final ModelRenderer Coupler1;
	final ModelRenderer Coupler2;
	final ModelRenderer Coupler3;
	final ModelRenderer Coupler4;
	final ModelRenderer Coupler5;
	final ModelRenderer Coupler6;
	final ModelRenderer Coupler7;
	final ModelRenderer Coupler8;
	final ModelRenderer Coupler9;
	final ModelRenderer Coupler10;
	final ModelRenderer Coupler11;

	public CherCoupler(){
		textureWidth = 64;
		textureHeight = 32;

		Coupler1 = new ModelRenderer(this, 0, 0);
		Coupler1.addBox(-2.5F, -2.5F, 0F, 5, 5, 9);
		Coupler1.setRotationPoint(7F, 3F, 4F);
		Coupler1.setTextureSize(64, 32);
		Coupler1.mirror = true;
		setRotation(Coupler1, 0F, 0F, 0F);
		Coupler2 = new ModelRenderer(this, 28, 0);
		Coupler2.addBox(-2.5F, -2.5F, 0F, 5, 5, 9);
		Coupler2.setRotationPoint(-7F, 3F, 4F);
		Coupler2.setTextureSize(64, 32);
		Coupler2.mirror = true;
		setRotation(Coupler2, 0F, 0F, 0F);
		Coupler3 = new ModelRenderer(this, 0, 21);
		Coupler3.addBox(-1.5F, -1.5F, 0F, 3, 3, 3);
		Coupler3.setRotationPoint(7F, 3F, 1F);
		Coupler3.setTextureSize(64, 32);
		Coupler3.mirror = true;
		setRotation(Coupler3, 0F, 0F, 0F);
		Coupler4 = new ModelRenderer(this, 12, 21);
		Coupler4.addBox(-1.5F, -1.5F, 0F, 3, 3, 3);
		Coupler4.setRotationPoint(-7F, 3F, 1F);
		Coupler4.setTextureSize(64, 32);
		Coupler4.mirror = true;
		setRotation(Coupler4, 0F, 0F, 0F);
		Coupler5 = new ModelRenderer(this, 0, 14);
		Coupler5.addBox(-3F, -3F, 0F, 6, 6, 1);
		Coupler5.setRotationPoint(7F, 3F, 0F);
		Coupler5.setTextureSize(64, 32);
		Coupler5.mirror = true;
		setRotation(Coupler5, 0F, 0F, 0F);
		Coupler6 = new ModelRenderer(this, 14, 14);
		Coupler6.addBox(-3F, -3F, 0F, 6, 6, 1);
		Coupler6.setRotationPoint(-7F, 3F, 0F);
		Coupler6.setTextureSize(64, 32);
		Coupler6.mirror = true;
		setRotation(Coupler6, 0F, 0F, 0F);
		Coupler7 = new ModelRenderer(this, 24, 14);
		Coupler7.addBox(-2F, -2F, 0F, 4, 4, 7);
		Coupler7.setRotationPoint(0F, 3F, 7F);
		Coupler7.setTextureSize(64, 32);
		Coupler7.mirror = true;
		setRotation(Coupler7, 0F, 0F, 0F);
		Coupler8 = new ModelRenderer(this, 0, 27);
		Coupler8.addBox(-1F, -1F, 0F, 2, 2, 2);
		Coupler8.setRotationPoint(0F, 3F, 5F);
		Coupler8.setTextureSize(64, 32);
		Coupler8.mirror = true;
		setRotation(Coupler8, 0F, 0F, 0F);
		Coupler9 = new ModelRenderer(this, 8, 27);
		Coupler9.addBox(-0.5F, -1.5F, 0F, 1, 3, 1);
		Coupler9.setRotationPoint(0F, 3F, 4F);
		Coupler9.setTextureSize(64, 32);
		Coupler9.mirror = true;
		setRotation(Coupler9, 0F, 0F, 0F);
		Coupler10 = new ModelRenderer(this, 16, 27);
		Coupler10.addBox(-0.5F, -0.5F, 0F, 1, 1, 1);
		Coupler10.setRotationPoint(0F, 4F, 3F);
		Coupler10.setTextureSize(64, 32);
		Coupler10.mirror = true;
		setRotation(Coupler10, 0F, 0F, 0F);
		Coupler11 = new ModelRenderer(this, 12, 27);
		Coupler11.addBox(-0.5F, -1.5F, 0F, 1, 2, 1);
		Coupler11.setRotationPoint(0F, 4F, 2F);
		Coupler11.setTextureSize(64, 32);
		Coupler11.mirror = true;
		setRotation(Coupler11, 0F, 0F, 0F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Coupler1.render(f5);
		Coupler2.render(f5);
		Coupler3.render(f5);
		Coupler4.render(f5);
		Coupler5.render(f5);
		Coupler6.render(f5);
		Coupler7.render(f5);
		Coupler8.render(f5);
		Coupler9.render(f5);
		Coupler10.render(f5);
		Coupler11.render(f5);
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
