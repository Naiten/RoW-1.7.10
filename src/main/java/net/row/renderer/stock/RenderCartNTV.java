package net.row.renderer.stock;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.row.models.carts.russian.ntv.*;
import net.row.models.coupler.PrimaryCoupler;
import net.row.registry.RoWConfig;
import net.row.renderer.tileentity.RendererCrate;
import net.row.renderer.util.RenderUtils;
import net.row.stock.cart.CartNTV;
import net.row.stock.core.RoWRollingStock;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderCartNTV extends RoWRenderRollingStock{
	private static final RendererCrate crateRender = new RendererCrate();
	protected final ModelBase box = new NTVBody();
	protected final ModelBase beds = new NTVBeds();
	protected final ModelBase door = new NTVDoor();
	protected final ModelBase lock = new NTVDoorLock();
	protected final ModelBase frame = new NTVFrame();
	protected final ModelBase coupler = new PrimaryCoupler();
	protected final ModelBase wheelset = new NTVWheelset();
	protected final ModelBase suspension = new NTVSuspension();
	protected final ResourceLocation frameTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_frame.png");
	protected final ResourceLocation bodyTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_body.png");
	protected final ResourceLocation suspensionTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_suspension.png");
	protected final ResourceLocation wheelTexture = new ResourceLocation("row:textures/stock/cart/ntv/ntv_wheelset.png");
	protected final RenderBlocks renderBlocks;
	protected CartNTV cart;

	private float stage, lockS, doorS;
	private float lockDiv = 0.3F;
	private float doorDiv = 0.2F;

	public RenderCartNTV(){
		this.shadowSize = 1.5F;
		this.renderBlocks = new RenderBlocks();
	}

	@Override
	public void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick){
		cart = (CartNTV) stock;
		GL11.glPushMatrix();

		GL11.glTranslated(dx, dy, dz);
		GL11.glTranslatef(0F, (1F/16F), 0F);
		GL11.glRotatef(-yaw + 90.0F, 0, 1, 0);
		GL11.glRotatef(-pitch, 0, 0, 1);

		bindTexture(frameTexture);
		frame.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		bindTexture(bodyTexture);
		box.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		if((cart.modified & 1) == 1)
			beds.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);

		stage = cart.RSDoor.getStageRelative(partialTick);
		lockS = stage > lockDiv ? 1 : stage/lockDiv;
		doorS = stage < doorDiv ? 0 : (stage - doorDiv)/(1F - doorDiv);

		GL11.glPushMatrix();
		GL11.glTranslatef(30F/16*doorS, 0F, 0F/16F);
		door.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPushMatrix();
		GL11.glTranslatef(-12F/16, 33F/16, 26F/16);
		GL11.glRotatef(lockS*-267F, 0, 0, 1);
		lock.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glRotatef(180F, 0, 1, 0);
		GL11.glTranslatef(30F/16*cart.RSDoor.getStageRelative(partialTick), 0F, 0F/16F);
		door.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPushMatrix();
		GL11.glTranslatef(-12F/16, 33F/16, 26F/16);
		GL11.glRotatef(lockS*-267F, 0, 0, 1);
		lock.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-30F/16F, 0F, 0F);
		bindTexture(suspensionTexture);
		suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glTranslatef(60F/16F, 0F, 0F);
		suspension.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(30F/16F, 6F/16F, 0F);
		GL11.glRotatef(-cart.wheelAngle[0], 0, 0, 1);
		bindTexture(wheelTexture);
		wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(-30F/16F, 6F/16F, 0F);
		GL11.glRotatef(-cart.wheelAngle[0], 0, 0, 1);
		wheelset.render(stock, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, (6F/16F), 0F);
		RenderUtils.renderCouplings(this, cart);
		GL11.glPopMatrix();

		if(!(cart.RSDoor.isFullyClosed() && RoWConfig.hideFreight))
			renderLoad();

		GL11.glPopMatrix();
	}

	void renderLoad(){
		GL11.glPushMatrix();
		GL11.glTranslatef(0F, 18F/16F, 0F);
		float scale = 0.66F;
		GL11.glScalef(scale, scale, scale);
		for(byte m = 0; m < 2; m++){
			GL11.glPushMatrix();
			GL11.glTranslatef(-61.4956F/16F, 8/16F, 24/16F);
			for(byte z = 0; z < 4; z++){
				GL11.glPushMatrix();
				for(byte y = 0; y < 3; y++){
					GL11.glPushMatrix();
					for(byte x = 0; x < 4; x++){
						byte slotId = (byte) (m*48 + z*12 + y*4 + x);
						if(cart.getStackInSlot(slotId) != null){
							boolean drawCrate = true;
							if(cart.getStackInSlot(slotId).getItem() instanceof ItemBlock){
								Block block = ((ItemBlock) (cart.getStackInSlot(slotId)).getItem()).field_150939_a;
								if(block.getRenderType() == 0 && block.getRenderBlockPass() == 0){
									GL11.glPushMatrix();
									bindTexture(TextureMap.locationBlocksTexture);
									renderBlocks.renderBlockAsItem(block,
											cart.getStackInSlot(slotId).getItemDamage(),
											cart.getBrightness(0F));
									GL11.glPopMatrix();
									GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
									drawCrate = false;
								}
							}
							if(drawCrate){
								bindTexture(crateRender.getTexture());
								GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
								crateRender.renderBlock(1);
							}
						}
						GL11.glTranslatef(0F, 0F, -1F);
					}
					GL11.glPopMatrix();
					GL11.glTranslatef(0F, 1F, 0F);
				}
				GL11.glPopMatrix();
				GL11.glTranslatef(1F, 0F, 0F);
			}
			GL11.glPopMatrix();
			GL11.glRotatef(180F, 0, 1, 0);
		}
		GL11.glPopMatrix();
	}
}