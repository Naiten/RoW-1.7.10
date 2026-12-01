package net.row.handlers;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.row.registry.RoWBlocks;
import net.row.registry.RoWConfig;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HandlerLight{
	private ItemStack lanternStack = new ItemStack(RoWBlocks.lantern);
	private Integer[] playerPos = new Integer[]{0, 0, 0};
	Map<String, Integer[]> playersWithActiveLanterns = new HashMap<String, Integer[]>();

	@SubscribeEvent
	public void tickEvent(TickEvent.PlayerTickEvent event){
		if(event.player.worldObj != null){
			if(event.player.worldObj.isRemote){
				if(RoWConfig.enableBeltLantern){
					for(int i = 0; i < 9; i++){
						if(event.player.inventory.mainInventory[i] != null){
							if(event.player.inventory.mainInventory[i].isItemEqual(lanternStack)){
								burnLamp(event.player);
								return;
							}
						}
					}
				}else{
					if(event.player.getCurrentEquippedItem() != null){
						if(event.player.getCurrentEquippedItem().isItemEqual(lanternStack)){
							burnLamp(event.player);
						}else{
							if(playersWithActiveLanterns.containsKey(event.player.getDisplayName())){
								extinguishLamp(event.player);
							}
						}
					}
				}
			}
		}
	}

	private void burnLamp(EntityPlayer player){
		Integer[] prevPlayerPos = playerPos.clone();
		playersWithActiveLanterns.put(player.getDisplayName(), prevPlayerPos);
		playerPos[0] = MathHelper.floor_double(player.posX);
		playerPos[1] = MathHelper.floor_double(player.posY);
		playerPos[2] = MathHelper.floor_double(player.posZ);
		if(!Arrays.equals(playersWithActiveLanterns.get(player.getDisplayName()), playerPos)){
			player.worldObj.setLightValue(EnumSkyBlock.Block, playerPos[0], playerPos[1], playerPos[2], 15);
			player.worldObj.updateLightByType(EnumSkyBlock.Block, prevPlayerPos[0], prevPlayerPos[1], prevPlayerPos[2]);
			player.worldObj.updateLightByType(EnumSkyBlock.Block, playerPos[0], playerPos[1] + 1, playerPos[2]);
			player.worldObj.updateLightByType(EnumSkyBlock.Block, playerPos[0], playerPos[1] - 1, playerPos[2]);
		}
	}

	private void extinguishLamp(EntityPlayer player){
		Integer[] prevPlayerPos = playersWithActiveLanterns.get(player.getDisplayName());
		player.worldObj.setLightValue(EnumSkyBlock.Block, prevPlayerPos[0], prevPlayerPos[1], prevPlayerPos[2], 0);
		for(int i = -2; i < 3; i++){
			for(int j = -2; j < 3; j++){
				for(int k = -2; k < 3; k++){
					player.worldObj.updateLightByType(EnumSkyBlock.Block, prevPlayerPos[0] + i, prevPlayerPos[1] + j, prevPlayerPos[2] + k);
				}
			}
		}
		playerPos = new Integer[]{0, 0, 0};
	}
}
