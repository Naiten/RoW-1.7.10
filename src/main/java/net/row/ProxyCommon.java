package net.row;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.row.entity.BulletShot2;
import net.row.entity.EntityTenderFuel;
import net.row.entity.EntityTrackPreview;
import net.row.handlers.HandlerLight;
import net.row.handlers.HandlerTrack;
import net.row.network.PacketInventory;
import net.row.network.PacketStoker;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWItems;
import net.row.stock.cart.CartCaboose;
import net.row.stock.core.RoWLocomotiveSteam;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoSSW;

import java.util.ArrayList;
import java.util.List;

public class ProxyCommon{

	public ProxyCommon(){
	}

	public void init(){
		RoWBlocks.init();
		RoWItems.init();
		regPackets();
		regEntities();
		regRecipes();
		FMLCommonHandler.instance().bus().register(new HandlerLight());
		FMLCommonHandler.instance().bus().register(new HandlerTrack());
		MinecraftForge.EVENT_BUS.register(new HandlerTrack());
	}

	private void regPackets(){
		int packetId = 0;
		RoW.network.registerMessage(net.row.network.PacketRequestServerNBTData.Handler.class, net.row.network.PacketRequestServerNBTData.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketSendClientNBTData.Handler.class, net.row.network.PacketSendClientNBTData.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketRequestTrackData.Handler.class, net.row.network.PacketRequestTrackData.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketSendTrackData.Handler.class, net.row.network.PacketSendTrackData.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketSync.Handler.class, net.row.network.PacketSync.class, ++packetId, Side.CLIENT);
		//RoW.network.registerMessage(net.row.network.PacketSync.Handler.class, net.row.network.PacketSync.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketFuel.Handler.class, net.row.network.PacketFuel.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketReverse.Handler.class, net.row.network.PacketReverse.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketReverse.Handler.class, net.row.network.PacketReverse.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketRegulator.Handler.class, net.row.network.PacketRegulator.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketRegulator.Handler.class, net.row.network.PacketRegulator.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketBrake.Handler.class, net.row.network.PacketBrake.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketBrake.Handler.class, net.row.network.PacketBrake.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketHorn.Handler.class, net.row.network.PacketHorn.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketHorn.Handler.class, net.row.network.PacketHorn.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketLight.Handler.class, net.row.network.PacketLight.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketLight.Handler.class, net.row.network.PacketLight.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(PacketStoker.Handler.class, PacketStoker.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(PacketStoker.Handler.class, PacketStoker.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketMovement.Handler.class, net.row.network.PacketMovement.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketMovement.Handler.class, net.row.network.PacketMovement.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(net.row.network.PacketDismount.Handler.class, net.row.network.PacketDismount.class, ++packetId, Side.SERVER);
		RoW.network.registerMessage(net.row.network.PacketDismount.Handler.class, net.row.network.PacketDismount.class, ++packetId, Side.CLIENT);
		RoW.network.registerMessage(PacketInventory.Handler.class, PacketInventory.class, ++packetId, Side.SERVER);
	}

