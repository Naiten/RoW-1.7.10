package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.row.RoW;
import net.row.stock.core.RoWRollingStock;

public class PacketBrake implements IMessage{
	private int id;

	public PacketBrake(){
	}

	public PacketBrake(int id){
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

	public static class Handler implements IMessageHandler<PacketBrake, IMessage>{
		@Override
		public IMessage onMessage(PacketBrake message, MessageContext ctx){
			Entity entity;
			if(ctx.side.isServer()){
				entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
			}else{
				entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
			}
			if(entity != null){
				RoWRollingStock stock = (RoWRollingStock) entity;
				if(stock.hasBrake){
					if(!stock.isBrakeOn){
						entity.worldObj.playSoundAtEntity(entity, "row:brake_pneumatic_apply", 2F, 1.0F);
					}else{
						entity.worldObj.playSoundAtEntity(entity, "row:brake_pneumatic_release", 2F, 1.0F);
					}
					stock.isBrakeOn = !stock.isBrakeOn;
				}
			}
			if(ctx.side.isServer()){
				RoW.network.sendToAll(message);
			}
			return null;
		}
	}
}