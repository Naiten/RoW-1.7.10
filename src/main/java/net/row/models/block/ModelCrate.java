package net.row.models.block;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelCrate extends ModelBase{

	public final ModelRenderer box11;
	public final ModelRenderer box12;
	public final ModelRenderer box13;
	public final ModelRenderer box14;
	public final ModelRenderer box15;
	public final ModelRenderer box16;
	public final ModelRenderer box17;
	public final ModelRenderer box18;
	public final ModelRenderer box19;
	public final ModelRenderer box20;
	public final ModelRenderer box21;
	public final ModelRenderer box22;

	public ModelCrate(){
		textureWidth = 64;
		textureHeight = 32;

		box11 = new ModelRenderer(this, 8, 17);
		box11.addBox(0F, 0F, 0F, 14, 1, 14);
		box11.setRotationPoint(-7F, 0F, -7F);

		box12 = new ModelRenderer(this, 5, 7);
		box12.addBox(0F, 0F, 0F, 1, 7, 2);
		box12.setRotationPoint(-8F, 0F, -6F);

		box13 = new ModelRenderer(this, 5, 7);
		box13.addBox(0F, 0F, 0F, 1, 7, 2);
		box13.setRotationPoint(-8F, 0F, 4F);

		box14 = new ModelRenderer(this, 0, 0);
		box14.addBox(0F, 0F, 0F, 12, 5, 1);
		box14.setRotationPoint(7F, 1F, -6F);
		box14.rotateAngleY = -1.5707963267948966F;

		box15 = new ModelRenderer(this, 1, 7);
		box15.addBox(0F, 0F, 0F, 1, 7, 2);
		box15.setRotationPoint(7F, 0F, 4F);

		box16 = new ModelRenderer(this, 5, 7);
		box16.addBox(0F, 0F, 0F, 1, 7, 2);
		box16.setRotationPoint(7F, 0F, -6F);

		box17 = new ModelRenderer(this, 8, 17);
		box17.addBox(0F, 0F, 0F, 14, 1, 14);
		box17.setRotationPoint(-7F, 6F, -7F);

		box18 = new ModelRenderer(this, 30, 0);
		box18.addBox(0F, 0F, 0F, 16, 5, 1);
		box18.setRotationPoint(-8F, 1F, 6F);

		box19 = new ModelRenderer(this, 30, 0);
		box19.addBox(0F, 0F, 0F, 16, 5, 1);
		box19.setRotationPoint(-8F, 1F, -7F);

		box20 = new ModelRenderer(this, 0, 0);
		box20.addBox(0F, 0F, 0F, 12, 5, 1);
		box20.setRotationPoint(-6F, 1F, -6F);
		box20.rotateAngleY = -1.5707963267948966F;

		box21 = new ModelRenderer(this, 32, 8);
		box21.addBox(0F, 0F, 0F, 14, 1, 2);
		box21.setRotationPoint(-3F, 7F, -7F);
		box21.rotateAngleY = -1.5707963267948966F;

		box22 = new ModelRenderer(this, 32, 8);
		box22.addBox(0F, 0F, 0F, 14, 1, 2);
		box22.setRotationPoint(5F, 7F, -7F);
		box22.rotateAngleY = -1.5707963267948966F;
	}

	public void renderAll(float scale){
		box11.render(scale);
		box12.render(scale);
		box13.render(scale);
		box14.render(scale);
		box15.render(scale);
		box16.render(scale);
		box17.render(scale);
		box18.render(scale);
		box19.render(scale);
		box20.render(scale);
		box21.render(scale);
		box22.render(scale);
	}
}
