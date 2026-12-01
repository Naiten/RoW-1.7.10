package net.row.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.row.stock.core.RoWRollingStock;

import java.util.List;

public class ItemButtonSync extends Item{
	public ItemButtonSync(){
		super();
		setUnlocalizedName("row.syncbutton");
		iconString = "row:button_sync";
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer player, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.syncbutton.1"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.syncbutton.2"));
	}

	@Override
	public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player){
		if(!world.isRemote){
			for(int i = 0; i < world.loadedEntityList.size(); ++i){
				Entity entity = (Entity) world.loadedEntityList.get(i);
				if(entity instanceof RoWRollingStock)
					((RoWRollingStock) entity).sendUpdateToClient();
			}
			player.addChatComponentMessage(new ChatComponentTranslation("row.msg.syncbutton.done"));
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		}
		return itemStack;
	}
}
