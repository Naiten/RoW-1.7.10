package net.row.handlers;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import net.row.RoW;

public class HandlerTrack{

	public HandlerTrack(){
	}

	@SubscribeEvent
	public void on(PlayerEvent.PlayerRespawnEvent e){
		if(!e.player.worldObj.isRemote)
			RoW.getTrackManager(e.player.worldObj).sendTracksetToClients(e.player.worldObj);
	}

	@SubscribeEvent
	public void on(PlayerEvent.PlayerChangedDimensionEvent e){
		if(!e.player.worldObj.isRemote)
			RoW.getTrackManager(e.player.worldObj).sendTracksetToClients(e.player.worldObj);
	}

	@SubscribeEvent
	public void on(PlayerEvent.PlayerLoggedInEvent e){
		if(!e.player.worldObj.isRemote)
			RoW.getTrackManager(e.player.worldObj).sendTracksetToClients(e.player.worldObj);
	}
}
