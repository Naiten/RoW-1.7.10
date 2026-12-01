package net.row.entity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.network.PacketRequestServerNBTData;
import net.row.registry.RoWItems;

public class EntityTrackPreview extends Entity{
	public boolean needsFirstUpdate;
	public int trackId;

	public EntityTrackPreview(World world){
		super(world);
		setSize(1F, 12F/16);
		entityCollisionReduction = 1F;
		ignoreFrustumCheck = true;
		needsFirstUpdate = true;
	}

	@Override
	protected void entityInit(){
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		if(!worldObj.isRemote){
			ItemStack item = player.inventory.getCurrentItem();
			if(item != null && item.stackSize > 0
					&& item.getItem() == RoWItems.itemPryBar){
				//&& (item.getItem() == RoWItems.itemPryBar || item.getItem() == RoWItems.itemTrack))
				setDead();
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean attackEntityFrom(DamageSource source, float value){
		/*if(!this.worldObj.isRemote){
			if(source.getEntity() instanceof EntityPlayer){
				ItemStack item = ((EntityPlayer) source.getEntity()).inventory.getCurrentItem();
				if(item != null && item.stackSize > 0
						&& (item.getItem() == RoWItems.itemPryBar || item.getItem() == RoWItems.itemTrack)){
					setDead();
					return true;
				}
			}
		}*/
		return false;
	}

	@Override
	public void onUpdate(){
		if(needsFirstUpdate){
			needsFirstUpdate = false;
			if(worldObj.isRemote){
				RoW.network.sendToServer(new PacketRequestServerNBTData(getEntityId()));
			}
		}
	}

	@Override
	public void onEntityUpdate(){
	}

	@Override
	public void moveEntity(double mx, double my, double mz){
	}

	@Override
	public boolean canBeCollidedWith(){
		return true;
	}

	/** Iterate through blocks in collision box and call block.onEntityCollidedWithBlock **/
	@Override
	protected void func_145775_I(){
		//super.func_145775_I();
	}

	/** Iterate through blocks in collision box and push entity out **/
	@Override
	protected boolean func_145771_j(double x, double y, double z){
		return false; //return super.func_145771_j(x, y, z);
	}

	@Override
	public AxisAlignedBB getBoundingBox(){
		return boundingBox;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public boolean isInRangeToRenderDist(double rangeSq){
		return rangeSq < 512*512;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void setPositionAndRotation2(double x, double y, double z, float yaw, float pitch, int someInt){
	}

	@Override
	public void readFromNBT(NBTTagCompound tag){
		super.readFromNBT(tag);
		readEntityFromNBT(tag);
	}

	@Override
	public void writeToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
		writeEntityToNBT(tag);
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound tag){
		trackId = tag.getInteger("trackId");
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
		tag.setInteger("trackId", trackId);
	}
}