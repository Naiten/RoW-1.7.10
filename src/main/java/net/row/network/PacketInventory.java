package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.row.RoW;
import net.row.stock.cart.CartCaboose;

public class PacketInventory implements IMessage{
	private int entityId;
	private boolean b;

	public PacketInventory(){
	}

	public PacketInventory(int id, boolean flag){
		this.entityId = id;
		this.b = flag;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(entityId);
		buf.writeBoolean(b);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		entityId = buf.readInt();
		b = buf.readBoolean();
	}

	public static class Handler implements IMessageHandler<PacketInventory, IMessage>{
		@Override
		public IMessage onMessage(PacketInventory message, MessageContext ctx){
			if(ctx.side.isServer()){
				Entity entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.entityId);
				if(entity != null && entity instanceof CartCaboose){
					EntityPlayer player = ctx.getServerHandler().playerEntity;
					if(message.b)
						player.openGui(RoW.instance, entity.getEntityId(), player.worldObj, 0, -1, 0); // furnace
					else
						player.openGui(RoW.instance, entity.getEntityId(), player.worldObj, 0, -2, 0); // bench
				}
			}
			return null;
		}
	}
}