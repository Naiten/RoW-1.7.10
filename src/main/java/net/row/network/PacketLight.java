package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.row.RoW;
import net.row.stock.core.RoWRollingStock;

public class PacketLight implements IMessage{
	private int id;

	public PacketLight(){
	}

	public PacketLight(int id){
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

	public static class Handler implements IMessageHandler<PacketLight, IMessage>{
		@Override
		public IMessage onMessage(PacketLight message, MessageContext ctx){
			Entity entity;
			if(ctx.side.isServer()){
				entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
			}else{
				entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
			}
			if(entity != null){
				((RoWRollingStock) entity).isLightOn = !((RoWRollingStock) entity).isLightOn;
			}
			if(ctx.side.isServer()){
				RoW.network.sendToAll(message);
			}
			return null;
		}
	}
}