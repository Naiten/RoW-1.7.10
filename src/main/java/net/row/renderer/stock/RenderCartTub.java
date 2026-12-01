package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.model.ModelBase;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.row.models.block.ModelCube;
import net.row.models.carts.russian.TubFrame;
import net.row.models.carts.russian.TubWheelset;
import net.row.models.coupler.CherCoupler;
import net.row.renderer.util.RenderUtils;
import net.row.stock.cart.CartCherepanovTub;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderCartTub extends RoWRenderRollingStock{
	protected final ModelBase frame = new TubFrame();
	protected final ModelBase coupler = new CherCoupler();
	protected final ModelBase wheelset = new TubWheelset();
	protected final ModelCube cube = new ModelCube();
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/tub/tub_frame.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/tub/tub_wheelset.png");
	protected CartCherepanovTub tub;

	public RenderCartTub(){
		this.shadowSize = 1.5F;
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		tub = (CartCherepanovTub) stock;

		GL11.glPushMatrix();
		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (4F/16F), 0F);
		GL11.glRotatef(-yaw + 180.0F, 0, 1, 0);
		GL11.glRotatef(pitch, 1, 0, 0);

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 6F/16, 0F);
		bindTexture(frameTexture);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		bindTexture(wheelTexture);
		GL11.glTranslatef(0F, 3/16F, 0F);
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F, 9F/16F);
		GL11.glRotatef(tub.wheelAngle[0], 1, 0, 0);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 0F, -9F/16F);
		GL11.glRotatef(tub.wheelAngle[0], 1, 0, 0);
		GL11.glScalef(-1.0F, -1.0F, 1.0F);
		this.wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		renderInventory(tub);

		GL11.glTranslatef(0F, (-3F/16F), 0F);
		GL11.glRotatef(-90, 0, 1, 0);
		RenderUtils.renderCouplings(this, tub);
		GL11.glPopMatrix();
	}

	private void renderInventory(IInventory inventory){
		GL11.glPushMatrix();
		GL11.glTranslatef(-4/16F, 16/16F, 12/16F);
		float f8 = 0.5F;
		GL11.glScalef(f8, f8, f8);
		for(byte q = 0; q < 2; q++){
			GL11.glPushMatrix();
			for(byte p = 0; p < 2; p++){
				GL11.glPushMatrix();
				for(byte o = 0; o < 4; o++){
					byte k = (byte) (q*8 + p*4 + o);
					if(tub.getStackInSlot(k) != null){
						if(tub.getStackInSlot(k).getItem() instanceof ItemBlock){
							Block block = ((ItemBlock) (tub.getStackInSlot(k)).getItem()).field_150939_a;
							bindTexture(new ResourceLocation("minecraft:textures/blocks/" + block.getIcon(1, tub.getStackInSlot(k).getItemDamage()).getIconName() + ".png"));
							cube.renderAll(0.0625F);
						}else{
							bindTexture(new ResourceLocation("row:textures/blocks_maps/crate_stick.png"));
							cube.renderAll(0.0625F);
						}
					}
					GL11.glTranslatef(0F, 0F, -1F);
				}
				GL11.glPopMatrix();
				GL11.glTranslatef(0F, -1F, 0F);
			}
			GL11.glPopMatrix();
			GL11.glTranslatef(1F, 0F, 0F);
		}
		GL11.glPopMatrix();
	}
}