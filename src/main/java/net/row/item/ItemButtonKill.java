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

public class ItemButtonKill extends Item{
	public ItemButtonKill(){
		super();
		setUnlocalizedName("row.killbutton");
		iconString = "row:button_kill";
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer player, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.killbutton.1"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.killbutton.2"));
	}

	@Override
	public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player){
		if(!player.capabilities.isCreativeMode)
			return itemStack;
		for(int i = 0; i < world.loadedEntityList.size(); ++i){
			Entity entity = (Entity) world.loadedEntityList.get(i);
			if(entity instanceof RoWRollingStock)
				entity.setDead();
		}
		if(world.isRemote)
			player.addChatComponentMessage(new ChatComponentTranslation("row.msg.killbutton.done_client"));
		else{
			player.addChatComponentMessage(new ChatComponentTranslation("row.msg.killbutton.done_server"));
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		}
		return itemStack;
	}
}
