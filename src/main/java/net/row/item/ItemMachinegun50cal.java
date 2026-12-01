package net.row.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.row.entity.GunMachinegun50cal;

public class ItemMachinegun50cal extends Item{

	public ItemMachinegun50cal(){
		super();
		maxStackSize = 1;
		setUnlocalizedName("row.machinegun50cal");
		setTextureName("row:machinegun");
	}

	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side, float xOffset, float yOffset, float zOffSet){
		if(!player.capabilities.isCreativeMode){
			--itemStack.stackSize;
		}

		if(!world.isRemote && world.isAirBlock(x, y + 1, z)){
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
			GunMachinegun50cal how = new GunMachinegun50cal(world);
			how.setLocationAndAngles(x + 0.5, y + 1, z + 0.5, player.rotationYaw, 0.0F);
			world.spawnEntityInWorld(how);
			return true;
		}
		return false;
	}
}
