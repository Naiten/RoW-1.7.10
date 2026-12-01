package net.row;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.row.audio.*;
import net.row.block.*;
import net.row.entity.BulletShot2;
import net.row.entity.EntityTrackPreview;
import net.row.handlers.HandlerKeys;
import net.row.handlers.HandlerTrackOverlay;
import net.row.renderer.armour.RenderCap;
import net.row.renderer.block.*;
import net.row.renderer.entity.RenderBulletShot2;
import net.row.renderer.entity.RenderGunLightHowitzer;
import net.row.renderer.entity.RenderGunMachinegun50cal;
import net.row.renderer.entity.RenderTrackPreview;
import net.row.renderer.stock.*;
import net.row.renderer.tileentity.*;
import net.row.stock.cart.CartCaboose;
import net.row.stock.core.RoWLocomotiveSteam;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoSSW;
import net.row.tileentity.TileEntityClockWall;

import java.util.ArrayList;
import java.util.List;

@SideOnly(Side.CLIENT)
public class ProxyClient extends ProxyCommon{
	public static ModelBiped renderCap;
	public static ModelBiped armourShirt;
	public static ModelBiped armourPants;
	public static ModelBiped armourBoots;
	public static ModelBiped armourCoat;

	public ProxyClient(){
	}

	@Override
	public void init(){
		super.init();
		this.initEntityRenders();
		this.initTESRs();
		this.initISBRH();
		this.initItemRenders();
		HandlerKeys.init();
		FMLCommonHandler.instance().bus().register(new HandlerKeys());
		MinecraftForge.EVENT_BUS.register(new HandlerTrackOverlay());
		renderCap = new RenderCap();
		armourShirt = new ModelBiped(0.115F);
		armourPants = new ModelBiped(0.120F);
		armourBoots = new ModelBiped(0.115F);
		armourCoat = new ModelBiped(0.125F);
	}

	private void initEntityRenders(){
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.loco.LocoHandcar.class, new RenderHandcar());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.loco.LocoCherepanov.class, new RenderLocoCher());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.tender.TenderCherepanov.class, new RenderTenderCher());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.cart.CartCherepanovTub.class, new RenderCartTub());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.loco.LocoYer.class, new RenderLocoYer());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.cart.CartFlatbed.class, new RenderCartFlatbed());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.cart.CartFlatbedLong.class, new RenderCartFlatbedLong());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.cart.CartNT.class, new RenderCartNT());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.cart.CartNTV.class, new RenderCartNTV());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.cart.CartIII2L12.class, new RenderCartIII2L14());
		RenderingRegistry.registerEntityRenderingHandler(CartCaboose.class, new RenderCartCaboose());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.loco.LocoOv.class, new RenderLocoOv());
		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.tender.TenderOv.class, new RenderTenderOv());

		RenderingRegistry.registerEntityRenderingHandler(net.row.stock.loco.LocoSSW.class, new RenderLocoSSW());
		RenderingRegistry.registerEntityRenderingHandler(net.row.entity.GunHowitzerLight.class, new RenderGunLightHowitzer());
		RenderingRegistry.registerEntityRenderingHandler(net.row.entity.GunMachinegun50cal.class, new RenderGunMachinegun50cal());
		RenderingRegistry.registerEntityRenderingHandler(BulletShot2.class, new RenderBulletShot2());
		RenderingRegistry.registerEntityRenderingHandler(EntityTrackPreview.class, new RenderTrackPreview());
	}

	private void initTESRs(){
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityClockPole.class, new RendererClockPole());
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityClockTower.class, new RendererClockTower());
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityCrate.class, new RendererCrate());
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityLampPole.class, new RendererLampPole());
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityLampWall.class, new RendererLampWall());
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityPointer.class, new RendererPointer());
		ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileEntityTrackNormal.class, new RendererTrackNormal());
		ClientRegistry.bindTileEntitySpecialRenderer(TileEntityClockWall.class, new RendererClockWall());
		//ClientRegistry.bindTileEntitySpecialRenderer(net.row.tileentity.TileTrackGag.class, new RenderTrackGag());
	}

	private void initISBRH(){
		BlockPlatform.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockBench.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockTrackNormal.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockCrossingBase.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockCrossingBase.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockCrossingBase.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockSwitchMotor.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockLantern.renderType = RenderingRegistry.getNextAvailableRenderId();
		BlockGagTrack.renderType = RenderingRegistry.getNextAvailableRenderId();

		RenderingRegistry.registerBlockHandler(BlockPlatform.renderType, new RendererPlatform());
		RenderingRegistry.registerBlockHandler(BlockBench.renderType, new RendererBench());
		RenderingRegistry.registerBlockHandler(BlockTrackNormal.renderType, new RendererTrack());
		RenderingRegistry.registerBlockHandler(BlockCrossingBase.renderType, new RendererCrossing());
		RenderingRegistry.registerBlockHandler(BlockCrossingBase.renderType, new RendererCrossing());
		RenderingRegistry.registerBlockHandler(BlockCrossingBase.renderType, new RendererCrossing());
		RenderingRegistry.registerBlockHandler(BlockSwitchMotor.renderType, new RendererSwitchMotor());
		RenderingRegistry.registerBlockHandler(BlockLantern.renderType, new RendererLantern());
		RenderingRegistry.registerBlockHandler(BlockGagTrack.renderType, new RendererGagTrack());
	}

	public void initItemRenders(){
		//MinecraftForgeClient.registerItemRenderer(RoWItems.rifleMosin, new RenderMosin());
	}

	@Override
	public World getWorldFromPacketCtx(MessageContext ctx){
		return Minecraft.getMinecraft().theWorld;
	}

	@Override
	public void playSoundFirebox(RoWLocomotiveSteam loco){
		FMLClientHandler.instance().getClient().getSoundHandler().playSound(new SoundFirebox(loco));
	}

	@Override
	public void playSoundRoll(RoWRollingStock stock){
		FMLClientHandler.instance().getClient().getSoundHandler().playSound(new SoundStockRoll(stock));
	}

	@Override
	public void playSoundSkirr(RoWRollingStock stock){
		FMLClientHandler.instance().getClient().getSoundHandler().playSound(new SoundStockSkirr(stock));
	}

	@Override
	public void playSSWMotor(LocoSSW loco){
		FMLClientHandler.instance().getClient().getSoundHandler().playSound(new SoundSSWMotor(loco));
	}

	@Override
	public void playCompressor(LocoSSW loco){
		FMLClientHandler.instance().getClient().getSoundHandler().playSound(new SoundCompressor(loco));
	}

	@Override
	public void setItemsTab(){
		List<ItemStack> l = new ArrayList<>();
		RoW.instance.tabRoW.getItems(l);
		for(ItemStack stack : l){
			stack.getItem().setCreativeTab(RoW.instance.tabRoW);
		}
	}
}