package net.row.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.row.stock.core.RoWRollingStock;

public class RSContainerCrafting extends Container{
	RoWRollingStock stock;
	public InventoryCrafting invMatrix = new InventoryCrafting(this, 3, 3);
	public IInventory craftResult = new InventoryCraftResult();

	public RSContainerCrafting(InventoryPlayer invPlayer, RoWRollingStock stock){
		this.stock = stock;
		// Result slot, index 0, ID: 0
		// player, crafting inventory, result inventory, result inventory slot index, display position x and y
		addSlotToContainer(new SlotCrafting(invPlayer.player, invMatrix, craftResult, 0, 124, 35));
		int x, y;
		// Matrix slots, index 0, ID 1-9
		for(y = 0; y < 3; ++y)
			for(x = 0; x < 3; ++x)
				addSlotToContainer(new Slot(invMatrix, x + y*3, 30 + x*18, 17 + y*18));
		// Player inventory slots, index 9-36, ID 10-36
		for(y = 0; y < 3; ++y)
			for(x = 0; x < 9; ++x)
				addSlotToContainer(new Slot(invPlayer, x + y*9 + 9, 8 + x*18, 84 + y*18));
		// Hot-bar slots, index 0-8, ID 37-45
		for(y = 0; y < 9; ++y)
			addSlotToContainer(new Slot(invPlayer, y, 8 + y*18, 142));
		onCraftMatrixChanged(invMatrix);
	}

	@Override
	public void onCraftMatrixChanged(IInventory par1){
		craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingRecipe(invMatrix, stock.worldObj));
	}

	@Override
	public void onContainerClosed(EntityPlayer player){
		super.onContainerClosed(player);
		if(!stock.worldObj.isRemote){
			for(int i = 0; i < 9; ++i){
				ItemStack itemstack = invMatrix.getStackInSlotOnClosing(i);
				if(itemstack != null)
					player.dropPlayerItemWithRandomChoice(itemstack, false);
			}
		}
	}

	@Override
	public boolean canInteractWith(EntityPlayer player){
		return player.getDistanceSq(stock.posX, stock.posY, stock.posZ) <= 64.0D;
	}

	// shift-clicking transfer
	@Override
	public ItemStack transferStackInSlot(EntityPlayer player, int fromID){
		ItemStack toStack = null;
		Slot slot = (Slot) inventorySlots.get(fromID);

		if(slot != null && slot.getHasStack()){
			ItemStack fromStack = slot.getStack();
			toStack = fromStack.copy();
			if(fromID == 0){
				if(!mergeItemStack(fromStack, 10, 46, true)){ // from result to player inv & hotbar
					return null;
				}
				slot.onSlotChange(fromStack, toStack);
			}else if(fromID >= 10 && fromID <= 36){ // from player inv to player hotbar
				if(!mergeItemStack(fromStack, 37, 46, false)){
					return null;
				}
			}else if(fromID >= 37 && fromID <= 45){ // from player hotbar to player inventory
				if(!mergeItemStack(fromStack, 10, 37, false)){
					return null;
				}
			}else if(!mergeItemStack(fromStack, 10, 46, false)){ // from matrix to player inv & hotbar
				return null;
			}
			if(fromStack.stackSize == 0){
				slot.putStack(null);
			}else{
				slot.onSlotChanged();
			}
			if(fromStack.stackSize == toStack.stackSize){
				return null;
			}
			slot.onPickupFromSlot(player, fromStack);
		}
		return toStack;
	}

	// "Is stack valid for slot?"???
	@Override
	public boolean func_94530_a(ItemStack stack, Slot slot){
		return slot.inventory != craftResult && super.func_94530_a(stack, slot);
	}
}
