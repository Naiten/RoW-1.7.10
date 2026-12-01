package net.row.stock.loco;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.entity.EntityCartRider;
import net.row.helpers.RotativePoint;
import net.row.item.ItemKey;
import net.row.registry.RoWConfig;
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.object.RSDoor;
import net.row.stock.core.plugin.IRSCompressor;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.core.plugin.IRSReverseD3;

public class LocoSSW extends RoWLocomotive implements IRSReverseD3, IRSRegulatorD5, IRSCompressor{

	private EnumReserveP3 reverseP3 = EnumReserveP3.NEUTRAL;
	private EnumRegulatorP5 regulatorP5 = EnumRegulatorP5.STOP;
	private float pressure;
	private boolean compressorTriggered;
	public RSDoor RSDoor;
	public byte doorTime;

	public LocoSSW(World par1World){
		super(par1World);
		this.hasLight = true;
		this.setSize(46F/16F, 60F/16F);
		this.bareMass = 30F;
		this.maxForce = 29.02F; //6.02
		this.releaseSpeed = 0.24F;
		this.forceScale = 30F;
		this.fuelCap = 18000;
		this.maxLabelSize = 12;
		this.riderPos = new RotativePoint(this, -14/16F, 33/16F, -0/16F);
		this.lightsPos = new RotativePoint(this, 0, 2/16F, 0);
		this.frontCouplerShift = 59F/16;
		this.rearCouplerShift = 59F/16;
		this.dismountPosRight = new RotativePoint(this, -37F/16, 16F/16, -5/16F);
		this.dismountPosLeft = new RotativePoint(this, +37F/16, 16F/16, -5/16F);
		this.walkableMinX = -14/16F;
		this.walkableMaxX = 14/16F;
		this.walkableMaxZ = 4/16F;
		this.walkableMinZ = -8/16F;
		this.hornSound = "horn_ssw";
		this.label = "SSW";
		this.wheelRadius = new float[]{9/16F};
		this.wheelAngle = new float[]{0};
		this.axleShifts = new float[]{44F/16F};
		this.doorTime = 4;
		this.RSDoor = new RSDoor(doorTime);
		this.couplerFrontType = CouplerType.BnC_RUSS;
		this.couplerRearType = CouplerType.BnC_RUSS;
	}

	@Override
	public void addLoopingSounds(){
		super.addLoopingSounds();
		RoW.proxy.playSSWMotor(this);
		RoW.proxy.playCompressor(this);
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

	@Override
	public void onEntityUpdate(){
		super.onEntityUpdate();
		RSDoor.onUpdate();
	}

	@Override
	public void handleMass(){
		workingMass = bareMass + 2F*fuel/fuelCap;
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
	public boolean canRiderInteract(){
		return true;
	}

	@Override
	public boolean getTriggered(){
		return compressorTriggered;
	}

	@Override
	public void setTriggered(boolean t){
		compressorTriggered = t;
	}

	@Override
	public float getPressureCap(){
		return 500;
	}

	@Override
	public float getPressure(){
		return pressure;
	}

	@Override
	public float getTriggerPressure(){
		return 100;
	}

	@Override
	public void setPressure(float p){
		pressure = p;
	}

	@Override
	public EnumReserveP3 getReverse(){
		return reverseP3;
	}

	@Override
	public void setReverse(EnumReserveP3 state){
		reverseP3 = state;
	}

	@Override
	public EnumRegulatorP5 getRegulator(){
		return regulatorP5;
	}

	@Override
	public void setRegulator(EnumRegulatorP5 state){
		regulatorP5 = state;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void spawnFx(){
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void spawnWhistleFx(){
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound tag){
		super.readEntityFromNBT(tag);
		RSDoor = new RSDoor(doorTime, tag.getByte("stage"), tag.getBoolean("opened"));
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
		super.writeEntityToNBT(tag);
		tag.setBoolean("opened", RSDoor.isOpened());
		tag.setByte("stage", RSDoor.getStage());
	}
}
