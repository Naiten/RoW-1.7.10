package net.row.models.loco.russian.yer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class YerDoorRight extends ModelBase{

	public final ModelRenderer box46;

	public YerDoorRight(){
		textureWidth = 512;
		textureHeight = 256;
		box46 = new ModelRenderer(this, 64, 86);
		box46.addBox(-10F, 0F, 0F, 10, 21, 1);
		//box46.setRotationPoint(58F, 21F, -22F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box46.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
