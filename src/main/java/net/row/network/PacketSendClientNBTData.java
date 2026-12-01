package net.row.network;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.row.stock.core.RoWRollingStock;

public class PacketSendClientNBTData implements IMessage{
	private int id;
	private NBTTagCompound tagCompound;

	public PacketSendClientNBTData(){
	}

	public PacketSendClientNBTData(int id, NBTTagCompound tagCompound){
		this.id = id;
		this.tagCompound = tagCompound;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
		ByteBufUtils.writeTag(buf, tagCompound);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
		this.tagCompound = ByteBufUtils.readTag(buf);
	}

	public static class Handler implements IMessageHandler<PacketSendClientNBTData, IMessage>{
		@Override
		public IMessage onMessage(PacketSendClientNBTData message, MessageContext ctx){

			if(Minecraft.getMinecraft().theWorld.getEntityByID(message.id) != null){
				Entity e = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
				e.readFromNBT(message.tagCompound);
				if(e instanceof RoWRollingStock){
					((RoWRollingStock)e).updateCoupledStock(true);
				}
			}
			return null;
		}
	}
}