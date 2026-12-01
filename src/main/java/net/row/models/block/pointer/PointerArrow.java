package net.row.models.block.pointer;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class PointerArrow extends ModelBase{
	public final ModelRenderer arrow_plate;
	public final ModelRenderer arrow_pole;

	public PointerArrow(){
		textureWidth = 64;
		textureHeight = 64;
		arrow_plate = new ModelRenderer(this, 40, -2);
		arrow_plate.addBox(0F, 0F, 0F, 0, 5, 8);
		arrow_plate.setRotationPoint(0F, 20F, -4F);

		arrow_pole = new ModelRenderer(this, 59, 6);
		arrow_pole.addBox(0F, 0F, 0F, 1, 18, 1);
		arrow_pole.setRotationPoint(-0.5F, 3F, -0.5F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		arrow_plate.render(f5);
		arrow_pole.render(f5);
	}

	private void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
