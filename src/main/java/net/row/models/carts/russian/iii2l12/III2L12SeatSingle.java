package net.row.models.carts.russian.iii2l12;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class III2L12SeatSingle extends ModelBase{
	public final ModelRenderer box23;
	public final ModelRenderer box31;
	public final ModelRenderer box34;
	public final ModelRenderer box35;
	public final ModelRenderer box38;
	public final ModelRenderer box4;
	public final ModelRenderer box40;
	public final ModelRenderer box41;
	public final ModelRenderer box43;
	public final ModelRenderer box5;
	public final ModelRenderer box7;
	public final ModelRenderer box8;

	public III2L12SeatSingle(){
		textureWidth = 512;
		textureHeight = 512;
		box23 = new ModelRenderer(this, 277, 304);
		box23.addBox(0F, 0F, 0F, 8, 1, 1);
		box23.setRotationPoint(-8F, 18F, 6F);
		box31 = new ModelRenderer(this, 25, 284);
		box31.addBox(0F, -1F, 0F, 5, 1, 18);
		box31.setRotationPoint(-6F, 26F, -9F);
		box31.rotateAngleZ = -0.12217304763960307F;
		box34 = new ModelRenderer(this, 2, 281);
		box34.addBox(0F, 0F, 0F, 2, 1, 18);
		box34.setRotationPoint(-8F, 25F, -9F);
		box35 = new ModelRenderer(this, 152, 285);
		box35.addBox(-1F, -1F, 0F, 1, 1, 18);
		box35.setRotationPoint(-8F, 26F, -9F);
		box35.rotateAngleZ = -5.846852994181004F;
		box38 = new ModelRenderer(this, 180, 284);
		box38.addBox(-1F, 0F, 0F, 6, 1, 16);
		box38.setRotationPoint(-6F, 24F, -8F);
		box4 = new ModelRenderer(this, 126, 273);
		box4.addBox(0F, 0F, 0F, 1, 6, 18);
		box4.setRotationPoint(-1F, 31F, -9F);
		box4.rotateAngleZ = -0.06981317007977318F;
		box40 = new ModelRenderer(this, 212, 289);
		box40.addBox(-1F, 0F, 0F, 4, 6, 1);
		box40.setRotationPoint(-5F, 19F, -7F);
		box41 = new ModelRenderer(this, 277, 304);
		box41.addBox(0F, 0F, 0F, 8, 1, 1);
		box41.setRotationPoint(-8F, 18F, -7F);
		box43 = new ModelRenderer(this, 212, 289);
		box43.addBox(-1F, 0F, 0F, 4, 6, 1);
		box43.setRotationPoint(-5F, 19F, 6F);
		box5 = new ModelRenderer(this, 104, 280);
		box5.addBox(-5F, -1F, 0F, 1, 2, 18);
		box5.setRotationPoint(4F, 30F, -9F);
		box7 = new ModelRenderer(this, 78, 277);
		box7.addBox(0F, 0F, 0F, 3, 1, 18);
		box7.setRotationPoint(-1F, 29F, -9F);
		box7.rotateAngleZ = -1.5009831567151235F;
		box8 = new ModelRenderer(this, 54, 280);
		box8.addBox(-2F, 0F, 0F, 2, 1, 18);
		box8.setRotationPoint(0F, 26F, -9F);
		box8.rotateAngleZ = -5.323254218582705F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box23.render(f5);
		box31.render(f5);
		box34.render(f5);
		box35.render(f5);
		box38.render(f5);
		box4.render(f5);
		box40.render(f5);
		box41.render(f5);
		box43.render(f5);
		box5.render(f5);
		box7.render(f5);
		box8.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
