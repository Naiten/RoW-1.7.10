package net.row.models.track.normal;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

@SideOnly(Side.CLIENT)
public class TrackRight extends ModelBase{

	final ModelRenderer Sleeper1;
	final ModelRenderer Sleeper2;
	final ModelRenderer Sleeper3;
	final ModelRenderer Sleeper4;
	final ModelRenderer Sleeper5;
	final ModelRenderer Sleeper6;
	final ModelRenderer Sleeper7;
	final ModelRenderer Sleeper8;
	final ModelRenderer Sleeper9;
	final ModelRenderer Sleeper10;
	ModelRenderer Sleeper11;
	ModelRenderer Sleeper12;
	ModelRenderer Sleeper13;
	ModelRenderer Sleeper14;
	ModelRenderer Sleeper15;
	ModelRenderer Sleeper16;
	ModelRenderer Sleeper17;
	ModelRenderer Sleeper18;
	ModelRenderer Sleeper19;
	ModelRenderer Sleeper20;

	public TrackRight(){
		textureWidth = 128;
		textureHeight = 64;

		Sleeper1 = new ModelRenderer(this, 0, 0);
		Sleeper1.addBox(-20F, -2F, -6F, 40, 2, 4);
		Sleeper2 = new ModelRenderer(this, 0, 6);
		Sleeper2.addBox(-20F, -2F, 2F, 40, 2, 4);
		Sleeper3 = new ModelRenderer(this, 0, 12);
		Sleeper3.addBox(-20F, -2F, 10F, 41, 2, 4);
		Sleeper4 = new ModelRenderer(this, 0, 18);
		Sleeper4.addBox(-20F, -2F, 18F, 42, 2, 4);
		Sleeper5 = new ModelRenderer(this, 0, 24);
		Sleeper5.addBox(-20F, -2F, 26F, 43, 2, 4);
		Sleeper6 = new ModelRenderer(this, 0, 30);
		Sleeper6.addBox(-20F, -2F, 34F, 45, 2, 4);
		Sleeper7 = new ModelRenderer(this, 0, 36);
		Sleeper7.addBox(-20F, -2F, 42F, 46, 2, 4);
		Sleeper8 = new ModelRenderer(this, 0, 42);
		Sleeper8.addBox(-20F, -2F, 50F, 49, 2, 4);
		Sleeper9 = new ModelRenderer(this, 0, 48);
		Sleeper9.addBox(-20F, -2F, 58F, 52, 2, 4);
		Sleeper10 = new ModelRenderer(this, 0, 54);
		Sleeper10.addBox(-20F, -2F, 66F, 53, 2, 4);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Sleeper1.render(f5);
		Sleeper2.render(f5);
		Sleeper3.render(f5);
		Sleeper4.render(f5);
		Sleeper5.render(f5);
		Sleeper6.render(f5);
		Sleeper7.render(f5);
		Sleeper8.render(f5);
		Sleeper9.render(f5);
		Sleeper10.render(f5);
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
