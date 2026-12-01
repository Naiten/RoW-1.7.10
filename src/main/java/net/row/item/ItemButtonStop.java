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
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.plugin.IRSRegulatorA;
import net.row.stock.core.plugin.IRSRegulatorD5;

import java.util.List;

public class ItemButtonStop extends Item{
	public ItemButtonStop(){
		super();
		setUnlocalizedName("row.stopbutton");
		iconString = "row:button_stop";
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer player, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.stopbutton.1"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.stopbutton.2"));
	}

	@Override
	public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player){
		if(!world.isRemote){
			for(int i = 0; i < world.loadedEntityList.size(); ++i){
				Entity entity = (Entity) world.loadedEntityList.get(i);
				if(entity instanceof RoWRollingStock){
					RoWRollingStock stock = (RoWRollingStock) entity;
					if(stock.hasBrake && !stock.isBrakeOn){
						entity.worldObj.playSoundAtEntity(entity, "row:brake_pneumatic_apply", 2F, 1.0F);
						stock.isBrakeOn = true;
					}
					if(stock instanceof RoWLocomotive){
						RoWLocomotive loco = (RoWLocomotive) entity;
						if(loco instanceof IRSRegulatorD5){
							((IRSRegulatorD5) loco).setRegulator(IRSRegulatorD5.EnumRegulatorP5.STOP);
						}else if(loco instanceof IRSRegulatorA){
							((IRSRegulatorA) loco).setIsRegulatorZeroed(true);
						}
						loco.zeroReverse = true;
					}
					stock.sendUpdateToClient();
				}
			}
			player.addChatComponentMessage(new ChatComponentTranslation("row.msg.stopbutton.done"));
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		}
		return itemStack;
	}
}
