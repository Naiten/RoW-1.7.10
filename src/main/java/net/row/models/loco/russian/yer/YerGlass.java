package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerGlass extends ModelBase{
	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box2;
	public final ModelRenderer box3;
	public final ModelRenderer box4;
	public final ModelRenderer glass_side_1;
	public final ModelRenderer glass_side_2;

	public YerGlass(){
		textureWidth = 64;
		textureHeight = 32;
		box = new ModelRenderer(this, 31, 0);
		box.addBox(0F, 0F, 0F, 1, 12, 7);
		box.setRotationPoint(29.5F, 43F, 13F);
		box0 = new ModelRenderer(this, 31, 0);
		box0.addBox(0F, 0F, 0F, 1, 12, 7);
		box0.setRotationPoint(29.5F, 43F, -20F);
		box1 = new ModelRenderer(this, 48, 0);
		box1.addBox(0F, 0F, 0F, 1, 12, 7);
		box1.setRotationPoint(63.5F, 43F, -20F);
		box2 = new ModelRenderer(this, 48, 0);
		box2.addBox(0F, 0F, 0F, 1, 12, 7);
		box2.setRotationPoint(63.5F, 43F, 13F);
		box3 = new ModelRenderer(this, 18, 0);
		box3.addBox(0F, 0F, 0F, 1, 5, 5);
		box3.setRotationPoint(29.5F, 50F, 4F);
		box4 = new ModelRenderer(this, 18, 0);
		box4.addBox(0F, 0F, 0F, 1, 5, 5);
		box4.setRotationPoint(29.5F, 50F, -9F);
		glass_side_1 = new ModelRenderer(this, 0, 0);
		glass_side_1.addBox(0F, 0F, 0F, 7, 12, 1);
		glass_side_1.setRotationPoint(34F, 43F, -23.5F);
		glass_side_2 = new ModelRenderer(this, 0, 14);
		glass_side_2.addBox(0F, 0F, 0F, 7, 12, 1);
		glass_side_2.setRotationPoint(34F, 43F, 21.5F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box2.render(f5);
		box3.render(f5);
		box4.render(f5);
		glass_side_1.render(f5);
		glass_side_2.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
