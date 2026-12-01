package net.row.models.coupler;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class PrimaryCoupler extends ModelBase{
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
	final ModelRenderer box;
	final ModelRenderer box0;

	public PrimaryCoupler(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 19, 9);
		box.addBox(-3F, -3F, 0F, 6, 4, 1);
		box.setRotationPoint(-14F, 4F, 11F);

		box0 = new ModelRenderer(this, 42, 9);
		box0.addBox(-3F, -3F, 0F, 6, 4, 1);
		box0.setRotationPoint(14F, 4F, 11F);

		Coupler1 = new ModelRenderer(this, 4, 4);
		Coupler1.addBox(-2F, -2F, 0F, 4, 4, 5);
		Coupler1.setRotationPoint(14F, 3F, 6F);

		Coupler2 = new ModelRenderer(this, 32, 4);
		Coupler2.addBox(-2F, -2F, 0F, 4, 4, 5);
		Coupler2.setRotationPoint(-14F, 3F, 6F);

		Coupler3 = new ModelRenderer(this, 0, 21);
		Coupler3.addBox(-1F, -1F, 0F, 2, 2, 3);
		Coupler3.setRotationPoint(14F, 3F, 4F);

		Coupler4 = new ModelRenderer(this, 12, 21);
		Coupler4.addBox(-1F, -1F, 0F, 2, 2, 3);
		Coupler4.setRotationPoint(-14F, 3F, 4F);

		Coupler5 = new ModelRenderer(this, 0, 14);
		Coupler5.addBox(-3F, -3F, 0F, 6, 6, 1);
		Coupler5.setRotationPoint(14F, 3F, 3F);

		Coupler6 = new ModelRenderer(this, 14, 14);
		Coupler6.addBox(-3F, -3F, 0F, 6, 6, 1);
		Coupler6.setRotationPoint(-14F, 3F, 3F);

		Coupler7 = new ModelRenderer(this, 24, 14);
		Coupler7.addBox(-2F, -2F, 0F, 4, 4, 7);
		Coupler7.setRotationPoint(0F, 3F, 11F);

		Coupler8 = new ModelRenderer(this, 0, 27);
		Coupler8.addBox(-1F, -1F, 0F, 2, 2, 2);
		Coupler8.setRotationPoint(0F, 3F, 9F);

		Coupler9 = new ModelRenderer(this, 40, 4);
		Coupler9.addBox(-0.5F, -1F, 0F, 1, 3, 2);
		Coupler9.setRotationPoint(0F, 3F, 8F);

		Coupler10 = new ModelRenderer(this, 22, 10);
		Coupler10.addBox(-0.5F, 0F, 0F, 1, 1, 1);
		Coupler10.setRotationPoint(0F, 4F, 7F);

		Coupler11 = new ModelRenderer(this, 38, 2);
		Coupler11.addBox(-0.5F, -1F, 0F, 1, 3, 1);
		Coupler11.setRotationPoint(0F, 3F, 6F);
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
		box.render(f5);
		box0.render(f5);
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
