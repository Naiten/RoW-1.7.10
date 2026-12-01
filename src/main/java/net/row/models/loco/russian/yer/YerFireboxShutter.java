package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerFireboxShutter extends ModelBase{

	public final ModelRenderer box56;
	public final ModelRenderer box57;
	public final ModelRenderer box58;
	public final ModelRenderer box59;

	public YerFireboxShutter(){
		textureWidth = 512;
		textureHeight = 256;

		box56 = new ModelRenderer(this, 111, 145);
		box56.addBox(0F, 0F, 0F, 1, 8, 8);
		box56.setRotationPoint(0F, 25F, 0F);

		box57 = new ModelRenderer(this, 112, 142);
		box57.addBox(0F, 0F, 0F, 1, 8, 1);
		box57.setRotationPoint(1F, 29F, 6F);

		box58 = new ModelRenderer(this, 111, 163);
		box58.addBox(-1F, 0F, 0F, 2, 1, 2);
		box58.setRotationPoint(0F, 31F, -1F);
		box58.rotateAngleY = -6.073745796940266F;

		box59 = new ModelRenderer(this, 111, 163);
		box59.addBox(-1F, 0F, 0F, 2, 1, 2);
		box59.setRotationPoint(0F, 26F, -1F);
		box59.rotateAngleY = -6.073745796940266F;
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);

		box56.render(f5);
		box57.render(f5);
		box58.render(f5);
		box59.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
