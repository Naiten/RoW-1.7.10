package net.row.stock.core.object;

import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.*;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.row.stock.core.RoWRollingStock;

public class RSInventoryFurnace implements IInventory{
	RoWRollingStock parent;
	private ItemStack[] furnaceItemStacks = new ItemStack[3];
	/** The number of ticks that the furnace will keep burning */
	public int furnaceBurnTime;
	/** The number of ticks that a fresh copy of the currently-burning item would keep the furnace burning for */
	public int currentItemBurnTime;
	/** The number of ticks that the current item has been cooking for */
	public int furnaceCookTime;

	public RSInventoryFurnace(RoWRollingStock stock){
		this.parent = stock;
	}

	@Override
	public int getSizeInventory(){
		return furnaceItemStacks.length;
	}

	@Override
	public ItemStack getStackInSlot(int id){
		return furnaceItemStacks[id];
	}

	@Override
	public ItemStack decrStackSize(int id, int amount){
		if(furnaceItemStacks[id] != null){
			ItemStack result;
			if(furnaceItemStacks[id].stackSize <= amount){
				result = furnaceItemStacks[id];
				furnaceItemStacks[id] = null;
				return result;
			}else{
				result = furnaceItemStacks[id].splitStack(amount);
				if(furnaceItemStacks[id].stackSize == 0){
					furnaceItemStacks[id] = null;
				}
				return result;
			}
		}
		return null;
	}

	@Override
	public ItemStack getStackInSlotOnClosing(int id){
		if(furnaceItemStacks[id] != null){
			ItemStack result = furnaceItemStacks[id];
			furnaceItemStacks[id] = null;
			return result;
		}
		return null;
	}

	@Override
	public void setInventorySlotContents(int id, ItemStack stack){
		furnaceItemStacks[id] = stack;
		if(stack != null && stack.stackSize > getInventoryStackLimit())
			stack.stackSize = getInventoryStackLimit();
	}

	@Override
	public String getInventoryName(){
		return "container.furnace";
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
	}

	@Override
	public boolean isUseableByPlayer(EntityPlayer player){
		return !parent.isDead && player.getDistanceToEntity(parent) <= 8.0F;
	}

	@Override
	public void openInventory(){
	}

	@Override
	public void closeInventory(){
	}

	@Override
	public boolean isItemValidForSlot(int id, ItemStack stack){
		return id != 2 && (id != 1 || isItemFuel(stack));
	}

	public void updateFurnace(){
		boolean wasBurning = isFurnaceBurning();
		boolean hasChanged = false;
		if(furnaceBurnTime > 0){
			--furnaceBurnTime;
		}
		if(!parent.worldObj.isRemote){
			if(furnaceBurnTime != 0 || furnaceItemStacks[1] != null && furnaceItemStacks[0] != null){
				if(furnaceBurnTime == 0 && canSmelt()){
					currentItemBurnTime = furnaceBurnTime = getItemBurnTime(furnaceItemStacks[1]);
					if(furnaceBurnTime > 0){
						hasChanged = true;
						if(furnaceItemStacks[1] != null){
							--furnaceItemStacks[1].stackSize;
							if(furnaceItemStacks[1].stackSize == 0){
								furnaceItemStacks[1] = furnaceItemStacks[1].getItem().getContainerItem(furnaceItemStacks[1]);
							}
						}
					}
				}
				if(isFurnaceBurning() && canSmelt()){
					++furnaceCookTime;
					if(furnaceCookTime == 200){
						furnaceCookTime = 0;
						smeltItem();
						hasChanged = true;
					}
				}else{
					furnaceCookTime = 0;
				}
			}
			if(wasBurning != isFurnaceBurning()){
				hasChanged = true;
			}
		}
		if(hasChanged)
			markDirty();
	}

	public boolean isFurnaceBurning(){
		return furnaceBurnTime > 0;
	}

