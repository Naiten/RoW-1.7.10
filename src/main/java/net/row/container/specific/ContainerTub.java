package net.row.container.specific;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.row.stock.cart.CartCherepanovTub;

public class ContainerTub extends Container{
	private CartCherepanovTub tub;

	public ContainerTub(InventoryPlayer inventoryplayer, CartCherepanovTub tub){
		this.tub = tub;
		// Hot-bar slots
		for(int j = 0; j < 9; j++)
			addSlotToContainer(new Slot(inventoryplayer, j, 8 + j*18, 125));
		// Player inventory slots
		for(int i = 0; i < 3; i++){
			for(int k = 0; k < 9; k++){
				addSlotToContainer(new Slot(inventoryplayer, 9 + i*9 + k, 8 + k*18, 67 + i*18));
			}
		}
		// Left side inventory slots
		for(int i = 0; i < 2; i++){
			for(int k = 0; k < 4; k++){
				addSlotToContainer(new Slot(tub, i*4 + k, 8 + k*18, 18 + i*18));
			}
		}
		// Right side inventory slots
		for(int i = 0; i < 2; i++){
			for(int k = 0; k < 4; k++){
				addSlotToContainer(new Slot(tub, 8 + i*4 + k, 98 + k*18, 18 + i*18));
			}
		}
	}

	@Override
	public ItemStack transferStackInSlot(EntityPlayer par1EntityPlayer, int par2){
		ItemStack itemstack = null;
		Slot slot = (Slot) this.inventorySlots.get(par2);
		if(slot.getHasStack()){
			ItemStack itemstack1 = slot.getStack();
			itemstack = itemstack1.copy();

			if(par2 < 16){
				if(!this.mergeItemStack(itemstack1, 16, this.inventorySlots.size(), true)){
					return null;
				}
			}else if(!this.mergeItemStack(itemstack1, 0, 16, false)){
				return null;
			}

			if(itemstack1.stackSize == 0){
				slot.putStack((ItemStack) null);
			}else{
				slot.onSlotChanged();
			}
		}
		return itemstack;
	}

	@Override
	public boolean canInteractWith(EntityPlayer entityplayer){
		return true;
	}

	@Override
	public void onContainerClosed(EntityPlayer player){
		super.onContainerClosed(player);
		tub.closeInventory();
	}
}
