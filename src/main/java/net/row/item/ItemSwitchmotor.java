package net.row.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.row.helpers.RotationHelper;
import net.row.registry.RoWBlocks;

public class ItemSwitchmotor extends Item{
	public ItemSwitchmotor(){
		super();
		setUnlocalizedName("row.itemSwitchMotor");
		setTextureName("row:pointer_red");
	}

	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z,
							 int side, float p_77648_8_, float p_77648_9_, float p_77648_10_){
		if(world.isRemote){
			return true;
		}else if(side != 1){
			return false;
		}else{
			++y;
			float yaw = player.rotationYaw%360 + ((player.rotationYaw%360 < 0) ? 360F : 0F);
			int direction = Math.round((yaw/360F)*4) & 3;
			int[] s = RotationHelper.rotateXZByDir(-1, 0, direction);
			if(player.canPlayerEdit(x, y, z, side, itemStack)
					&& player.canPlayerEdit(x + s[0], y, z + s[1], side, itemStack)){
				if(world.isAirBlock(x, y, z) && world.isAirBlock(x + s[0], y, z + s[1])
						&& World.doesBlockHaveSolidTopSurface(world, x, y - 1, z)
						&& World.doesBlockHaveSolidTopSurface(world, x + s[0], y - 1, z + s[1])){
					world.setBlock(x, y, z, RoWBlocks.switchMotor, direction, 2);
					if(world.getBlock(x, y, z) == RoWBlocks.switchMotor){
						world.setBlock(x + s[0], y, z + s[1], RoWBlocks.gag, direction, 3);
					}
					--itemStack.stackSize;
					return true;
				}else{
					return false;
				}
			}else{
				return false;
			}
		}
	}
}
