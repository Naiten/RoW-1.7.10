package net.row.models.track.normal;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

@SideOnly(Side.CLIENT)
public class TrackX01R extends ModelBase{
	final ModelRenderer Foot1;
	final ModelRenderer Foot2;
	final ModelRenderer Web1;
	final ModelRenderer Web2;
	final ModelRenderer Head1;
	final ModelRenderer Head2;

	public TrackX01R(){
		textureWidth = 128;
		textureHeight = 32;
		Foot1 = new ModelRenderer(this, 2, 14);
		Foot1.addBox(-8F, 0F, -2F, 16, 1, 4);
		Foot1.setRotationPoint(-13F, -3F, 0F);
		Foot1.setTextureSize(128, 32);
		Foot1.mirror = true;
		setRotation(Foot1, 0F, -1.570796F, 0F);
		Foot2 = new ModelRenderer(this, 2, 21);
		Foot2.addBox(-8F, 0F, -2F, 16, 1, 4);
		Foot2.setRotationPoint(13F, -3F, 0F);
		Foot2.setTextureSize(128, 32);
		Foot2.mirror = true;
		setRotation(Foot2, 0F, -1.570796F, 0F);
		Web1 = new ModelRenderer(this, 44, 18);
		Web1.addBox(-8F, -1F, -0.5F, 16, 2, 1);
		Web1.setRotationPoint(-13F, -4F, 0F);
		Web1.setTextureSize(128, 32);
		Web1.mirror = true;
		setRotation(Web1, 0F, -1.570796F, 0F);
		Web2 = new ModelRenderer(this, 44, 21);
		Web2.addBox(-8F, -1F, -0.5F, 16, 2, 1);
		Web2.setRotationPoint(13F, -4F, 0F);
		Web2.setTextureSize(128, 32);
		Web2.mirror = true;
		setRotation(Web2, 0F, -1.570796F, 0F);
		Head1 = new ModelRenderer(this, 44, 12);
		Head1.addBox(-8F, 0F, -1F, 16, 1, 2);
		Head1.setRotationPoint(-13F, -6F, 0F);
		Head1.setTextureSize(128, 32);
		Head1.mirror = true;
		setRotation(Head1, 0F, -1.570796F, 0F);
		Head2 = new ModelRenderer(this, 44, 15);
		Head2.addBox(-8F, 0F, -1F, 16, 1, 2);
		Head2.setRotationPoint(13F, -6F, 0F);
		Head2.setTextureSize(128, 32);
		Head2.mirror = true;
		setRotation(Head2, 0F, -1.570796F, 0F);
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5){
		super.render(entity, f, f1, f2, f3, f4, f5);
		setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		Foot1.render(f5);
		Foot2.render(f5);
		Web1.render(f5);
		Web2.render(f5);
		Head1.render(f5);
		Head2.render(f5);
	}

	private void setRotation(ModelRenderer model, float x, float y, float z){
		model.rotateAngleX = x;
		model.rotateAngleY = y;
		model.rotateAngleZ = z;
	}

	@Override
	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5,
								  Entity entity){
		super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
	}
}
