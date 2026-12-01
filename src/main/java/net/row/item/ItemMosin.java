package net.row.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ArrowNockEvent;

public class ItemMosin extends Item{
	public ItemMosin(){
		super();
		setUnlocalizedName("row.mosin");
		iconString = "row:mosin";
		setFull3D();
	}

	public EnumAction getItemUseAction(ItemStack p_77661_1_){
		return EnumAction.bow;
	}

	public int getMaxItemUseDuration(ItemStack p_77626_1_){
		return 72000;
	}

	public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player){
		ArrowNockEvent event = new ArrowNockEvent(player, itemStack);
		MinecraftForge.EVENT_BUS.post(event);
		if(event.isCanceled()){
			return event.result;
		}

		if(player.capabilities.isCreativeMode || player.inventory.hasItem(Items.arrow)){
			player.setItemInUse(itemStack, this.getMaxItemUseDuration(itemStack));
		}

		return itemStack;
	}
}
