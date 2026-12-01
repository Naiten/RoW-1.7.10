package net.row.container;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotFurnace;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.plugin.IRSFurnace;

public class RSContainerSmelting extends Container{
	RoWRollingStock parent;
	private int lastCookTime;
	private int lastBurnTime;
	private int lastItemBurnTime;

	public <T extends RoWRollingStock & IRSFurnace> RSContainerSmelting(InventoryPlayer invPlayer, T stock){
		parent = stock;
		// furnace slots, index 0-2, ID 0-2
		addSlotToContainer(new Slot(((IRSFurnace)parent).getFurnace(), 0, 56, 17));
		addSlotToContainer(new Slot(((IRSFurnace)parent).getFurnace(), 1, 56, 53));
		addSlotToContainer(new SlotFurnace(invPlayer.player, ((IRSFurnace)parent).getFurnace(), 2, 116, 35));
		int i;
		// Player inventory slots, index 9-36, ID 3-29
		for(i = 0; i < 3; ++i)
			for(int j = 0; j < 9; ++j)
				addSlotToContainer(new Slot(invPlayer, j + i*9 + 9, 8 + j*18, 84 + i*18));
		// Hot-bar slots, index 0-8, ID 31-38
		for(i = 0; i < 9; ++i)
			addSlotToContainer(new Slot(invPlayer, i, 8 + i*18, 142));
	}

	@Override
	public void addCraftingToCrafters(ICrafting iCrafting){
		super.addCraftingToCrafters(iCrafting);
		iCrafting.sendProgressBarUpdate(this, 0, ((IRSFurnace) parent).getFurnace().furnaceCookTime);
		iCrafting.sendProgressBarUpdate(this, 1, ((IRSFurnace) parent).getFurnace().furnaceBurnTime);
		iCrafting.sendProgressBarUpdate(this, 2, ((IRSFurnace) parent).getFurnace().currentItemBurnTime);
	}

	@Override
	public void detectAndSendChanges(){
		super.detectAndSendChanges();

		for(Object crafter : crafters){
			ICrafting icrafting = (ICrafting) crafter;
			if(lastCookTime != ((IRSFurnace) parent).getFurnace().furnaceCookTime)
				icrafting.sendProgressBarUpdate(this, 0, ((IRSFurnace) parent).getFurnace().furnaceCookTime);
			if(lastBurnTime != ((IRSFurnace) parent).getFurnace().furnaceBurnTime)
				icrafting.sendProgressBarUpdate(this, 1, ((IRSFurnace) parent).getFurnace().furnaceBurnTime);
			if(lastItemBurnTime != ((IRSFurnace) parent).getFurnace().currentItemBurnTime)
				icrafting.sendProgressBarUpdate(this, 2, ((IRSFurnace) parent).getFurnace().currentItemBurnTime);
		}

		lastCookTime = ((IRSFurnace) parent).getFurnace().furnaceCookTime;
		lastBurnTime = ((IRSFurnace) parent).getFurnace().furnaceBurnTime;
		lastItemBurnTime = ((IRSFurnace) parent).getFurnace().currentItemBurnTime;
	}

	@SideOnly(Side.CLIENT)
	public void updateProgressBar(int id, int value){
		if(id == 0)
			((IRSFurnace) parent).getFurnace().furnaceCookTime = value;
		if(id == 1)
			((IRSFurnace) parent).getFurnace().furnaceBurnTime = value;
		if(id == 2)
			((IRSFurnace) parent).getFurnace().currentItemBurnTime = value;
	}

	@Override
	public boolean canInteractWith(EntityPlayer player){
		return ((IRSFurnace) parent).getFurnace().isUseableByPlayer(player);
	}

	@Override
	public ItemStack transferStackInSlot(EntityPlayer player, int id){
		ItemStack toStack = null;
		Slot fromSlot = (Slot) inventorySlots.get(id);
		if(fromSlot != null && fromSlot.getHasStack()){
			ItemStack fromStack = fromSlot.getStack();
			toStack = fromStack.copy();
			if(id == 2){
				if(!mergeItemStack(fromStack, 3, 39, true))
					return null;
				fromSlot.onSlotChange(fromStack, toStack);
			}else if(id != 1 && id != 0){
				if(FurnaceRecipes.smelting().getSmeltingResult(fromStack) != null){
					if(!mergeItemStack(fromStack, 0, 1, false))
						return null;
				}else if(TileEntityFurnace.isItemFuel(fromStack)){
					if(!mergeItemStack(fromStack, 1, 2, false))
						return null;
				}else if(id >= 3 && id < 30){
					if(!mergeItemStack(fromStack, 30, 39, false))
						return null;
				}else if(id >= 30 && id < 39 && !mergeItemStack(fromStack, 3, 30, false))
					return null;
			}else if(!mergeItemStack(fromStack, 3, 39, false))
				return null;
			if(fromStack.stackSize == 0)
				fromSlot.putStack(null);
			else
				fromSlot.onSlotChanged();
			if(fromStack.stackSize == toStack.stackSize)
				return null;
			fromSlot.onPickupFromSlot(player, fromStack);
		}
		return toStack;
	}
}
