package net.row.models.carts.russian.iii2l12;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class III2L12Window extends ModelBase{
	public final ModelRenderer box23;
	public final ModelRenderer box35;
	public final ModelRenderer box38;
	public final ModelRenderer box40;
	public final ModelRenderer box41;
	public final ModelRenderer oknoramka1;
	public final ModelRenderer oknoramka2;
	public final ModelRenderer oknoramka3;
	public final ModelRenderer oknosteklo;

	public III2L12Window(){
		textureWidth = 512;
		textureHeight = 512;
		box23 = new ModelRenderer(this, 19, 446);
		box23.addBox(0F, 1F, -1F, 14, 1, 2);
		box23.setRotationPoint(-7F, 48F, -1F);
		box23.rotateAngleX = -0.24434609527920614F;
		box35 = new ModelRenderer(this, 19, 443);
		box35.addBox(0F, 0F, 0F, 12, 1, 1);
		box35.setRotationPoint(-6F, 33F, -1F);
		box38 = new ModelRenderer(this, 19, 443);
		box38.addBox(0F, 0F, 0F, 12, 1, 1);
		box38.setRotationPoint(-6F, 48F, -1F);
		box40 = new ModelRenderer(this, 10, 438);
		box40.addBox(0F, 0F, 0F, 1, 14, 1);
		box40.setRotationPoint(-6F, 34F, -1F);
		box41 = new ModelRenderer(this, 5, 438);
		box41.addBox(0F, 0F, 0F, 1, 14, 1);
		box41.setRotationPoint(5F, 34F, -1F);
		oknoramka1 = new ModelRenderer(this, 46, 405);
		oknoramka1.addBox(0F, 0F, 0.5F, 1, 37, 1);
		oknoramka1.setRotationPoint(-7F, 17F, -2F);
		oknoramka2 = new ModelRenderer(this, 25, 451);
		oknoramka2.addBox(0F, 0F, 0.5F, 12, 1, 1);
		oknoramka2.setRotationPoint(-6F, 32F, -2F);
		oknoramka3 = new ModelRenderer(this, 46, 405);
		oknoramka3.addBox(0F, 0F, 0.5F, 1, 37, 1);
		oknoramka3.setRotationPoint(6F, 17F, -2F);
		oknosteklo = new ModelRenderer(this, 21, 426);
		oknosteklo.addBox(0F, 0F, 0.5F, 10, 14, 1);
		oknosteklo.setRotationPoint(-5F, 34F, -1F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box23.render(f5);
		box35.render(f5);
		box38.render(f5);
		box40.render(f5);
		box41.render(f5);
		oknoramka1.render(f5);
		oknoramka2.render(f5);
		oknoramka3.render(f5);
		oknosteklo.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
