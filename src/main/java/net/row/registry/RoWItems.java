package net.row.registry;

import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.row.RoW;
import net.row.item.*;

import java.util.ArrayList;
import java.util.List;

public class RoWItems{
	//public static final Item itemKnob = new Item().setUnlocalizedName("row.knob").setTextureName("row:knob");
	public static final Item itemPryBar = new ItemPrybar();
	public static final Item itemStock = new ItemRollingStock();
	public static final Item itemTrack = new ItemTrack();
	public static final Item itemSwitchmotor = new ItemSwitchmotor();
	public static final Item itemSuitRusEngBoots = new ItemRoWArmour(3, "rus_eng_boots").setUnlocalizedName("row.suit.rus_eng.boots").setTextureName("row:rus_eng_boots");
	public static final Item itemSuitRusEngPants = new ItemRoWArmour(2, "rus_eng_pants").setUnlocalizedName("row.suit.rus_eng.pants").setTextureName("row:rus_eng_pants");
	public static final Item itemSuitRusEngShirt = new ItemRoWArmour(1, "rus_eng_shirt").setUnlocalizedName("row.suit.rus_eng.shirt").setTextureName("row:rus_eng_shirt");
	public static final Item itemSuitRusEngCoat = new ItemRoWArmour(4, "rus_eng_coat").setUnlocalizedName("row.suit.rus_eng.coat").setTextureName("row:rus_eng_coat");
	public static final Item itemSuitRusEngCap = new ItemRoWArmour(0, "rus_eng_cap").setUnlocalizedName("row.suit.rus_eng.cap").setTextureName("row:rus_eng_cap");
	public static final Item itemSuitEnArmyCap = new ItemRoWArmour(0, "cap_en_arm").setUnlocalizedName("row.suit.en_army.cap").setTextureName("row:en_army_cap");
	public static final Item itemSuitBrodie = new ItemRoWArmour(0, "cap_brodie").setUnlocalizedName("row.suit.brodie").setTextureName("row:en_brodie");

	public static final Item itemHowitzer = new ItemHowitzer();
	public static final Item itemMachinegun50cal = new ItemMachinegun50cal();
	public static final Item itemLoupe = new ItemLoupe();
	public static final Item itemBattery = new ItemBattery();
	public static final Item itemKey = new ItemKey();
	public static final Item itemGravelWand = new ItemWandBallast();
	public static final Item itemTrackWand = new ItemWandTrackFixer();
	public static final Item itemFreightWand = new Item(){
		@Override
		@SideOnly(Side.CLIENT)
		public void addInformation(ItemStack itemStack, EntityPlayer entityPlayer, List list, boolean flag){
			list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.wand_freight"));
		}
	}.setUnlocalizedName("row.freightWand").setTextureName("row:wand_freight");
	public static final Item itemKillButton = new ItemButtonKill();
	public static final Item itemSyncButton = new ItemButtonSync();
	public static final Item itemStopButton = new ItemButtonStop();
	public static final Item itemTrainCabin = new Item().setUnlocalizedName("row.traincabin").setTextureName("row:train_cabin");
	public static final Item itemTrainEngineWheel = new Item().setUnlocalizedName("row.enginewheel").setTextureName("row:train_engine_wheel");
	public static final Item itemTrainBoiler = new Item().setUnlocalizedName("row.boiler").setTextureName("row:train_boiler");
	public static final Item itemTrainLight = new Item().setUnlocalizedName("row.light").setTextureName("row:train_light");
	public static final Item itemTrainFunnelLarge = new Item().setUnlocalizedName("row.funnellarge").setTextureName("row:train_funnel_large");
	public static final Item itemTrainFunnelSmall = new Item().setUnlocalizedName("row.funnelsmall").setTextureName("row:train_funnel_small");
	public static final Item itemTrainCartWheel = new Item().setUnlocalizedName("row.cartwheel").setTextureName("row:train_cart_wheel");

	//public static final Item rifleMosin = new ItemMosin();

	public static void init(){
		regItem(itemHowitzer);
		regItem(itemMachinegun50cal);
		regItem(itemPryBar);
		regItem(itemTrack);
		regItem(itemSwitchmotor);
		regItem(itemStock);
		regItem(itemSuitRusEngBoots);
		regItem(itemSuitRusEngPants);
		regItem(itemSuitRusEngShirt);
		regItem(itemSuitRusEngCoat);
		regItem(itemSuitRusEngCap);
		regItem(itemSuitEnArmyCap);
		regItem(itemSuitBrodie);
		regItem(itemLoupe);
		regItem(itemBattery);
		regItem(itemKey);
		regItem(itemGravelWand);
		regItem(itemTrackWand);
		regItem(itemFreightWand);
		regItem(itemKillButton);
		regItem(itemSyncButton);
		regItem(itemStopButton);
		regItem(itemTrainCabin);
		regItem(itemTrainEngineWheel);
		regItem(itemTrainBoiler);
		regItem(itemTrainLight);
		regItem(itemTrainFunnelLarge);
		regItem(itemTrainFunnelSmall);
		regItem(itemTrainCartWheel);
	}

	static void regItem(Item i){
		GameRegistry.registerItem(i, i.getUnlocalizedName());
	}
}
