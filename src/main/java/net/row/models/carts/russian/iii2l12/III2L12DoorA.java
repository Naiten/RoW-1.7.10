package net.row.models.carts.russian.iii2l12;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class III2L12DoorA extends ModelBase{
	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box39;
	public final ModelRenderer box4;
	public final ModelRenderer box5;
	public final ModelRenderer box6;
	public final ModelRenderer box7;
	public final ModelRenderer glass;

	public III2L12DoorA(){
		textureWidth = 512;
		textureHeight = 512;
		box = new ModelRenderer(this, 328, 219);
		box.addBox(0F, 0F, 0F, 12, 3, 1);
		box.setRotationPoint(-12F, 48F, 0F);
		box0 = new ModelRenderer(this, 311, 227);
		box0.addBox(0F, 0F, 0F, 2, 14, 1);
		box0.setRotationPoint(-12F, 34F, 0F);
		box1 = new ModelRenderer(this, 320, 227);
		box1.addBox(0F, 0F, 0F, 2, 14, 1);
		box1.setRotationPoint(-2F, 34F, 0F);
		box39 = new ModelRenderer(this, 464, 232);
		box39.addBox(-3F, 0F, 0F, 3, 1, 3);
		box39.setRotationPoint(-8F, 31F, -1F);
		box4 = new ModelRenderer(this, 332, 199);
		box4.addBox(0F, 0F, 0F, 10, 1, 1);
		box4.setRotationPoint(-11F, 36F, 1F);
		box5 = new ModelRenderer(this, 332, 199);
		box5.addBox(0F, 0F, 0F, 10, 1, 1);
		box5.setRotationPoint(-11F, 38F, 1F);
		box6 = new ModelRenderer(this, 284, 225);
		box6.addBox(0F, 0F, 0F, 12, 16, 1);
		box6.setRotationPoint(-12F, 18F, 0F);
		box7 = new ModelRenderer(this, 332, 199);
		box7.addBox(0F, 0F, 0F, 10, 1, 1);
		box7.setRotationPoint(-11F, 40F, 1F);
		glass = new ModelRenderer(this, 336, 202);
		glass.addBox(0F, 0F, 0F, 8, 14, 1);
		glass.setRotationPoint(-10F, 34F, -1F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box39.render(f5);
		box4.render(f5);
		box5.render(f5);
		box6.render(f5);
		box7.render(f5);
		glass.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
