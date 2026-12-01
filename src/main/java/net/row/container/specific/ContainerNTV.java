package net.row.container.specific;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.row.stock.cart.CartNTV;

public class ContainerNTV extends Container{
	private CartNTV ntv;

	public ContainerNTV(InventoryPlayer inventoryplayer, CartNTV ntv){
		this.ntv = ntv;
		/* ***** Cart slots 0-95, ID 0-95 ***** */
		for(byte m = 0; m < 2; m++){
			for(byte z = 0; z < 4; z++){
				for(byte y = 0; y < 3; y++){
					for(byte x = 0; x < 4; x++){
						addSlotToContainer(new Slot(ntv, m*48 + z*12 + y*4 + x,
								8 + 18*(z*4 + x), 53 + 67*m - 18*y));
					}
				}
			}
		}
		/* ***** Player slots 9-36, ID 96-122 ***** */
		// Player inventory slots
		for(int i = 0; i < 3; i++)
			for(int k = 0; k < 9; k++)
				addSlotToContainer(new Slot(inventoryplayer, 9 + i*9 + k, 71 + k*18, 151 + i*18));
		/* ***** Player slots 0-8, ID 123-131 ***** */
		// Hot-bar slots
		for(int i = 0; i < 9; i++)
			addSlotToContainer(new Slot(inventoryplayer, i, 71 + i*18, 209));
	}

	// This method is called when a Shift+Click is performed on a slot in the container.
	// This should move the complete stack to another slot in the container.
	@Override
	public ItemStack transferStackInSlot(EntityPlayer player, int from){
		ItemStack previous = null;
		Slot slot = (Slot) inventorySlots.get(from);
		if(slot.getHasStack()){
			ItemStack current = slot.getStack();
			previous = current.copy();
			if(from < 96){
				if(!mergeItemStack(current, 96, inventorySlots.size(), false))
					return null;
			}else if(!mergeItemStack(current, 0, 96, false))
				return null;
			if(current.stackSize == 0)
				slot.putStack(null);
			else
				slot.onSlotChanged();
			if(current.stackSize == previous.stackSize)
				return null;
			slot.onPickupFromSlot(player, current);
		}
		return previous;
	}

	@Override
	public boolean canInteractWith(EntityPlayer entityplayer){
		return true;
	}

	@Override
	public void onContainerClosed(EntityPlayer player){
		super.onContainerClosed(player);
		ntv.closeInventory();
	}
}
