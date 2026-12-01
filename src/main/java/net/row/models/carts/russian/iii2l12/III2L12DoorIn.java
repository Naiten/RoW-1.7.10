package net.row.models.carts.russian.iii2l12;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class III2L12DoorIn extends ModelBase{
	public final ModelRenderer box39;
	public final ModelRenderer box6;

	public III2L12DoorIn(){
		textureWidth = 512;
		textureHeight = 512;
		box39 = new ModelRenderer(this, 467, 232);
		box39.addBox(-3F, 0F, 0F, 3, 1, 3);
		box39.setRotationPoint(11F, 32F, -1F);
		box6 = new ModelRenderer(this, 406, 198);
		box6.addBox(0F, 0F, 0F, 12, 33, 1);
		box6.setRotationPoint(0F, 18F, 0F);
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		box39.render(f5);
		box6.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
