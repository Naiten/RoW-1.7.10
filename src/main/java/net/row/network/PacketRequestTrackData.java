package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.row.RoW;

public class PacketRequestTrackData implements IMessage{

	public PacketRequestTrackData(){
	}

	@Override
	public void toBytes(ByteBuf buf){
	}

	@Override
	public void fromBytes(ByteBuf buf){
	}

	public static class Handler implements IMessageHandler<PacketRequestTrackData, IMessage>{
		@Override
		public IMessage onMessage(PacketRequestTrackData message, MessageContext ctx){
			if(ctx.side.isServer())
				if(RoW.getTrackManager(RoW.proxy.getWorldFromPacketCtx(ctx)) != null)
					RoW.getTrackManager(RoW.proxy.getWorldFromPacketCtx(ctx)).sendTracksetToClients(RoW.proxy.getWorldFromPacketCtx(ctx));
			return null;
		}
	}
}