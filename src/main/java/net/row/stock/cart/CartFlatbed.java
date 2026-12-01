package net.row.stock.cart;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.row.entity.EntityCartRider;
import net.row.helpers.RotativePoint;
import net.row.stock.core.RoWRollingStock;

public class CartFlatbed extends RoWRollingStock{
	protected EntityCartRider gunMount;
	public CartFlatbed(World par1World){
		super(par1World);
		this.setSize(46F/16F, 32F/16F);
		this.bareMass = 7F;
		this.riderPos = new RotativePoint(this, 0/16F, 28F/16F, 0F);
		this.frontCouplerShift = 63F/16;
		this.rearCouplerShift = 63F/16;
		this.walkableMinX = -16F/16F;
		this.walkableMinZ = -40F/16F;
		this.walkableMaxX = 16F/16F;
		this.walkableMaxZ = 40F/16F;
		this.wheelRadius = new float[]{0.5F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{60F/16F};
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		/*if(!worldObj.isRemote){
			ItemStack itemStack = player.inventory.getCurrentItem();
			if(itemStack != null && itemStack.getItem() instanceof ItemHowitzer){
				if(gunMount != null && gunMount.riddenByEntity != null)
					return false;
				if(!player.capabilities.isCreativeMode)
					--itemStack.stackSize;
				gunMount = new EntityCartRider(this);
				gunMount.mountHeight = -8F/16F;
				worldObj.spawnEntityInWorld(gunMount);
				GunHowitzerLight how = new GunHowitzerLight(worldObj);
				how.setLocationAndAngles(posX, posY + 20F/16, posZ, this.rotationYaw, 0.0F);

				worldObj.spawnEntityInWorld(how);
				how.mountEntity(gunMount);
				worldObj.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(new Random().nextFloat()*0.4F + 0.8F));
				return true;
			}
		}*/
		return super.interactFirst(player);
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
	}
}
