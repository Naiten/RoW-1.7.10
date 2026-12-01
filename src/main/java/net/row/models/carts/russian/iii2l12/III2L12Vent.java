package net.row.models.carts.russian.iii2l12;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class III2L12Vent extends ModelBase{
	public final ModelRenderer box18;
	public final ModelRenderer box31;
	public final ModelRenderer box34;
	public final ModelRenderer box45;
	public final ModelRenderer box58;
	public final ModelRenderer box59;
	public final ModelRenderer box60;

	public III2L12Vent(){
		textureWidth = 512;
		textureHeight = 512;
		box18 = new ModelRenderer(this, 237, 321);
		box18.addBox(0F, 0F, 0F, 2, 12, 2);
		box18.setRotationPoint(-1F, 62F, -1F);
		box31 = new ModelRenderer(this, 248, 322);
		box31.addBox(0F, 0F, 0F, 4, 3, 6);
		box31.setRotationPoint(-2F, 70F, -3F);
		box34 = new ModelRenderer(this, 248, 322);
		box34.addBox(0F, 0F, 0F, 4, 3, 6);
		box34.setRotationPoint(3F, 70F, -2F);
		box34.rotateAngleY = -1.5707963267948966F;
		box45 = new ModelRenderer(this, 218, 323);
		box45.addBox(-1F, -2F, 0F, 4, 8, 4);
		box45.setRotationPoint(-1F, 65F, -2F);
		box58 = new ModelRenderer(this, 293, 325);
		box58.addBox(0F, 0F, 0F, 4, 1, 8);
		box58.setRotationPoint(4F, 71F, -2F);
		box58.rotateAngleY = -1.5707963267948966F;
		box59 = new ModelRenderer(this, 293, 325);
		box59.addBox(0F, 0F, 0F, 4, 1, 8);
		box59.setRotationPoint(-2F, 71F, -4F);
		box60 = new ModelRenderer(this, 273, 324);
		box60.addBox(0F, 0F, 0F, 6, 1, 6);
		box60.setRotationPoint(-3F, 71F, -3F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box18.render(f5);
		box31.render(f5);
		box34.render(f5);
		box45.render(f5);
		box58.render(f5);
		box59.render(f5);
		box60.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
