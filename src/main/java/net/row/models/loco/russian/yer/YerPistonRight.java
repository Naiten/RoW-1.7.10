package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerPistonRight extends ModelBase{

	public final ModelRenderer box_b;
	public final ModelRenderer box_c;
	public final ModelRenderer box_d;
	public final ModelRenderer box_e;
	public final ModelRenderer box_f;

	public YerPistonRight(){
		textureWidth = 64;
		textureHeight = 32;

		box_b = new ModelRenderer(this, 0, 0);
		box_b.addBox(0F, 0F, 0F, 4, 2, 2);
		box_b.setRotationPoint(-2F, -7F, -0.5F);
		box_b.mirror = true;

		box_c = new ModelRenderer(this, 14, 6);
		box_c.addBox(0F, 0F, 0F, 2, 3, 2);
		box_c.setRotationPoint(-1F, -1F, -2.5F);
		box_c.mirror = true;

		box_d = new ModelRenderer(this, 0, 5);
		box_d.addBox(0F, 0F, 0F, 4, 2, 2);
		box_d.setRotationPoint(-2F, -2F, -0.5F);
		box_d.mirror = true;

		box_e = new ModelRenderer(this, 14, 0);
		box_e.addBox(0F, 0F, 0F, 2, 3, 2);
		box_e.setRotationPoint(-1F, -5F, -0.5F);
		box_e.mirror = true;

		box_f = new ModelRenderer(this, 24, 0);
		box_f.addBox(0F, 0F, 0F, 13, 1, 1);
		box_f.setRotationPoint(1F, -4F, 0F);
		box_f.mirror = true;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box_b.render(f5);
		box_c.render(f5);
		box_d.render(f5);
		box_e.render(f5);
		box_f.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