	private void regEntities(){
		int entityId = 0;
		final int trackingRange = 4*16*16;
		final int updateInterval = 10;
		EntityRegistry.registerModEntity(net.row.stock.loco.LocoHandcar.class, "Handcar", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.loco.LocoCherepanov.class, "Cherepanov", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.tender.TenderCherepanov.class, "TenderCher", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.cart.CartCherepanovTub.class, "CherTub", ++entityId, RoW.instance, trackingRange, updateInterval, false);

		EntityRegistry.registerModEntity(net.row.stock.loco.LocoYer.class, "LocoYer", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.cart.CartFlatbed.class, "CartFlatbed", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.cart.CartFlatbedLong.class, "CartFlatbedLong", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.cart.CartNT.class, "CartNT", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.cart.CartNTV.class, "NTV", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.cart.CartIII2L12.class, "III2L12", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(CartCaboose.class, "Bobber", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.loco.LocoOv.class, "LocoOv", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.stock.tender.TenderOv.class, "TenderOv", ++entityId, RoW.instance, trackingRange, updateInterval, false);

		EntityRegistry.registerModEntity(net.row.stock.loco.LocoSSW.class, "LocoSSW", ++entityId, RoW.instance, trackingRange, updateInterval, false);
		EntityRegistry.registerModEntity(net.row.entity.GunHowitzerLight.class, "Howitzer", ++entityId, RoW.instance, trackingRange, updateInterval, true);
		EntityRegistry.registerModEntity(net.row.entity.GunMachinegun50cal.class, "Machinegun50cal", ++entityId, RoW.instance, trackingRange, updateInterval, true);
		EntityRegistry.registerModEntity(BulletShot2.class, "Shot_2", ++entityId, RoW.instance, trackingRange, updateInterval, true);
		EntityRegistry.registerModEntity(net.row.entity.EntityCartRider.class, "cartRider", ++entityId, RoW.instance, trackingRange, updateInterval, true);
		EntityRegistry.registerModEntity(EntityTrackPreview.class, "trackPreview", ++entityId, RoW.instance, trackingRange, updateInterval, true);
		EntityRegistry.registerModEntity(EntityTenderFuel.class, "tenderFuel", ++entityId, RoW.instance, trackingRange, updateInterval, false);
	}

	private void regRecipes(){
		int railType = 0;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "   ", "IWI", "   ", 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "IWI", "BWB", "IWI", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "IWI", "WWW", "IWI", 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "WWW", "IWI", "IWI", 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "I  ", " W ", "  I", 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BIW", "IWI", "WIB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "IWI", "IWI", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "IWI", "BWB", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWB", "BWB", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BII", "IWW", "IWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BIB", "IWW", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BBB", "BWW", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWI", "IWW", "IWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWB", "IWW", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWB", "BWW", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "  I", " BW", "IWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "  I", " BW", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "  B", " BW", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWB", "III", "IWI", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWB", "BIB", "IWI", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "BWB", "BIB", "BWB", 'B', Blocks.iron_block, 'I', Items.iron_ingot, 'W', Blocks.log);
		++railType;

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrack, 1, railType++), "   ", "SRS", "   ", 'S', Blocks.wooden_slab, 'R', new ItemStack(RoWItems.itemTrack, 1, 0));

		GameRegistry.addRecipe(new ItemStack(RoWBlocks.crossingCenter), "   ", "IS ", "   ", 'I', Items.iron_ingot, 'S', Blocks.wooden_slab);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.crossingFull), "   ", "ISS", "   ", 'I', Items.iron_ingot, 'S', Blocks.wooden_slab);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.crossingHalf), "   ", "SS ", "   ", 'S', Blocks.wooden_slab);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.platform, 6), "III", "DDD", "   ", 'I', Items.iron_ingot, 'D', new ItemStack(Items.dye, 1, 7));
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.clockPole), " C ", " I ", " B ", 'I', Items.iron_ingot, 'C', Items.clock, 'B', Blocks.iron_block);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.clockTower), "III", "ICI", "III", 'I', Items.iron_ingot, 'C', Items.clock);
		GameRegistry.addShapedRecipe(new ItemStack(RoWBlocks.clockWall), "CB", 'C', Items.clock, 'B', Blocks.iron_bars);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.lantern, 2), "IGI", "ITI", "IDI", 'I', Items.iron_ingot, 'T', Blocks.torch, 'G', Blocks.glass_pane, 'D', new ItemStack(Items.dye, 1, 1));
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.lampPole, 2), " T ", " I ", " B ", 'I', Items.iron_ingot, 'B', Blocks.iron_block, 'T', Blocks.torch);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.lampWall_a, 2), "III", "IIG", "  T", 'I', Items.iron_ingot, 'G', Blocks.glass_pane, 'T', Blocks.torch);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.lampWall_b, 2), "III", " IG", "I T", 'I', Items.iron_ingot, 'G', Blocks.glass_pane, 'T', Blocks.torch);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.pointer_arrow), " IL", "DI ", "SSS", 'I', Items.iron_ingot, 'S', Blocks.wooden_slab, 'L', Blocks.lever, 'D', new ItemStack(Items.dye, 1, 0));
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.pointer_lamp), " TL", "DI ", "SSS", 'I', Items.iron_ingot, 'S', Blocks.wooden_slab, 'L', Blocks.lever, 'D', new ItemStack(Items.dye, 1, 0), 'T', Blocks.redstone_torch);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.switchMotor), " R ", "DGF", "SSS", 'R', Items.redstone, 'D', new ItemStack(Items.dye, 1, 0), 'G', Blocks.piston, 'F', new ItemStack(Items.dye, 1, 11), 'S', Blocks.wooden_slab);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.bench), "P  ", "PSS", "I I", 'P', Blocks.planks, 'S', Blocks.wooden_slab, 'I', Items.iron_ingot);
		GameRegistry.addRecipe(new ItemStack(RoWBlocks.crate), "   ", " S ", " P ", 'S', Blocks.wooden_slab, 'P', Blocks.planks);

		GameRegistry.addShapedRecipe(new ItemStack(RoWItems.itemKey, 3), " G", "I ", 'G', Items.gold_ingot, 'I', Items.iron_ingot);
		GameRegistry.addShapedRecipe(new ItemStack(RoWItems.itemSyncButton, 5), "E", "I", 'E', Items.emerald, 'I', Items.iron_ingot);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemLoupe), " I ", "IGI", "SI ", 'I', Items.gold_ingot, 'G', Blocks.glass_pane, 'S', Items.stick);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemPryBar), "  F", " D ", "I  ", 'I', Items.iron_ingot, 'F', Items.flint, 'D', new ItemStack(Items.dye, 1, 4));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemGravelWand), "   ", " G ", "R  ", 'G', Blocks.gravel, 'R', Items.blaze_rod);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemBattery, 16), "R R", "IDI", "III", 'I', Items.iron_ingot, 'R', Items.redstone, 'D', new ItemStack(Items.dye, 1, 10));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemHowitzer), "LII", " B ", "CCC", 'I', Items.iron_ingot, 'L', Blocks.lever, 'B', Blocks.iron_block, 'C', new ItemStack(Blocks.stained_hardened_clay, 1, 13));

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitRusEngBoots), " L ", " A ", " D ", 'L', Items.leather, 'A', Items.leather_boots, 'D', new ItemStack(Items.dye, 1, 0));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitRusEngShirt), " L ", "LAL", " D ", 'L', Items.leather, 'A', Items.leather_chestplate, 'D', new ItemStack(Items.dye, 1, 15));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitRusEngCoat), " L ", "LAL", "D 2", 'L', Items.leather, 'A', Items.leather_chestplate, 'D', new ItemStack(Items.dye, 1, 2), '2', new ItemStack(Items.dye, 1, 4));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitRusEngPants), " A ", "LDL", "L2L", 'L', Items.leather, 'A', Items.leather_leggings, 'D', new ItemStack(Items.dye, 1, 2), '2', new ItemStack(Items.dye, 1, 4));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitRusEngCap), " L ", "DA2", "   ", 'L', Items.leather, 'A', Items.leather_helmet, 'D', new ItemStack(Items.dye, 1, 2), '2', new ItemStack(Items.dye, 1, 4));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitEnArmyCap), " L ", "DA2", "   ", 'L', Items.leather, 'A', Items.leather_helmet, 'D', new ItemStack(Items.dye, 1, 11), '2', new ItemStack(Items.dye, 1, 3));
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemSuitBrodie), " D ", "SAS", "   ", 'D', new ItemStack(Items.dye, 1, 8), 'A', Items.iron_helmet, 'S', Items.string);

		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainCabin), " II", "IGD", "III", 'I', Items.iron_ingot, 'G', Blocks.glass_pane, 'D', Items.iron_door);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainEngineWheel), " I ", "III", " I ", 'I', Items.iron_ingot);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainBoiler), "   ", "III", "III", 'I', Items.iron_ingot);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainLight), " I ", "ILI", " G ", 'I', Items.iron_ingot, 'L', Blocks.redstone_lamp, 'G', Blocks.glass_pane);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainFunnelSmall), " I ", " I ", " I ", 'I', Items.iron_ingot);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainFunnelLarge), "III", " I ", " I ", 'I', Items.iron_ingot);
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemTrainCartWheel), " I ", "I I", " I ", 'I', Items.iron_ingot);

		// handcar
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 0), "III", "DID", "WIW", 'I', Items.iron_ingot, 'D', new ItemStack(Items.dye, 1, 11), 'W', RoWItems.itemTrainCartWheel);
		// cher engine
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 3), "  S", "PPB", "WIW", 'S', RoWItems.itemTrainFunnelSmall, 'B', RoWItems.itemTrainBoiler, 'P', Blocks.planks, 'I', Items.iron_ingot, 'W', RoWItems.itemTrainEngineWheel);
		// yer
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 4), "CFL", "ITB", "WWW", 'L', RoWItems.itemTrainLight, 'F', RoWItems.itemTrainFunnelLarge, 'C', RoWItems.itemTrainCabin, 'B', RoWItems.itemTrainBoiler, 'T', Items.cauldron, 'I', Blocks.iron_bars, 'W', RoWItems.itemTrainEngineWheel);
		// yer oil
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 5), "CFL", "TTB", "WWW", 'L', RoWItems.itemTrainLight, 'F', RoWItems.itemTrainFunnelLarge, 'C', RoWItems.itemTrainCabin, 'B', RoWItems.itemTrainBoiler, 'T', Items.cauldron, 'W', RoWItems.itemTrainEngineWheel);
		// Ov
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 7), "CFL", "TBB", "WWW", 'L', RoWItems.itemTrainLight, 'F', RoWItems.itemTrainFunnelLarge, 'C', RoWItems.itemTrainCabin, 'B', RoWItems.itemTrainBoiler, 'T', Items.cauldron, 'W', RoWItems.itemTrainEngineWheel);
		// SSW
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 8), "LCL", "RRR", "WIW", 'L', RoWItems.itemTrainLight, 'C', RoWItems.itemTrainCabin, 'R', Blocks.redstone_block, 'W', RoWItems.itemTrainEngineWheel, 'I', Blocks.iron_block);
		// cher tender
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 2), "   ", "PP ", "WIW", 'P', Blocks.planks, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// cher tub
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 1), "   ", "PPP", "WIW", 'P', Blocks.planks, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// tank
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 9), "III", "III", "WIW", 'I', Items.iron_ingot, 'W', RoWItems.itemTrainCartWheel);
		// tank with brakes
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 10), "III", "CII", "WIW", 'I', Items.iron_ingot, 'W', RoWItems.itemTrainCartWheel, 'C', RoWItems.itemPryBar);
		// flatbed
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 11), "   ", "SSS", "WIW", 'S', Blocks.wooden_slab, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// flatbed long
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 12), "LLL", "SSS", "WIW", 'S', Blocks.wooden_slab, 'L', Blocks.log, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// boxcar
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 13), "PPP", "PPP", "WIW", 'P', Blocks.planks, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// boxcar with beds
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 14), "PPP", "PBP", "WIW", 'P', Blocks.planks, 'B', Items.bed, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// pass
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 15), "   ", "PCP", "WIW", 'P', Blocks.planks, 'C', RoWItems.itemTrainCabin, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
		// Ov tender
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 6), "I I", "ITI", "WIW", 'I', Items.iron_ingot, 'T', Items.cauldron, 'W', RoWItems.itemTrainCartWheel);
		// caboose
		GameRegistry.addRecipe(new ItemStack(RoWItems.itemStock, 1, 16), "GTF", "BXE", "WIW", 'G', Blocks.chest, 'T', Items.cauldron, 'F', Blocks.furnace, 'B', Items.bed, 'X', Blocks.crafting_table, 'E', Blocks.enchanting_table, 'W', RoWItems.itemTrainCartWheel, 'I', Items.iron_ingot);
	}

	public World getWorldFromPacketCtx(MessageContext ctx){
		return ctx.getServerHandler().playerEntity.worldObj;
	}

	public void playSoundFirebox(RoWLocomotiveSteam loco){
	}

	public void playSoundRoll(RoWRollingStock stock){
	}

	public void playSoundSkirr(RoWRollingStock stock){
	}

	public void playSSWMotor(LocoSSW loco){
	}

	public void playCompressor(LocoSSW loco){
	}

	public void setItemsTab(){
	}
}
