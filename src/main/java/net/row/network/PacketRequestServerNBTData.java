package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.row.RoW;

public class PacketRequestServerNBTData implements IMessage{
	private int id;

	public PacketRequestServerNBTData(){
	}

	public PacketRequestServerNBTData(int id){
		this.id = id;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
	}

	public static class Handler implements IMessageHandler<PacketRequestServerNBTData, IMessage>{
		@Override
		public IMessage onMessage(PacketRequestServerNBTData message, MessageContext ctx){
			Entity entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
			if(entity != null){
				NBTTagCompound nbttagcompound = new NBTTagCompound();
				entity.writeToNBT(nbttagcompound);
				RoW.network.sendToAll(new PacketSendClientNBTData(message.id, nbttagcompound));
			}
			return null;
		}
	}
}