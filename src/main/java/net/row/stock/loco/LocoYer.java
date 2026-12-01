package net.row.stock.loco;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.row.entity.EntityCartRider;
import net.row.helpers.RotativePoint;
import net.row.helpers.UtilSync;
import net.row.item.ItemKey;
import net.row.registry.RoWConfig;
import net.row.registry.RoWItems;
import net.row.renderer.particle.ParticleSmokePuff;
import net.row.stock.core.RoWLocomotiveSteam;
import net.row.stock.core.object.RSDoor;

public class LocoYer extends RoWLocomotiveSteam{

	public RSDoor RSDoor;
	public byte doorTime;
	public int tankFuel;
	public int tankFuelCap;

	public LocoYer(World par1World){
		super(par1World);
		this.hasLight = true;
		this.modified = 0;
		this.setSize(46F/16F, 60F/16F);
		this.bareMass = 44F;
		this.maxForce = 40F;
		this.releaseSpeed = 0.17F;
		this.forceScale = 45F;
		this.R_const = 9F;
		this.C_stiction = 378F;
		this.fuelCap = 300;
		this.tankFuelCap = 10000;
		this.fuelChance = 0.30F;
		this.maxLabelSize = 8;
		this.riderPos = new RotativePoint(this, -14/16F, 33/16F, -51/16F);
		this.chimneyPos = new RotativePoint(this, 0, 68/16F, 38/16F);
		this.whistlePos = new RotativePoint(this, 0, 62/16F, -20/16F);
		this.lightsPos = new RotativePoint(this, 0, 12/16F, 66/16F);
		this.steamPosLeft = new RotativePoint(this, 15/16F, 10F/16F, 32/16F);
		this.steamPosRight = new RotativePoint(this, -15/16F, 10F/16F, 32/16F);
		this.frontCouplerShift = 65F/16;
		this.rearCouplerShift = 75F/16;
		this.dismountPosRight = new RotativePoint(this, -32F/16F, 16F/16, -53F/16F);
		this.dismountPosLeft = new RotativePoint(this, +32F/16F, 16F/16, -53F/16F);
		this.walkableMinX = -14/16F;
		this.walkableMinZ = -52/16F;
		this.walkableMaxX = +14/16F;
		this.walkableMaxZ = -50/16F;
		this.hornSound = "whistle_yer";
		this.pistonSoundI = "piston_ov_i";
		this.pistonSoundO = "piston_ov_o";
		this.label = "b-2023";
		this.wheelRadius = new float[]{8/16F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{23F/16F, 23F/16F, 23F/16F};
		this.doorTime = 4;
		this.RSDoor = new RSDoor(doorTime);
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		if(!worldObj.isRemote){
			ItemStack stack = player.getCurrentEquippedItem();
			if(stack != null){
				if(stack.getItem() instanceof ItemKey && stack.stackSize > 0)
					if(RSDoor.tryTrigger()){
						if(RSDoor.isOpened())
							worldObj.playSoundAtEntity(this, "row:door_open", 1F, 1.0F);
						else
							worldObj.playSoundAtEntity(this, "row:door_close", 1F, 1.0F);
						sendUpdateToClient();
						return true;
					}
			}
		}
		return super.interactFirst(player);
	}

	@Override
	public boolean interactMount(EntityPlayer player){
		if(canBeRidden() && player.ridingEntity == null && !player.isSneaking() && RSDoor.isFullyOpened()){
			seat = new EntityCartRider(this);
			worldObj.spawnEntityInWorld(seat);
			player.mountEntity(seat);
			if(RoWConfig.automaticDoorClose){
				RSDoor.tryTrigger();
				if(!worldObj.isRemote)
					worldObj.playSoundAtEntity(this, "row:door_close", 1F, 1.0F);
			}
			return true;
		}
		return false;
	}

	public boolean interactFuel(EntityPlayer player){
		ItemStack item = player.inventory.getCurrentItem();
		if(item != null){
			if(item.getItem().equals(Items.coal)){
				if(player.capabilities.isCreativeMode){
					tankFuel = tankFuelCap;
					//RoW.network.sendToAll(new PacketFuel(getEntityId(), tankFuelCap));
					UtilSync.sync(this);
					return true;
				}else{
					int itemValue = RoWConfig.coalFuelValue;
					if(tankFuel + itemValue < tankFuelCap){
						if(tankFuel + item.stackSize*itemValue < tankFuelCap){
							tankFuel += item.stackSize*itemValue;
							player.inventory.setInventorySlotContents(player.inventory.currentItem, null);
						}else{
							int canConsumeItems = Math.min((tankFuelCap - tankFuel)/itemValue, item.stackSize);
							tankFuel += canConsumeItems*RoWConfig.coalFuelValue;
							item.stackSize -= canConsumeItems;
							player.inventory.setInventorySlotContents(player.inventory.currentItem, item.stackSize == 0 ? null : item);
						}
						//RoW.network.sendToAll(new PacketFuel(getEntityId(), tankFuel));
						UtilSync.sync(this);
						return true;
					}
				}
			}
		}
		return false;
	}

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		RSDoor.onUpdate();
		if(stokerStage == stokerStageMax){
			if(fuel < fuelCap && tankFuel > 0){
				fuel++;
				tankFuel--;
			}
		}
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void spawnFx(){
		if(Math.random() < fxChance){
			if(Math.random() < 0.98){
				ParticleSmokePuff fx = new ParticleSmokePuff(worldObj, chimneyPos.getX(), chimneyPos.getY() + 0.25F + Math.random()*0.5F, chimneyPos.getZ(), 0, 0, 0, 3.5F, 3.5F);
				FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
			}else{
				EntityExplodeFX fx = new EntityExplodeFX(worldObj, chimneyPos.getX(), chimneyPos.getY() + Math.random()*0.5F, chimneyPos.getZ(), 0, 0, 0);
				FMLClientHandler.instance().getClient().effectRenderer.addEffect(fx);
			}
		}
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void spawnPistonFxLeft(){
		for(byte i = 0; i < 3; i++){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, steamPosLeft.getX(), steamPosLeft.getY(), steamPosLeft.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void spawnPistonFxRight(){
		for(byte i = 0; i < 3; i++){
			EntityExplodeFX steamfx = new EntityExplodeFX(worldObj, steamPosRight.getX(), steamPosRight.getY(), steamPosRight.getZ(), 0, 0, 0);
			FMLClientHandler.instance().getClient().effectRenderer.addEffect(steamfx);
		}
	}

	@Override
	public void processPistonFxs(byte wheelQuad, byte lastWheelQuad){
		if(wheelQuad == 0 || wheelQuad == 2)
			spawnPistonFxRight();
		else
			spawnPistonFxLeft();
	}

	@Override
	public ItemStack getDrops(){
		return new ItemStack(RoWItems.itemStock, 1, 4 + modified);
	}

	@Override
	public boolean canMount(){
		return RSDoor.isFullyOpened();
	}

	@Override
	public boolean canDismount(){
		return RSDoor.isFullyOpened();
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound tag){
		super.readEntityFromNBT(tag);
		RSDoor = new RSDoor(doorTime, tag.getByte("stage"), tag.getBoolean("opened"));
		tankFuel = tag.getInteger("tankFuel");
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
		super.writeEntityToNBT(tag);
		tag.setBoolean("opened", RSDoor.isOpened());
		tag.setByte("stage", RSDoor.getStage());
		tag.setInteger("tankFuel", tankFuel);
	}
}
