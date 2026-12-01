package net.row.stock.cart;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.helpers.RotativePoint;
import net.row.registry.RoWConfig;
import net.row.stock.core.RoWRollingStock;

public class CartCherepanovTub extends RoWRollingStock implements IInventory{
	private ItemStack[] tubItems = new ItemStack[16];

	public CartCherepanovTub(World par1World){
		super(par1World);
		this.setSize(32F/16F, 32F/16F);
		this.bareMass = 5F;
		this.C_drag = 5F;
		this.R_const = 3F;
		this.C_stiction = 178F;
		this.frontCouplerShift = 30F/16;
		this.rearCouplerShift = 30F/16;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.couplerFrontType = CouplerType.CHER;
		this.couplerRearType = CouplerType.CHER;
	}

	@Override
	public void setDead(){
		super.setDead();
		if(worldObj.isRemote) return;
		for(int i = 0; i < getSizeInventory(); ++i){
			ItemStack itemstack = getStackInSlot(i);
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
	public boolean canBeRidden(){
		return false;
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		super.interactFirst(player);
		player.openGui(RoW.instance, getEntityId(), player.worldObj, 0, 0, 0);
		return false;
	}

	@Override
	public int getSizeInventory(){
		return 16;
	}

	@Override
	public ItemStack getStackInSlot(int par1){
		return this.tubItems[par1];
	}

	public ItemStack decrStackSize(int par1, int par2){
		if(this.tubItems[par1] != null){
			ItemStack itemstack;
			if(this.tubItems[par1].stackSize <= par2){
				itemstack = this.tubItems[par1];
				this.tubItems[par1] = null;
				return itemstack;
			}else{
				itemstack = this.tubItems[par1].splitStack(par2);

				if(this.tubItems[par1].stackSize == 0){
					this.tubItems[par1] = null;
				}

				return itemstack;
			}
		}else{
			return null;
		}
	}

	@Override
	public ItemStack getStackInSlotOnClosing(int i){
		return this.tubItems[i];
	}

	@Override
	public void setInventorySlotContents(int par1, ItemStack par2ItemStack){
		this.tubItems[par1] = par2ItemStack;
		if(par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()){
			par2ItemStack.stackSize = this.getInventoryStackLimit();
		}
	}

	@Override
	public int getInventoryStackLimit(){
		return 64;
	}

	@Override
	public void markDirty(){
		if(this.tubItems != null && RoWConfig.applyInventoryGravity){
			for(byte i = 0; i < 4; i++){
				if(this.tubItems[i] != null && this.tubItems[i + 4] == null){
					this.tubItems[i + 4] = this.tubItems[i];
					this.tubItems[i] = null;
				}
				if(this.tubItems[i + 8] != null && this.tubItems[i + 12] == null){
					this.tubItems[i + 12] = this.tubItems[i + 8];
					this.tubItems[i + 8] = null;
				}
			}
		}
	}

	@Override
	public boolean isUseableByPlayer(EntityPlayer par1EntityPlayer){
		return !this.isDead && par1EntityPlayer.getDistanceToEntity(this) <= 8.0D;
	}

	@Override
	public boolean isItemValidForSlot(int par1, ItemStack itemStack){
		return false;
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound tag){
		super.readEntityFromNBT(tag);
		this.workingMass = tag.getFloat("cartMass");
		NBTTagList nbttaglist = tag.getTagList("Items", 10);
		this.tubItems = new ItemStack[this.getSizeInventory()];
		for(int i = 0; i < nbttaglist.tagCount(); ++i){
			NBTTagCompound nbttagcompound1 = nbttaglist.getCompoundTagAt(i);
			int j = nbttagcompound1.getByte("Slot") & 255;
			if(j >= 0 && j < this.tubItems.length){
				this.tubItems[j] = ItemStack.loadItemStackFromNBT(nbttagcompound1);
			}
		}
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
		super.writeEntityToNBT(tag);
		tag.setFloat("cartMass", this.workingMass);
		NBTTagList nbttaglist = new NBTTagList();
		for(int i = 0; i < this.tubItems.length; ++i){
			if(this.tubItems[i] != null){
				NBTTagCompound nbttagcompound1 = new NBTTagCompound();
				nbttagcompound1.setByte("Slot", (byte) i);
				this.tubItems[i].writeToNBT(nbttagcompound1);
				nbttaglist.appendTag(nbttagcompound1);
			}
		}
		tag.setTag("Items", nbttaglist);
	}

	@Override
	public String getInventoryName(){
		return "Tub";
	}

	@Override
	public boolean hasCustomInventoryName(){
		return false;
	}

	@Override
	public void openInventory(){
	}

	@Override
	public void closeInventory(){
		this.workingMass = 5F;
		for(byte i = 0; i < tubItems.length; ++i){
			this.workingMass += (tubItems[i] != null ? tubItems[i].stackSize/getInventoryStackLimit()/4F : 0);
		}
	}

	@Override
	public void handleMass(){
	}
}
