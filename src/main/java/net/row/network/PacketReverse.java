package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.row.RoW;
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.core.plugin.IRSReverseD3;

public class PacketReverse implements IMessage{
	private int id;
	private byte reverseCode;

	public PacketReverse(){
	}

	public PacketReverse(int id, byte reverseCode){
		this.id = id;
		this.reverseCode = reverseCode;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
		buf.writeByte(reverseCode);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
		this.reverseCode = buf.readByte();
	}

	public static class Handler implements IMessageHandler<PacketReverse, IMessage>{
		@Override
		public IMessage onMessage(PacketReverse message, MessageContext ctx){
			Entity entity;
			if(ctx.side.isServer()){
				entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
			}else{
				entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
			}
			if(entity != null){
				RoWLocomotive loco = ((RoWLocomotive) entity);
				if(loco instanceof IRSReverseD3){
					if(!(loco instanceof IRSRegulatorD5) || ((IRSRegulatorD5) loco).getRegulator() == IRSRegulatorD5.EnumRegulatorP5.STOP){
						IRSReverseD3 lcrP3 = (IRSReverseD3) loco;
						if(message.reverseCode == 1){
							if(lcrP3.getReverse().canGoUp())
								entity.worldObj.playSoundAtEntity(entity, "row:reverser_positional_click", 1F, 1.0F);
							//else
							//entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
							lcrP3.setReverse(lcrP3.getReverse().goUp());
						}else if(message.reverseCode == -1){
							if(lcrP3.getReverse().canGoDown())
								entity.worldObj.playSoundAtEntity(entity, "row:reverser_positional_click", 1F, 1.0F);
							//else
							//entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
							lcrP3.setReverse(lcrP3.getReverse().goDown());
						}
					}else if(((IRSRegulatorD5) loco).getRegulator() != IRSRegulatorD5.EnumRegulatorP5.STOP){
						entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
					}
				}else{
					loco.reversePrev = loco.reverse;
					if(message.reverseCode == 0){
						loco.zeroReverse = true;
					}else if(message.reverseCode == 1){
						if(loco.reverse < +loco.maxReverse){
							++loco.reverse;
							loco.zeroReverse = false;
						}
					}else if(message.reverseCode == -1){
						if(loco.reverse > -loco.maxReverse){
							--loco.reverse;
							loco.zeroReverse = false;
						}
					}
				}
			}
			if(ctx.side.isServer()){
				RoW.network.sendToAll(message);
			}
			return null;
		}
	}
}