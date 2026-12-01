package net.row.stock.cart;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.helpers.RotativePoint;
import net.row.item.ItemKey;
import net.row.registry.RoWConfig;
import net.row.registry.RoWItems;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.object.RSDoor;

public class CartNTV extends RoWRollingStock implements IInventory{
	private ItemStack[] items;
	public RSDoor RSDoor;
	public byte doorTime;

	public CartNTV(World par1World){
		super(par1World);
		this.setSize(46F/16F, 60F/16F);
		this.bareMass = 6.961F;
		this.workingMass = bareMass;
		//this.hasBrake = true;
		this.riderPos = new RotativePoint(this, 14/16F, 28F/16F, 0);
		this.frontCouplerShift = 63F/16;
		this.rearCouplerShift = 63F/16;
		this.walkableMinX = -16F/16F;
		this.walkableMaxX = +16F/16F;
		this.walkableMinZ = -9F/16F;
		this.walkableMaxZ = +9F/16F;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{60F/16F};
		this.items = new ItemStack[96];
		this.doorTime = 30;
		this.RSDoor = new RSDoor(doorTime);
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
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
	public boolean interactFirst(EntityPlayer player){
		if(!worldObj.isRemote){
			ItemStack stack = player.getCurrentEquippedItem();
			if(stack != null){
				if(stack.getItem() instanceof ItemKey && stack.stackSize > 0)
					if(RSDoor.tryTrigger()){
						return sendUpdateToClient();
					}
				if(stack.getItem().equals(RoWItems.itemFreightWand) && modified == 0 && player.capabilities.isCreativeMode){
					for(int i = 0; i < getSizeInventory(); ++i){
						setInventorySlotContents(i, new ItemStack(Blocks.cobblestone, 64));
					}
					closeInventory();
					return sendUpdateToClient();
				}
			}
			if(player.ridingEntity != null && player.ridingEntity == seat && modified == 0){
				player.openGui(RoW.instance, getEntityId(), player.worldObj, 0, 0, 0);
				return true;
			}
			if(player.ridingEntity != seat && RSDoor.isFullyOpened()
					&& modified == 0 && player.isSneaking()){
				player.openGui(RoW.instance, getEntityId(), player.worldObj, 0, 0, 0);
				return true;
			}
		}
		return super.interactFirst(player);
	}

	@Override
	public boolean interactMount(EntityPlayer player){
		if(canBeRidden() && player.ridingEntity == null && !player.isSneaking() && RSDoor.isFullyOpened()){
			seat = new EntityCartRider(this);
			worldObj.spawnEntityInWorld(seat);
			player.mountEntity(seat);
			return true;
		}
		return false;
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		RSDoor.onUpdate();
	}

	@Override
	public void handleMass(){
	}

	@Override
	public void updateWalkableArea(){
		if(items == null) return;
		walkableMaxZ = +42F/16;
		walkableMinZ = -42F/16;
		for(byte m = 0; m < 2; m++){
			for(byte z = 0; z < 4; z++){
				for(byte y = 0; y < 3; y++){
					for(byte x = 0; x < 4; x++){
						int id = m*48 + z*12 + y*4 + x;
						if(getStackInSlot(id) != null && getStackInSlot(id).getItem() != null
								&& getStackInSlot(id).stackSize > 0){
							if(m == 0)
								walkableMaxZ = Math.min(walkableMaxZ, (+42F - (z + 1)*11F)/16F);
							else
								walkableMinZ = Math.max(walkableMinZ, (-42F + (z + 1)*11F)/16F);
						}
					}
				}
			}
		}
	}

	@Override
	public ItemStack getDrops(){
		return new ItemStack(RoWItems.itemStock, 1, 13 + modified);
	}

	@Override
	public int getSizeInventory(){
		return items.length;
	}

	@Override
	public ItemStack getStackInSlot(int id){
		if(id < 0 || id >= getSizeInventory())
			return null;
		return items[id];
	}

	@Override
	public ItemStack decrStackSize(int id, int amount){
		if(getStackInSlot(id) != null){
			ItemStack itemstack;
			if(getStackInSlot(id).stackSize <= amount){
				itemstack = getStackInSlot(id);
				setInventorySlotContents(id, null);
				return itemstack;
			}else{
				itemstack = getStackInSlot(id).splitStack(amount);
				if(getStackInSlot(id).stackSize <= 0)
					setInventorySlotContents(id, null);
				else
					setInventorySlotContents(id, getStackInSlot(id));
				return itemstack;
			}
		}
		return null;
	}

	@Override
	public ItemStack getStackInSlotOnClosing(int id){
		ItemStack stack = getStackInSlot(id);
		setInventorySlotContents(id, null);
		return stack;
	}

	@Override
	public void setInventorySlotContents(int id, ItemStack stack){
		if(id < 0 || id >= getSizeInventory())
			return;
		if(stack != null && stack.stackSize > getInventoryStackLimit())
			stack.stackSize = getInventoryStackLimit();
		if(stack != null && stack.stackSize == 0)
			stack = null;
		items[id] = stack;
	}

	@Override
	public String getInventoryName(){
		return "NTV";
	}

	@Override
	public boolean hasCustomInventoryName(){
		return false;
	}

	@Override
	public int getInventoryStackLimit(){
		return 64;
	}

	@Override
	public void markDirty(){
		applyInventoryGravity();
		sendUpdateToClient();
	}

	@Override
	public boolean isUseableByPlayer(EntityPlayer player){
		return !isDead && player.getDistanceToEntity(this) <= 8.0F;
	}

	@Override
	public void openInventory(){
		applyInventoryGravity();
	}

	@Override
	public void closeInventory(){
		workingMass = bareMass;
		for(ItemStack item : items){
			workingMass += (item != null ? 0.171F*item.stackSize/getInventoryStackLimit() : 0);
		}
	}

	@Override
	public boolean isItemValidForSlot(int id, ItemStack stack){
		return true;
	}

	private void applyInventoryGravity(){
		if(items != null && RoWConfig.applyInventoryGravity){
			for(byte m = 0; m < 2; m++){
				for(byte z = 0; z < 4; z++){
					for(byte x = 0; x < 4; x++){
						for(byte y = 1; y < 3; y++){
							int id = m*48 + z*12 + y*4 + x;
							int bottomId = m*48 + z*12 + (y - 1)*4 + x;
							if(getStackInSlot(id) != null && getStackInSlot(bottomId) == null){
								setInventorySlotContents(bottomId, getStackInSlotOnClosing(id));
							}
						}
					}
				}
			}
		}
	}

	@Override
	public boolean canMount(){
		return RSDoor.isFullyOpened();
	}

	@Override
	public boolean canDismount(){
		return RSDoor.isFullyOpened();
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound tag){
		super.readEntityFromNBT(tag);
		workingMass = tag.getFloat("cartWorkingMass");
		NBTTagList tagList = tag.getTagList("Items", 10);
		items = new ItemStack[getSizeInventory()];
		for(int i = 0; i < tagList.tagCount(); ++i){
			NBTTagCompound subtag = tagList.getCompoundTagAt(i);
			byte j = subtag.getByte("Slot");
			if(j >= 0 && j < items.length){
				items[j] = ItemStack.loadItemStackFromNBT(subtag);
			}
		}
		this.RSDoor = new RSDoor(doorTime, tag.getByte("stage"), tag.getBoolean("opened"));
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
		super.writeEntityToNBT(tag);
		tag.setFloat("cartWorkingMass", workingMass);
		NBTTagList nbttaglist = new NBTTagList();
		for(int i = 0; i < items.length; ++i){
			if(items[i] != null){
				NBTTagCompound subtag = new NBTTagCompound();
				subtag.setByte("Slot", (byte) i);
				items[i].writeToNBT(subtag);
				nbttaglist.appendTag(subtag);
			}
		}
		tag.setTag("Items", nbttaglist);
		tag.setBoolean("opened", RSDoor.isOpened());
		tag.setByte("stage", RSDoor.getStage());
	}
}
