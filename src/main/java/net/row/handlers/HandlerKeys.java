package net.row.handlers;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.launchwrapper.Launch;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.network.*;
import net.row.registry.RoWConfig;
import net.row.stock.cart.CartCaboose;
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.RoWLocomotiveSteam;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.plugin.IRSRegulatorA;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.core.plugin.IRSReverseD3;
import org.lwjgl.input.Keyboard;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

// TODO whistle clause to disable overlapping whistling
public class HandlerKeys{
	public static final KeyBinding brake = new KeyBinding("1. Toggle brakes", Keyboard.KEY_B, "key.categories.row");
	public static final KeyBinding reverseUp = new KeyBinding("2.1. Increase the reverse", Keyboard.KEY_R, "key.categories.row");
	public static final KeyBinding reverseDown = new KeyBinding("2.2. Decrease the reverse", Keyboard.KEY_F, "key.categories.row");
	public static final KeyBinding reverseZero = new KeyBinding("2.3. Zero the reverse", Keyboard.KEY_V, "key.categories.row");
	public static final KeyBinding regulatorUp = new KeyBinding("3.1. Increase the regulator", Keyboard.KEY_Y, "key.categories.row");
	public static final KeyBinding regulatorDown = new KeyBinding("3.2. Decrease the regulator", Keyboard.KEY_H, "key.categories.row");
	public static final KeyBinding regulatorZero = new KeyBinding("3.3. Zero the regulator", Keyboard.KEY_N, "key.categories.row");
	public static final KeyBinding stoker = new KeyBinding("4.1. Toggle stoker", Keyboard.KEY_U, "key.categories.row");
	public static final KeyBinding horn = new KeyBinding("4.2. Activate sound signal", Keyboard.KEY_J, "key.categories.row");
	public static final KeyBinding light = new KeyBinding("4.3. Toggle headlights", Keyboard.KEY_M, "key.categories.row");
	public static final KeyBinding workbench = new KeyBinding("5.1. Open workbench", Keyboard.KEY_LBRACKET, "key.categories.row");
	public static final KeyBinding furnace = new KeyBinding("5.2. Open furnace", Keyboard.KEY_RBRACKET, "key.categories.row");
	public static final KeyBinding debug = new KeyBinding("6. Toggle debug options", Keyboard.KEY_F4, "key.categories.row");
	public static final KeyBinding boxes = new KeyBinding("7. Toggle track boxes rendering", Keyboard.KEY_F8, "key.categories.row");

	public static void init(){
		ClientRegistry.registerKeyBinding(reverseUp);
		ClientRegistry.registerKeyBinding(reverseDown);
		ClientRegistry.registerKeyBinding(reverseZero);
		ClientRegistry.registerKeyBinding(regulatorUp);
		ClientRegistry.registerKeyBinding(regulatorDown);
		ClientRegistry.registerKeyBinding(regulatorZero);
		ClientRegistry.registerKeyBinding(brake);
		ClientRegistry.registerKeyBinding(stoker);
		ClientRegistry.registerKeyBinding(horn);
		ClientRegistry.registerKeyBinding(light);
		ClientRegistry.registerKeyBinding(workbench);
		ClientRegistry.registerKeyBinding(furnace);
		ClientRegistry.registerKeyBinding(debug);
		ClientRegistry.registerKeyBinding(boxes);
		String name = Launch.blackboard.get("fml.deobfuscatedEnvironment").equals(true) ? "unpressKey" : "func_74505_d";
		unpressKeyMethod = ReflectionHelper.findMethod(
				KeyBinding.class, null, new String[]{name});
		unpressKeyMethod.setAccessible(true);
	}

