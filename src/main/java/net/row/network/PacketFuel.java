package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.row.stock.core.RoWRollingStock;

public class PacketFuel implements IMessage{
	private int id;
	private int fuel;

	public PacketFuel(){
	}

	public PacketFuel(int id, int fuel){
		this.id = id;
		this.fuel = fuel;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
		buf.writeInt(fuel);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
		this.fuel = buf.readInt();
	}

	public static class Handler implements IMessageHandler<PacketFuel, IMessage>{
		@Override
		public IMessage onMessage(PacketFuel message, MessageContext ctx){
			Entity entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
			if(entity != null){
				((RoWRollingStock) entity).fuel = message.fuel;
			}
			return null;
		}
	}
}