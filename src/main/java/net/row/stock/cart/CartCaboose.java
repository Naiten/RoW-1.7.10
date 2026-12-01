package net.row.stock.cart;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.row.helpers.RotativePoint;
import net.row.renderer.particle.ParticleSmokePuff;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.object.RSInventoryFurnace;
import net.row.stock.core.plugin.IRSFurnace;

import java.util.Random;

public class CartCaboose extends RoWRollingStock implements IRSFurnace{
	private final RotativePoint furnaceFlamePos;
	private final RotativePoint furnaceSmokePos;
	public RSInventoryFurnace furnace;

	public CartCaboose(World par1World){
		super(par1World);
		this.setSize(46F/16F, 60F/16F);
		//this.hasBrake = true;
		this.bareMass = 5F;
		this.riderPos = new RotativePoint(this, 0, 28F/16F, 0);
		this.frontCouplerShift = 60F/16;
		this.rearCouplerShift = 60F/16;
		this.furnaceFlamePos = new RotativePoint(this, 8F/16, 30F/16, 24F/16);
		this.furnaceSmokePos = new RotativePoint(this, 19F/16, 75F/16, 27F/16);
		this.dismountPosRight = new RotativePoint(this, -32F/16F, 16F/16, 0F);
		this.dismountPosLeft = new RotativePoint(this, +32F/16F, 16F/16, 0F);
		this.walkableMinX = -8F/16F;
		this.walkableMinZ = -28F/16F;
		this.walkableMaxX = 8F/16F;
		this.walkableMaxZ = 28F/16F;
		this.wheelRadius = new float[]{0.75F};
		this.wheelAngle = new float[]{0};
		this.furnace = new RSInventoryFurnace(this);
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}

	@Override
	public void setDead(){
		super.setDead();
		if(worldObj.isRemote) return;
		for(int i = 0; i < furnace.getSizeInventory(); ++i){
			ItemStack itemstack = furnace.getStackInSlot(i);
			if(itemstack != null){
				while(itemstack.stackSize > 0){
					int amount = rand.nextInt(21) + 10;
					if(amount > itemstack.stackSize)
						amount = itemstack.stackSize;
					itemstack.stackSize -= amount;
					EntityItem entityitem = new EntityItem(worldObj,
							posX + rand.nextFloat()*0.8F + 0.1F,
							posY + rand.nextFloat()*0.8F + 0.1F,
							posZ + rand.nextFloat()*0.8F + 0.1F,
							new ItemStack(itemstack.getItem(), amount, itemstack.getItemDamage()));
					float motion = 0.05F;
					entityitem.motionX = rand.nextGaussian()*motion;
					entityitem.motionY = rand.nextGaussian()*motion + 0.2F;
					entityitem.motionZ = rand.nextGaussian()*motion;
					if(itemstack.hasTagCompound()){
						entityitem.getEntityItem().setTagCompound((NBTTagCompound) itemstack.getTagCompound().copy());
					}
					worldObj.spawnEntityInWorld(entityitem);
				}
			}
		}
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		/*if(!worldObj.isRemote){
			if(player.ridingEntity != null && player.ridingEntity == seat){
				player.openGui(RoW.instance, getEntityId(), player.worldObj, 0, -1, 0);
				return sendUpdateToClient();
			}else{
				if(player.isSneaking()){
					player.openGui(RoW.instance, getEntityId(), player.worldObj, 0, -2, 0);
					return sendUpdateToClient();
				}
			}
		}*/
		return super.interactFirst(player);
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		furnace.updateFurnace();
		if(worldObj.isRemote)
			spawnFurnaceParticles();
	}

	@SideOnly(Side.CLIENT)
	public void spawnFurnaceParticles(){
		Random random = new Random();
		if(furnace.isFurnaceBurning()){
			for(byte u = 0; u < 3; u++){
				ParticleSmokePuff fx = new ParticleSmokePuff(worldObj,
						furnaceSmokePos.getX(),
						furnaceSmokePos.getY() + random.nextFloat()*6.0F/16,
						furnaceSmokePos.getZ(), 0, 0, 0, 0.5F, 1.5F);
				FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
			}
			if(random.nextFloat() < 0.05F)
				worldObj.spawnParticle("flame",
						furnaceFlamePos.getX(),
						furnaceFlamePos.getY() + random.nextFloat()*6F/16,
						furnaceFlamePos.getZ() + random.nextFloat()*0.6F - 0.3F,
						motionX, motionY, motionZ);
		}
	}

	@Override
	public void updateRotatives(){
		super.updateRotatives();
		furnaceSmokePos.onUpdate();
		furnaceFlamePos.onUpdate();
	}

	public boolean canMount(){
		return true;
	}

	@Override
	public void readFromNBT(NBTTagCompound tag){
		super.readFromNBT(tag);
		furnace.readFromNBT(tag);
	}

	@Override
	public void writeToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
		furnace.writeToNBT(tag);
	}

	@Override
	public RSInventoryFurnace getFurnace(){
		return furnace;
	}
}
