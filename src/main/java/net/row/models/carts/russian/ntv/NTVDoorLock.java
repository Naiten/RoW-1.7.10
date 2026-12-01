package net.row.models.carts.russian.ntv;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class NTVDoorLock extends ModelBase{

	public final ModelRenderer Lock;
	public final ModelRenderer Lock_pin;

	public NTVDoorLock(){
		textureWidth = 512;
		textureHeight = 128;

		Lock = new ModelRenderer(this, 259, 111);
		Lock.addBox(-1F, -1F, -0.5F, 9, 2, 0);
		//Lock.setRotationPoint(-12F, 33F, 26.5F);
		Lock.rotateAngleY = 3.141592653589793F; // 180?
		//Lock.rotateAngleZ = 1.645329251994329F; // 93?

		Lock_pin = new ModelRenderer(this, 310, 111);
		// offset, size
		Lock_pin.addBox(-0.5F, -0.5F, 0F, 1, 1, 1);
		// pivot
		//Lock_pin.setRotationPoint(-12F, 33F, 26F);
		Lock_pin.rotateAngleZ = 0.785398163397448F; // 45?
	}

	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Lock.render(f5);
		Lock_pin.render(f5);
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