	private boolean canSmelt(){
		if(furnaceItemStacks[0] == null){
			return false;
		}else{
			ItemStack itemstack = FurnaceRecipes.smelting().getSmeltingResult(furnaceItemStacks[0]);
			if(itemstack == null) return false;
			if(furnaceItemStacks[2] == null) return true;
			if(!furnaceItemStacks[2].isItemEqual(itemstack)) return false;
			int result = furnaceItemStacks[2].stackSize + itemstack.stackSize;
			return result <= getInventoryStackLimit() && result <= furnaceItemStacks[2].getMaxStackSize();
		}
	}

	public void smeltItem(){
		if(canSmelt()){
			ItemStack itemstack = FurnaceRecipes.smelting().getSmeltingResult(furnaceItemStacks[0]);
			if(furnaceItemStacks[2] == null){
				furnaceItemStacks[2] = itemstack.copy();
			}else if(furnaceItemStacks[2].getItem() == itemstack.getItem()){
				furnaceItemStacks[2].stackSize += itemstack.stackSize;
			}
			--furnaceItemStacks[0].stackSize;
			if(furnaceItemStacks[0].stackSize <= 0){
				furnaceItemStacks[0] = null;
			}
		}
	}

	public static boolean isItemFuel(ItemStack stack){
		return getItemBurnTime(stack) > 0;
	}

	public static int getItemBurnTime(ItemStack stack){
		if(stack == null){
			return 0;
		}else{
			Item item = stack.getItem();
			if(item instanceof ItemBlock && Block.getBlockFromItem(item) != Blocks.air){
				Block block = Block.getBlockFromItem(item);
				if(block == Blocks.wooden_slab)
					return 150;
				if(block.getMaterial() == Material.wood)
					return 300;
				if(block == Blocks.coal_block)
					return 16000;
			}
			if(item instanceof ItemTool && ((ItemTool) item).getToolMaterialName().equals("WOOD")) return 200;
			if(item instanceof ItemSword && ((ItemSword) item).getToolMaterialName().equals("WOOD")) return 200;
			if(item instanceof ItemHoe && ((ItemHoe) item).getToolMaterialName().equals("WOOD")) return 200;
			if(item == Items.stick) return 100;
			if(item == Items.coal) return 1600;
			if(item == Items.lava_bucket) return 20000;
			if(item == Item.getItemFromBlock(Blocks.sapling)) return 100;
			if(item == Items.blaze_rod) return 2400;
			return GameRegistry.getFuelValue(stack);
		}
	}

	@SideOnly(Side.CLIENT)
	public int getCookProgressScaled(int factor){
		return factor*furnaceCookTime/200;
	}

	@SideOnly(Side.CLIENT)
	public int getBurnTimeRemainingScaled(int factor){
		if(currentItemBurnTime == 0){
			currentItemBurnTime = 200;
		}
		return factor*furnaceBurnTime/currentItemBurnTime;
	}

	public void readFromNBT(NBTTagCompound tag){
		NBTTagList list = tag.getTagList("FurnaceItems", 10);
		furnaceItemStacks = new ItemStack[getSizeInventory()];
		for(int i = 0; i < list.tagCount(); ++i){
			NBTTagCompound subtag = list.getCompoundTagAt(i);
			byte id = subtag.getByte("Slot");
			if(id >= 0 && id < furnaceItemStacks.length){
				furnaceItemStacks[id] = ItemStack.loadItemStackFromNBT(subtag);
			}
		}
		furnaceBurnTime = tag.getShort("FurnaceBurnTime");
		furnaceCookTime = tag.getShort("FurnaceCookTime");
		currentItemBurnTime = getItemBurnTime(furnaceItemStacks[1]);
	}

	public void writeToNBT(NBTTagCompound tag){
		tag.setShort("FurnaceBurnTime", (short) furnaceBurnTime);
		tag.setShort("FurnaceCookTime", (short) furnaceCookTime);
		NBTTagList list = new NBTTagList();
		for(int i = 0; i < furnaceItemStacks.length; ++i){
			if(furnaceItemStacks[i] != null){
				NBTTagCompound subtag = new NBTTagCompound();
				subtag.setByte("Slot", (byte) i);
				furnaceItemStacks[i].writeToNBT(subtag);
				list.appendTag(subtag);
			}
		}
		tag.setTag("FurnaceItems", list);
	}
}
