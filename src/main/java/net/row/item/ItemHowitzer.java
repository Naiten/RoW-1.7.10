package net.row.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.row.entity.GunHowitzerLight;

public class ItemHowitzer extends Item{

	public ItemHowitzer(){
		super();
		maxStackSize = 1;
		setUnlocalizedName("row.howitzer");
		setTextureName("row:howitzer");
	}

	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side, float xOffset, float yOffset, float zOffSet){
		if(!player.capabilities.isCreativeMode){
			--itemStack.stackSize;
		}

		if(!world.isRemote && world.isAirBlock(x, y + 1, z)){
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
			GunHowitzerLight how = new GunHowitzerLight(world);
			how.setLocationAndAngles(x + 0.5, y + 1, z + 0.5, player.rotationYaw, 0.0F);
			world.spawnEntityInWorld(how);
			return true;
		}
		return false;
	}
}
