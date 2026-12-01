package net.row.item;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.StatCollector;
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.RoWRollingStock;

public class ItemLoupe extends Item{

	public ItemLoupe(){
		super();
		maxStackSize = 1;
		setUnlocalizedName("row.loupe");
		setFull3D();
	}

	@Override
	public void registerIcons(IIconRegister iconRegister){
		itemIcon = iconRegister.registerIcon("row:loupe");
	}

	@Override
	public boolean onLeftClickEntity(ItemStack stack, EntityPlayer player, Entity entity){
		player.worldObj.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		if(!player.worldObj.isRemote && entity instanceof RoWLocomotive){
			player.addChatComponentMessage(new ChatComponentText(StatCollector.translateToLocal("row.msg.loupe.placed_loco") + " " + ((RoWRollingStock) entity).placer));
		}else if(!player.worldObj.isRemote && entity instanceof RoWRollingStock){
			player.addChatComponentMessage(new ChatComponentText(StatCollector.translateToLocal("row.msg.loupe.placed_cart") + " " + ((RoWRollingStock) entity).placer));
		}
		return false;
	}
}
