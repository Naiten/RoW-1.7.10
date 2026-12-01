package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.row.entity.EntityCartRider;
import net.row.helpers.UtilSync;
import net.row.stock.core.RoWRollingStock;

public class PacketDismount implements IMessage{
	private int id;

	public PacketDismount(){
	}

	public PacketDismount(int id){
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

	public static class Handler implements IMessageHandler<PacketDismount, IMessage>{
		@Override
		public IMessage onMessage(PacketDismount message, MessageContext ctx){
			if(ctx.side.isServer()){
				Entity entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
				if(entity != null && entity instanceof EntityCartRider){
					EntityCartRider seat = (EntityCartRider) entity;
					RoWRollingStock stock = seat.parent;
					EntityPlayer player = (EntityPlayer) seat.riddenByEntity;
					if(player == null || stock == null || !stock.canDismount()) return null;
					float transverse = seat.riderPos.getRelX();
					if(transverse <= -stock.dismountLimit)
						seat.setPosition(stock.dismountPosRight.getX(), stock.dismountPosRight.getY(), stock.dismountPosRight.getZ());
					else if(transverse >= stock.dismountLimit)
						seat.setPosition(stock.dismountPosLeft.getX(), stock.dismountPosLeft.getY(), stock.dismountPosLeft.getZ());
					else
						return null;
					player.mountEntity(null);
					player.dismountEntity(seat);
					UtilSync.sync(player);
					for(int i = 0; i < ctx.getServerHandler().playerEntity.worldObj.loadedEntityList.size(); ++i){
						Entity e = (Entity) ctx.getServerHandler().playerEntity.worldObj.loadedEntityList.get(i);
						if(e instanceof RoWRollingStock)
							UtilSync.sync(e);
					}
				}
			}
			return null;
		}
	}
}