	@SubscribeEvent
	public void on(InputEvent.KeyInputEvent e){
		EntityPlayer player = FMLClientHandler.instance().getClientPlayerEntity();
		if(player == null) return;
		if(player.ridingEntity instanceof EntityCartRider){
			RoWRollingStock stock = ((EntityCartRider) player.ridingEntity).parent;
			if(stock != null){
				if(FMLClientHandler.instance().getClient().gameSettings.keyBindSneak.getIsKeyPressed()){
					RoW.network.sendToServer(new PacketDismount(player.ridingEntity.getEntityId()));
					unpressKey(FMLClientHandler.instance().getClient().gameSettings.keyBindSneak);
				}
				if(workbench.isPressed()){
					unpressKey(workbench);
					if(stock instanceof CartCaboose)
						RoW.network.sendToServer(new PacketInventory(stock.getEntityId(), false));
					//if(stock instanceof CartCaboose)
//						player.openGui(RoW.instance, stock.getEntityId(), player.worldObj, 0, -2, 0);

					//RoW.network.sendToServer(new PacketSync(stock.getEntityId(),
					//		(float) stock.posX, (float) stock.posY, (float) stock.posZ, 0F, 0F, 0F, true));
				}
				if(furnace.isPressed()){
					unpressKey(furnace);
					if(stock instanceof CartCaboose)
						RoW.network.sendToServer(new PacketInventory(stock.getEntityId(), true));
					//player.openGui(RoW.instance, stock.getEntityId(), player.worldObj, 0, -1, 0);
				}
				if(light.isPressed()){
					unpressKey(light);
					RoW.network.sendToServer(new PacketLight(stock.getEntityId()));
				}
				if(brake.isPressed()){
					unpressKey(brake);
					if(stock.brakeStage <= 0 || stock.brakeStage >= stock.brakeStageMax)
						RoW.network.sendToServer(new PacketBrake(stock.getEntityId()));
				}
			}
		}
		if(debug.isPressed()){
			RoWConfig.drawDebug = !RoWConfig.drawDebug;
		}
		if(boxes.isPressed()){
			RoWConfig.drawBoxes = !RoWConfig.drawBoxes;
			for(int[] pos : RoW.getTrackManager(player.worldObj).getAllTrackPos()){
				player.worldObj.markBlockForUpdate(pos[0], pos[1], pos[2]);
			}
		}
		unpressKey(workbench);
		unpressKey(furnace);
		unpressKey(light);
		unpressKey(brake);
	}

	@SubscribeEvent
	public void on(TickEvent.PlayerTickEvent e){
		if(e.side.isServer()) return;
		if(e.player.ridingEntity instanceof EntityCartRider && e.player.equals(Minecraft.getMinecraft().thePlayer)){
			RoWRollingStock stock = ((EntityCartRider) e.player.ridingEntity).parent;
			if(stock != null && stock instanceof RoWLocomotive){
				RoWLocomotive loco = (RoWLocomotive) stock;
				if(loco instanceof IRSReverseD3){
					if(reverseUp.isPressed()){
						RoW.network.sendToServer(new PacketReverse(loco.getEntityId(), (byte) 1));
						unpressKey(reverseUp);
					}else if(reverseDown.isPressed()){
						RoW.network.sendToServer(new PacketReverse(loco.getEntityId(), (byte) -1));
						unpressKey(reverseDown);
					}
				}else{
					if(reverseUp.getIsKeyPressed()){
						RoW.network.sendToServer(new PacketReverse(loco.getEntityId(), (byte) 1));
					}else if(reverseDown.getIsKeyPressed()){
						RoW.network.sendToServer(new PacketReverse(loco.getEntityId(), (byte) -1));
					}else if(reverseZero.getIsKeyPressed()){
						RoW.network.sendToServer(new PacketReverse(loco.getEntityId(), (byte) 0));
					}
				}
				if(loco instanceof IRSRegulatorD5){
					if(regulatorUp.isPressed()){
						RoW.network.sendToServer(new PacketRegulator(loco.getEntityId(), (byte) 1));
						unpressKey(regulatorUp);
					}else if(regulatorDown.isPressed()){
						RoW.network.sendToServer(new PacketRegulator(loco.getEntityId(), (byte) -1));
						unpressKey(regulatorDown);
					}
				}
				if(loco instanceof IRSRegulatorA){
					if(regulatorUp.getIsKeyPressed()){
						RoW.network.sendToServer(new PacketRegulator(loco.getEntityId(), (byte) 1));
					}else if(regulatorDown.getIsKeyPressed()){
						RoW.network.sendToServer(new PacketRegulator(loco.getEntityId(), (byte) -1));
					}
				}
				if(loco instanceof IRSRegulatorA && regulatorZero.isPressed() && !((IRSRegulatorA) loco).getIsRegulatorZeroed()){
					RoW.network.sendToServer(new PacketRegulator(loco.getEntityId(), (byte) 0));
				}
				if(horn.isPressed())
					RoW.network.sendToServer(new PacketHorn(loco.getEntityId()));
				if(stoker.isPressed() && loco instanceof RoWLocomotiveSteam)
					RoW.network.sendToServer(new PacketStoker(loco.getEntityId()));
			}
			unpressDiscreteKeys();
		}
	}

	private static Method unpressKeyMethod;

	public static void unpressKey(KeyBinding keyBinding){
		try{
			unpressKeyMethod.invoke(keyBinding);
		}catch(IllegalAccessException | InvocationTargetException e){
			e.printStackTrace();
		}
	}

	public void unpressDiscreteKeys(){
		unpressKey(reverseZero);
		unpressKey(regulatorZero);
		unpressKey(brake);
		unpressKey(stoker);
		unpressKey(horn);
		unpressKey(light);
		unpressKey(debug);
		unpressKey(boxes);
	}
}