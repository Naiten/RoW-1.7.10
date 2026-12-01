package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerBufferlight extends ModelBase{

	public final ModelRenderer box;
	public final ModelRenderer box0;
	public final ModelRenderer box1;
	public final ModelRenderer box5;

	public YerBufferlight(){
		textureWidth = 64;
		textureHeight = 32;

		box = new ModelRenderer(this, 1, 21);
		box.addBox(0F, 0F, 0F, 4, 4, 6);
		box.setRotationPoint(-7F, 1F, -3F);

		box0 = new ModelRenderer(this, 29, 21);
		box0.addBox(0F, 0F, 0F, 4, 6, 4);
		box0.setRotationPoint(-7F, 0F, -2F);

		box1 = new ModelRenderer(this, 20, 21);
		box1.addBox(0F, 0F, 0F, 2, 3, 2);
		box1.setRotationPoint(-6F, 6F, -1F);

		box5 = new ModelRenderer(this, 1, 13);
		box5.addBox(0F, 0F, 0F, 3, 1, 6);
		box5.setRotationPoint(-6F, -1F, -3F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box.render(f5);
		box0.render(f5);
		box1.render(f5);
		box5.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
