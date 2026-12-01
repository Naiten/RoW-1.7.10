package net.row.models.howitzer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelMount extends ModelBase{

	public final ModelRenderer box0;
	public final ModelRenderer box22;
	public final ModelRenderer box23;
	public final ModelRenderer box24;
	public final ModelRenderer box26;
	public final ModelRenderer box27;
	public final ModelRenderer box28;
	public final ModelRenderer box29;
	public final ModelRenderer box37;
	public final ModelRenderer box44;
	public final ModelRenderer box45;
	public final ModelRenderer box46;

	public ModelMount(){
		textureWidth = 128;
		textureHeight = 64;

		box0 = new ModelRenderer(this, 0, 23);
		box0.addBox(0F, 0F, 0F, 1, 2, 8);
		box0.setRotationPoint(3F, 13F, -4F);

		box22 = new ModelRenderer(this, 26, 37);
		box22.addBox(0F, 0F, 0F, 1, 7, 4);
		box22.setRotationPoint(3F, 15F, -4F);

		box23 = new ModelRenderer(this, 19, 39);
		box23.addBox(0F, -8F, 0F, 1, 8, 2);
		box23.setRotationPoint(4F, 22F, 0F);
		box23.rotateAngleX = -5.777039824101231F;
		box23.rotateAngleY = -3.141592653589793F;

		box24 = new ModelRenderer(this, 12, 39);
		box24.addBox(0F, -8F, 0F, 1, 8, 2);
		box24.setRotationPoint(-3F, 22F, 0F);
		box24.rotateAngleX = -5.777039824101231F;
		box24.rotateAngleY = -3.141592653589793F;

		box26 = new ModelRenderer(this, 9, 34);
		box26.addBox(0F, -1F, -1F, 2, 2, 2);
		box26.setRotationPoint(-5F, 22F, -2F);
		box26.rotateAngleX = -3.9269908169872414F;

		box27 = new ModelRenderer(this, 1, 49);
		box27.addBox(0F, -1F, -1F, 2, 3, 3);
		box27.setRotationPoint(4F, 15F, 0F);
		box27.rotateAngleX = 0.7853981633974483F;

		box28 = new ModelRenderer(this, 19, 23);
		box28.addBox(0F, 0F, 0F, 1, 2, 8);
		box28.setRotationPoint(-4F, 13F, -4F);

		box29 = new ModelRenderer(this, 1, 37);
		box29.addBox(0F, 0F, 0F, 1, 7, 4);
		box29.setRotationPoint(-4F, 15F, -4F);

		box37 = new ModelRenderer(this, 30, 49);
		box37.addBox(0F, 0F, 0F, 6, 3, 6);
		box37.setRotationPoint(-3F, 11F, -3F);

		box44 = new ModelRenderer(this, 1, 49);
		box44.addBox(0F, -1F, -1F, 2, 3, 3);
		box44.setRotationPoint(-4F, 15F, 0F);
		box44.rotateAngleX = 0.7853981633974483F;
		box44.rotateAngleY = 3.141592653589793F;

		box45 = new ModelRenderer(this, 18, 34);
		box45.addBox(0F, -1F, -1F, 2, 2, 2);
		box45.setRotationPoint(5F, 22F, -2F);
		box45.rotateAngleX = -3.9269908169872414F;
		box45.rotateAngleY = -3.141592653589793F;

		box46 = new ModelRenderer(this, 11, 22);
		box46.addBox(0F, 0F, 0F, 1, 2, 6);
		box46.setRotationPoint(3F, 13F, 3F);
		box46.rotateAngleY = -1.5707963267948966F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box0.render(f5);
		box22.render(f5);
		box23.render(f5);
		box24.render(f5);
		box26.render(f5);
		box27.render(f5);
		box28.render(f5);
		box29.render(f5);
		box37.render(f5);
		box44.render(f5);
		box45.render(f5);
		box46.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
