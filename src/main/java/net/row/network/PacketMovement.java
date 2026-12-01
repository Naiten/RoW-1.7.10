package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.entity.GunHowitzerLight;
import net.row.entity.GunMachinegun50cal;

public class PacketMovement implements IMessage{
	private int id;
	private float relX;
	private float relZ;

	public PacketMovement(){
	}

	public PacketMovement(int id, float relX, float relZ){
		this.id = id;
		this.relX = relX;
		this.relZ = relZ;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
		buf.writeFloat(relX);
		buf.writeFloat(relZ);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
		this.relX = buf.readFloat();
		this.relZ = buf.readFloat();
	}

	public static class Handler implements IMessageHandler<PacketMovement, IMessage>{
		@Override
		public IMessage onMessage(PacketMovement message, MessageContext ctx){
			Entity entity;
			if(ctx.side.isServer()){
				entity = ctx.getServerHandler().playerEntity.worldObj.getEntityByID(message.id);
			}else{
				entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
			}
			if(entity != null){
				if(entity instanceof EntityCartRider){
					if(entity.riddenByEntity != null){
						((EntityCartRider) entity).riderPos.setRelX(message.relX);
						((EntityCartRider) entity).riderPos.setRelZ(message.relZ);
					}
				}else if(entity instanceof GunHowitzerLight || entity instanceof GunMachinegun50cal){
					if(entity.riddenByEntity instanceof EntityLivingBase){
						entity.riddenByEntity.rotationYaw += message.relX - entity.rotationYaw;
						entity.rotationYaw = message.relX;
						entity.rotationPitch = message.relZ;
					}
				}
				if(ctx.side.isServer()){
					RoW.network.sendToAll(message);
				}
			}
			return null;
		}
	}
}