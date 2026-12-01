package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.row.RoW;
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.plugin.IRSRegulatorA;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.core.plugin.IRSReverseD3;

public class PacketRegulator implements IMessage{
	private int id;
	private byte regulatorCode;

	public PacketRegulator(){
	}

	public PacketRegulator(int id, byte regulatorCode){
		this.id = id;
		this.regulatorCode = regulatorCode;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
		buf.writeByte(regulatorCode);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
		this.regulatorCode = buf.readByte();
	}

	public static class Handler implements IMessageHandler<PacketRegulator, IMessage>{
		@Override
		public IMessage onMessage(PacketRegulator message, MessageContext ctx){
			Entity entity;
			if(ctx.side.isServer()){
				entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
			}else{
				entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
			}
			if(entity != null){
				RoWLocomotive loco = ((RoWLocomotive) entity);
				if(loco instanceof IRSRegulatorD5){
					IRSRegulatorD5 lcrP5 = (IRSRegulatorD5) loco;
					if(!(loco instanceof IRSReverseD3) || ((IRSReverseD3) loco).getReverse() != IRSReverseD3.EnumReserveP3.NEUTRAL){
						if(message.regulatorCode == 1){
							if(lcrP5.getRegulator().canGoUp())
								entity.worldObj.playSoundAtEntity(entity, "row:regulator_positional_click", 1F, 1.0F);
							//else
							//entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
							lcrP5.setRegulator(lcrP5.getRegulator().goUp());
						}else if(message.regulatorCode == -1){
							if(lcrP5.getRegulator().canGoDown())
								entity.worldObj.playSoundAtEntity(entity, "row:regulator_positional_click", 1F, 1.0F);
							//else
							//entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
							lcrP5.setRegulator(lcrP5.getRegulator().goDown());
						}else if(message.regulatorCode == 0){
							//lcrP5.setRegulator(EnumRegulatorP5.STOP);
						}
					}else{
						entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
					}
				}
				if(loco instanceof IRSRegulatorA){
					IRSRegulatorA lcrA = (IRSRegulatorA) loco;
					if(message.regulatorCode == 1){
						/*if(lcrA.canRegulatorGoUp())
							entity.worldObj.playSoundAtEntity(entity, "row:regulator_positional_click", 1F, 1.0F);
						else
							entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
						*/
						lcrA.regulatorGoUp(1);
					}else if(message.regulatorCode == -1){
						/*if(lcrA.canRegulatorGoDown())
							entity.worldObj.playSoundAtEntity(entity, "row:regulator_positional_click", 1F, 1.0F);
						else
							entity.worldObj.playSoundAtEntity(entity, "row:locked_control", 1F, 1.0F);
						*/
						lcrA.regulatorGoDown(1);
					}else if(message.regulatorCode == 0){
						lcrA.setIsRegulatorZeroed(true);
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