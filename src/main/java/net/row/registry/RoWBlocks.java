package net.row.registry;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.row.RoW;
import net.row.block.*;
import net.row.tileentity.TileEntityClockWall;

public class RoWBlocks{
	public static final BlockPlatform platform = new BlockPlatform();
	public static final BlockBench bench = new BlockBench();
	public static final BlockCrossingCenter crossingCenter = new BlockCrossingCenter();
	public static final BlockCrossingFull crossingFull = new BlockCrossingFull();
	public static final BlockCrossingHalf crossingHalf = new BlockCrossingHalf();

	public static final Block crate = new BlockCrate();
	public static final Block clockPole = new BlockClockPole();
	public static final Block clockTower = new BlockClockTower();
	public static final Block clockWall = new BlockClockWall();
	public static final Block lampPole = new BlockLampPole();
	public static final Block lampWall_a = new BlockLampWall(true);
	public static final Block lampWall_b = new BlockLampWall(false);
	public static final Block lantern = new BlockLantern();
	public static final Block gag = new BlockGag();

	public static final Block trackNormal = new BlockTrackNormal();
	public static final Block trackGag = new BlockGagTrack();
	public static final Block pointer_arrow = new BlockPointer(false);
	public static final Block pointer_lamp = new BlockPointer(true);
	public static final Block switchMotor = new BlockSwitchMotor();

	public static void init(){
		registerBlocks();
		registerTileEntities();
	}

	private static void registerBlocks(){
		GameRegistry.registerBlock(platform.setCreativeTab(RoW.instance.tabRoW), platform.getUnlocalizedName());
		GameRegistry.registerBlock(bench.setCreativeTab(RoW.instance.tabRoW), bench.getUnlocalizedName());
		GameRegistry.registerBlock(crossingCenter.setCreativeTab(RoW.instance.tabRoW), crossingCenter.getUnlocalizedName());
		GameRegistry.registerBlock(crossingFull.setCreativeTab(RoW.instance.tabRoW), crossingFull.getUnlocalizedName());
		GameRegistry.registerBlock(crossingHalf.setCreativeTab(RoW.instance.tabRoW), crossingHalf.getUnlocalizedName());
		GameRegistry.registerBlock(switchMotor.setCreativeTab(RoW.instance.tabRoW), switchMotor.getUnlocalizedName());

		GameRegistry.registerBlock(crate.setCreativeTab(RoW.instance.tabRoW), crate.getUnlocalizedName());
		GameRegistry.registerBlock(clockPole.setCreativeTab(RoW.instance.tabRoW), clockPole.getUnlocalizedName());
		GameRegistry.registerBlock(clockTower.setCreativeTab(RoW.instance.tabRoW), clockTower.getUnlocalizedName());
		GameRegistry.registerBlock(clockWall.setCreativeTab(RoW.instance.tabRoW), clockWall.getUnlocalizedName());
		GameRegistry.registerBlock(lampPole.setCreativeTab(RoW.instance.tabRoW), lampPole.getUnlocalizedName());
		GameRegistry.registerBlock(lampWall_a.setCreativeTab(RoW.instance.tabRoW), lampWall_a.getUnlocalizedName());
		GameRegistry.registerBlock(lampWall_b.setCreativeTab(RoW.instance.tabRoW), lampWall_b.getUnlocalizedName());
		GameRegistry.registerBlock(lantern.setCreativeTab(RoW.instance.tabRoW), lantern.getUnlocalizedName());
		GameRegistry.registerBlock(gag, gag.getUnlocalizedName());

		GameRegistry.registerBlock(trackNormal, trackNormal.getUnlocalizedName());
		GameRegistry.registerBlock(trackGag, trackGag.getUnlocalizedName());
		GameRegistry.registerBlock(pointer_arrow.setCreativeTab(RoW.instance.tabRoW), pointer_arrow.getUnlocalizedName());
		GameRegistry.registerBlock(pointer_lamp.setCreativeTab(RoW.instance.tabRoW), pointer_lamp.getUnlocalizedName());
	}

	private static void registerTileEntities(){
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityClockPole.class, "row.tileEntityClockPole");
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityClockTower.class, "row.tileEntityClockTower");
		GameRegistry.registerTileEntity(TileEntityClockWall.class, "row.tileEntityClockWall");
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityLampPole.class, "row.tileEntityLampPole");
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityLampWall.class, "row.tileEntityLampWall");
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityCrate.class, "row.tileEntityCrate");
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityPointer.class, "row.tileEntityPointer");
		GameRegistry.registerTileEntity(net.row.tileentity.TileEntityTrackNormal.class, "row.tileEntityRailNormal");
	}
}
