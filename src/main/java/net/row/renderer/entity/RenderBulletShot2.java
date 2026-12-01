package net.row.renderer.entity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.row.models.howitzer.ModelShot_2;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderBulletShot2 extends Render{
	protected final ModelBase shot = new ModelShot_2();
	protected final ResourceLocation texture = new ResourceLocation("row:textures/cannon/howitzer/shot_2.png");

	public RenderBulletShot2(){
		this.shadowSize = 0.5F;
	}

	@Override
	public void doRender(Entity par1, double par2, double par4, double par6, float par8, float par9){
		GL11.glPushMatrix();
		GL11.glTranslated(par2, par4, par6);
		bindTexture(texture);
		shot.render((Entity) null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
	}

	@Override
	protected ResourceLocation getEntityTexture(Entity entity){
		return null;
	}
}
