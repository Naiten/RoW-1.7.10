package net.row.helpers;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.row.RoW;
import net.row.network.PacketRequestServerNBTData;
import net.row.network.PacketSendClientNBTData;

public class UtilSync{

	public static void sync(Entity entity){
		if(entity.worldObj.isRemote)
			request(entity);
		else
			send(entity);
	}

	private static void send(Entity entity){
		NBTTagCompound tag = new NBTTagCompound();
		entity.writeToNBT(tag);
		RoW.network.sendToAll(new PacketSendClientNBTData(entity.getEntityId(), tag));
	}

	private static void request(Entity entity){
		RoW.network.sendToAll(new PacketRequestServerNBTData(entity.getEntityId()));
	}
}
