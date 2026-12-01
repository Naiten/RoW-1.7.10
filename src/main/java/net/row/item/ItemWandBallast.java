package net.row.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.registry.RoWConfig;

import java.util.List;

public class ItemWandBallast extends Item{
	public ItemWandBallast(){
		super();
		setUnlocalizedName("row.gravelwand");
		iconString = "row:wand_gravel";
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer entityPlayer, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.wand_ballast"));
	}

	@Override
	public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player){
		if(!world.isRemote){
			if(RoWConfig.restrictGravelWand && !player.capabilities.isCreativeMode) return stack;
			List<int[]> allTracks = RoW.getTrackManager(world).getAllTrackPos();
			for(int[] pos : allTracks){
				if(player.getDistance(pos[0], pos[1] - 1, pos[2]) < RoWConfig.gravelWandRange){
					Block b = world.getBlock(pos[0], pos[1] - 1, pos[2]);
					if(!b.equals(Blocks.gravel) && !b.equals(Blocks.bedrock)){
						if(player.capabilities.isCreativeMode){
							world.setBlock(pos[0], pos[1] - 1, pos[2], Blocks.gravel);
						}else{
							if(player.inventory.consumeInventoryItem(Item.getItemFromBlock(Blocks.gravel))){
								b.dropBlockAsItem(world, pos[0], pos[1] - 1, pos[2], world.getBlockMetadata(pos[0], pos[1] - 1, pos[2]), 0);
								world.setBlock(pos[0], pos[1] - 1, pos[2], Blocks.gravel);
							}
						}
					}
				}
			}
			player.inventoryContainer.detectAndSendChanges();
		}
		return stack;
	}
}
