package net.row.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public class PacketSync implements IMessage{
	private int id;
	private float x;
	private float y;
	private float z;
	private float mx;
	private float my;
	private float mz;
	private boolean forceSync;

	public PacketSync(){
	}

	public PacketSync(int id, float x, float y, float z, float mx, float my, float mz, boolean force){
		this.id = id;
		this.x = x;
		this.y = y;
		this.z = z;
		this.mx = mx;
		this.my = my;
		this.mz = mz;
		this.forceSync = force;
	}

	@Override
	public void toBytes(ByteBuf buf){
		buf.writeInt(id);
		buf.writeFloat(x);
		buf.writeFloat(y);
		buf.writeFloat(z);
		buf.writeFloat(mx);
		buf.writeFloat(my);
		buf.writeFloat(mz);
		buf.writeBoolean(forceSync);
	}

	@Override
	public void fromBytes(ByteBuf buf){
		this.id = buf.readInt();
		this.x = buf.readFloat();
		this.y = buf.readFloat();
		this.z = buf.readFloat();
		this.mx = buf.readFloat();
		this.my = buf.readFloat();
		this.mz = buf.readFloat();
		this.forceSync = buf.readBoolean();
	}

	public static class Handler implements IMessageHandler<PacketSync, IMessage>{
		float dx, dy, dz, dmx, dmy, dmz;
		final float errorSQPos = 4F;
		final float errorSQMotion = 3F;

		@Override
		public IMessage onMessage(PacketSync message, MessageContext ctx){
			/*if(ctx.side.isServer()){
				World world = ctx.getServerHandler().playerEntity.worldObj;
				Entity entity = world.getEntityByID(message.id);
				if(entity != null && entity instanceof RoWRollingStock){
					entity.motionX = 0F;
					entity.motionY = 0F;
					entity.motionZ = 0F;
					((RoWRollingStock) entity).projectedSpeed = 0F;
					UtilSync.sync(entity);
					return null;
				}
			}*/
			if(ctx.side.isClient() && Minecraft.getMinecraft().theWorld != null){
				Entity entity = Minecraft.getMinecraft().theWorld.getEntityByID(message.id);
				if(entity != null){
					dx = (float) (message.x - entity.posX);
					dy = (float) (message.y - entity.posY);
					dz = (float) (message.z - entity.posZ);
					dmx = (float) (message.mx - entity.motionX);
					dmy = (float) (message.my - entity.motionY);
					dmz = (float) (message.mz - entity.motionZ);
					if(message.forceSync){
						doSync(entity, dx, dy, dz, dmx, dmy, dmz, 0.25F, 0.8F);
						return null;
					}
					if(dx*dx + dy*dy + dz*dz > errorSQPos || dmx*dmx + dmy*dmy + dmz*dmz > errorSQMotion){
						doSync(entity, dx, dy, dz, dmx, dmy, dmz, 0.25F, 0.8F);
						return null;
					}
				}
			}
			return null;
		}
	}

	public static void doSync(Entity entity, float dx, float dy, float dz, float dmx, float dmy, float dmz, float p, float pm){
		//entity.setPosition(entity.posX + p*dx, entity.posY + p*dy, entity.posZ + p*dz);
		//entity.setVelocity(entity.motionX + pm*dmx, entity.motionY + pm*dmy, entity.motionZ + pm*dmz);
		entity.setPositionAndRotation2(entity.posX + p*dx, entity.posY + p*dy, entity.posZ + p*dz, entity.rotationYaw, entity.rotationPitch, 0);
		entity.setVelocity(entity.motionX + pm*dmx, entity.motionY + pm*dmy, entity.motionZ + pm*dmz);
	}
}