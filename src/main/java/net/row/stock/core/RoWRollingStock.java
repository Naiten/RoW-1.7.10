package net.row.stock.core;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.row.RoW;
import net.row.block.BlockGagTrack;
import net.row.block.BlockTrackNormal;
import net.row.entity.EntityCartRider;
import net.row.helpers.GeomHelper;
import net.row.helpers.RotationHelper;
import net.row.helpers.RotativePoint;
import net.row.helpers.UtilSync;
import net.row.item.ItemRollingStock;
import net.row.network.*;
import net.row.registry.RoWConfig;
import net.row.registry.RoWItems;
import net.row.stock.UtilStock;
import net.row.stock.core.plugin.IRSCompressor;
import net.row.stock.core.plugin.IRSRegulatorA;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.core.plugin.IRSReverseD3;
import net.row.stock.loco.LocoSSW;
import net.row.tileentity.TileEntityTrackNormal;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static net.row.registry.RoWConfig.*;

public abstract class RoWRollingStock extends Entity{
	public boolean needsFirstUpdate;
	public boolean hasLight;
	public boolean isLightOn;
	public boolean hasBrake;
	public boolean isBrakeOn;
	public boolean wasLightOnLastTick;
	public boolean onSwitchSiding;
	public boolean justTeleported;
	public byte brakeStage;
	public byte brakeStageMax = 10;
	public byte modified;
	public byte maxLabelSize;
	public byte dataCooldown;
	public int colourPrimary;
	public int colourSecondary;
	public int lastLightPosX;
	public int lastLightPosY;
	public int lastLightPosZ;
	public int fuel;
	public int fuelCap;
	public float bareMass; // tonnes
	public float workingMass; // tonnes
	public float C_drag;
	public float R_const;
	public float C_stiction;

	protected float[] axleShifts;
	private byte axleSelector;
	private float nextKnockDistance;
	private static final float railLength = 12;

	public float health;
	public double projectedSpeed; // m per tick
	public double stockTangentX;
	public double stockTangentZ;
	public double stockTangentY;
	public float walkableMinX;
	public float walkableMinZ;
	public float walkableMaxX;
	public float walkableMaxZ;
	public float dismountLimit;
	public double[] tangent = new double[3];
	public float[] wheelRadius;
	public float[] wheelAngle; // in degrees
	public RotativePoint riderPos;
	public RotativePoint lightsPos;
	public float frontCouplerShift = 16F/16;
	public float rearCouplerShift = 16F/16;
	public RotativePoint couplerFrontPos;
	public RotativePoint couplerRearPos;
	public RotativePoint mountPos;
	public RotativePoint dismountPosRight;
	public RotativePoint dismountPosLeft;
	protected EntityCartRider seat;
	public String riderUUID = "no_rider";
	public String label = "";
	public String placer = "unknown";
	public String brakeSound = "row:brake_cart";
	public String UUID;  //Overrides Vanilla UUID usage.
	public String frontCartUUID = "";
	public String rearCartUUID = "";
	public TileEntityTrackNormal track;
	public RoWRollingStock couplerFrontCart;
	public RoWRollingStock couplerRearCart;
	public Map<RoWRollingStock, Integer> trainData;
	public CouplerType couplerFrontType = CouplerType.NONE;
	public CouplerType couplerRearType = CouplerType.NONE;
	// public static final String[] n = new String[] {"black", "red", "green",
	// "brown", "blue", "purple", "cyan", "silver", "gray", "pink", "lime",
	// "yellow", "light_blue", "magenta", "orange", "white"};
	public static final int[] colours = new int[]{0x303030, 0xff0000, 3887386,
			5320730, 2437522, 8073150, 2651799, 0xA0A0A0, 0x606060, 14188952, 4312372,
			14602026, 6719955, 12801229, 15435844, 0xFFFFFF};
	private int mapId;

	public RoWRollingStock(World par1World){
		super(par1World);
		this.isImmuneToFire = true;
		this.ignoreFrustumCheck = RoWConfig.ignoreFrustrum;
		this.maxLabelSize = 32;
		this.needsFirstUpdate = true;
		this.riderPos = new RotativePoint(this, 0F, 0F, 0F);
		this.lightsPos = new RotativePoint(this, 0F, 0F, 0F);
		this.mountPos = new RotativePoint(this, -1.5F, 0F, 0F);
		this.couplerFrontPos = new RotativePoint(this, 0F, 0F, frontCouplerShift);
		this.couplerRearPos = new RotativePoint(this, 0F, 0F, -rearCouplerShift);
		this.dismountPosRight = new RotativePoint(this, -37F/16, 16F/16, 0F);
		this.dismountPosLeft = new RotativePoint(this, +37F/16, 16F/16, 0F);
		this.dismountLimit = 8F/16;
		this.UUID = String.valueOf(getUniqueID());
		this.health = 20;
		this.C_drag = 5F;
		this.R_const = 11.98F; //25.98 initially
		this.C_stiction = 478F;
		this.axleShifts = new float[]{2F};
		this.justTeleported = false;
		this.trainData = new HashMap<>();
		this.trainData.put(this, 1);
		mapId = RoW.stockMap.get(worldObj.isRemote ? 1 : 0).get(worldObj.provider.dimensionId).size();
		RoW.stockMap.get(worldObj.isRemote ? 1 : 0).get(worldObj.provider.dimensionId).put(mapId, this);
		//this.yOffset = -16F/16F; THIS CAUSES MASSIVE ZERO FPS LAG; DON'T USE!!!
	}

	@Override
	public void setDead(){
		super.setDead();
		RoW.stockMap.get(worldObj.isRemote ? 1 : 0).get(worldObj.provider.dimensionId).put(mapId, null);
	}

	@Override
	public void onUpdate(){
		onEntityUpdate();
	}

	@Override
	public void entityInit(){
		if(worldObj.isRemote)
			addLoopingSounds();
	}

	public void addLoopingSounds(){
		RoW.proxy.playSoundRoll(this);
		RoW.proxy.playSoundSkirr(this);
	}

	public void updateWalkableArea(){
	}

	@Override
	public void mountEntity(Entity entity){
		super.mountEntity(entity);
	}

	@Override
	public boolean interactFirst(EntityPlayer player){
		if(!worldObj.isRemote){
			if(interactFuel(player))
				return sendUpdateToClient();
			if(interactDye(player))
				return sendUpdateToClient();
			if(interactTag(player))
				return sendUpdateToClient();
			if(interactMount(player))
				return sendUpdateToClient();
		}
		return false;
	}

	public boolean interactMount(EntityPlayer player){
		if(canBeRidden() && player.ridingEntity == null && !player.isSneaking()){
			seat = new EntityCartRider(this);
			worldObj.spawnEntityInWorld(seat);
			player.mountEntity(seat);
			return true;
		}
		return false;
	}

	public boolean interactFuel(EntityPlayer player){
		ItemStack item = player.inventory.getCurrentItem();
		if(item != null){
			boolean b1 = item.getItem().equals(Items.coal)
					&& (this instanceof RoWLocomotiveSteam || this instanceof RoWTender);
			boolean b2 = item.getItem().equals(RoWItems.itemBattery) && this instanceof LocoSSW;
			if(b1 || b2){
				if(player.capabilities.isCreativeMode){
					fuel = fuelCap;
					RoW.network.sendToAll(new PacketFuel(getEntityId(), fuelCap));
					return true;
				}else{
					int itemValue = RoWConfig.coalFuelValue;
					if(this instanceof LocoSSW) itemValue = RoWConfig.batteryFuelValue;
					if(fuel + itemValue < fuelCap){
						//We can put fuel in.  Now we just need to know how much.
						if(fuel + item.stackSize*itemValue < fuelCap){
							fuel += item.stackSize*itemValue;
							player.inventory.setInventorySlotContents(player.inventory.currentItem, null);
						}else{
							int canConsumeItems = Math.min((fuelCap - fuel)/itemValue, item.stackSize);
							fuel += canConsumeItems*RoWConfig.coalFuelValue;
							item.stackSize -= canConsumeItems;
							player.inventory.setInventorySlotContents(player.inventory.currentItem, item.stackSize == 0 ? null : item);
						}
						RoW.network.sendToAll(new PacketFuel(getEntityId(), fuel));
						return true;
					}
				}
			}
		}
		return false;
	}

	public boolean interactDye(EntityPlayer player){
		ItemStack item = player.inventory.getCurrentItem();
		if(item != null && item.getItem() == Items.dye && item.stackSize > 0){
			if(player.isSneaking())
				colourSecondary = colours[item.getItemDamage()];
			else
				colourPrimary = colours[item.getItemDamage()];
			if(!player.capabilities.isCreativeMode){
				item.stackSize--;
				if(item.stackSize <= 0)
					player.inventory.setInventorySlotContents(player.inventory.currentItem, null);
			}
			return true;
		}
		return false;
	}

	public boolean interactTag(EntityPlayer player){
		ItemStack item = player.inventory.getCurrentItem();
		if(item != null && item.getItem() == Items.name_tag){
			label = item.getDisplayName().substring(0, Math.min(maxLabelSize, item.getDisplayName().length()));
			return true;
		}
		return false;
	}

	@Override
	public void onCollideWithPlayer(EntityPlayer player){
		applyEntityCollision(player);
	}

	@Override
	public boolean attackEntityFrom(DamageSource damageSource, float damage){
		super.attackEntityFrom(damageSource, damage);
		if(!this.worldObj.isRemote){
			System.out.println(damageSource.getDamageType());
			if(damageSource.getEntity() instanceof EntityPlayer
					&& !Objects.equals(damageSource.getDamageType(), "arrow")
					&& !Objects.equals(damageSource.getDamageType(), "thrown")){
				EntityPlayer entityplayer = (EntityPlayer) damageSource.getEntity();
				if(entityplayer.isSneaking()){
					if(entityplayer.capabilities.isCreativeMode){
						health = 0;
					}else if(entityplayer.getCommandSenderName().equals(this.placer)){
						health = 0;
						if(getDrops() == null){
							for(int i = 0; i < ItemRollingStock.RSEnum.values().length; i++){
								if(this.getClass().getName().equals(ItemRollingStock.RSEnum.values()[i].RSClass)){
									worldObj.spawnEntityInWorld(new EntityItem(worldObj, this.posX, this.posY, this.posZ, new ItemStack(RoWItems.itemStock, 1, i)));
								}
							}
						}else{
							worldObj.spawnEntityInWorld(new EntityItem(worldObj, this.posX, this.posY, this.posZ, this.getDrops()));
						}
					}
				}
			}else if(damageSource.isExplosion()){
				health -= damage;
				worldObj.playSoundAtEntity(this, "random.break", 1, 0.5F);
			}
			if(health <= 0){
				setDead();
				if(couplerFrontCart != null){
					if(equals(couplerFrontCart.couplerRearCart)){
						couplerFrontCart.rearCartUUID = "";
					}else{
						couplerFrontCart.frontCartUUID = "";
					}
					couplerFrontCart.sendUpdateToClient();
				}
				if(couplerRearCart != null){
					if(equals(couplerRearCart.couplerFrontCart)){
						couplerRearCart.frontCartUUID = "";
					}else{
						couplerRearCart.rearCartUUID = "";
					}
					couplerRearCart.sendUpdateToClient();
				}
				if(RoWConfig.enableDynamicLighting && hasLight){
					if(isLightOn){
						RoW.network.sendToAll(new PacketLight(getEntityId()));
					}
					isLightOn = false;
					burnLight();
				}
				return true;
			}
		}
		return false;
	}

	@Override
	public void applyEntityCollision(Entity entity){
		if(entity instanceof EntityLivingBase){
			if(!(entity.ridingEntity instanceof EntityCartRider)){
				if(projectedSpeed > 0.2){
					entity.attackEntityFrom(DamageSource.generic, (float) (projectedSpeed*50));
				}
			}
			entityCollisionReduction = 1;
		}else if(entity instanceof RoWRollingStock){
			entityCollisionReduction = 0;
		}else{
			entityCollisionReduction = 1;
		}
		super.applyEntityCollision(entity);
	}

	@Override
	public void onEntityUpdate(){
		//kill();
		//super.onEntityUpdate();
		if(needsFirstUpdate){
			needsFirstUpdate = false;
			if(worldObj.isRemote){
				RoW.network.sendToServer(new PacketRequestServerNBTData(getEntityId()));
			}else{
				updateCoupledStock(true);
				//System.out.println("Serv ID " + getUniqueID());
			}
			couplerFrontPos = new RotativePoint(this, 0F, 0F, frontCouplerShift);
			couplerRearPos = new RotativePoint(this, 0F, 0F, -rearCouplerShift);
		}
		/*String n = getCommandSenderName().substring(0, getCommandSenderName().lastIndexOf('.'));
		n = n.substring(n.lastIndexOf('.')+1);*/
		if(!worldObj.isRemote){
			if(worldObj.getTotalWorldTime()%(20*30) == 0){
				UtilSync.sync(this);
				//System.out.println(n + " 20*60");
			}else if(worldObj.getTotalWorldTime()%(20*15) == 0){
				RoW.network.sendToAll(new PacketSync(getEntityId(), (float) posX, (float) posY, (float) posZ,
						(float) motionX, (float) motionY, (float) motionZ, true));
				//System.out.println(n + " 20*30");
			}else if(worldObj.getTotalWorldTime()%(20*3) == 0){
				RoW.network.sendToAll(new PacketSync(getEntityId(), (float) posX, (float) posY, (float) posZ,
						(float) motionX, (float) motionY, (float) motionZ, false));
				//System.out.println(n + " 20*5");
			}
		}
		if(false && worldObj.isRemote){
			worldObj.spawnParticle("reddust",
					couplerFrontPos.getX(),
					couplerFrontPos.getY(),
					couplerFrontPos.getZ(), 0, 0, 0);
			worldObj.spawnParticle("smoke",
					couplerRearPos.getX(),
					couplerRearPos.getY() + 1,
					couplerRearPos.getZ(), 0, 0, 0);
		}
		UtilStock.bufferParameters(this);
		handlePortal();
		updateRotatives();
		updateWalkableArea();
		int[] currentTrackCoords = new int[]{MathHelper.floor_double(posX), MathHelper.floor_double(posY + 0.3F), MathHelper.floor_double(posZ)};
		handleTeleportation(currentTrackCoords);
		setVectors(getMasterTrackPos(currentTrackCoords), currentTrackCoords);
		projectMotion();
		applyResistance();
		if(RoWConfig.allowBufferPhysics) updateBuffers();
		updateBrakes();
		updateCouplings();
		/*if(worldObj.isRemote)
			System.out.println("cl " + String.format("%.5f, %.5f, %.5f", motionX, motionY, motionZ));
		else
			System.out.println("sv " + String.format("%.5f, %.5f, %.5f", motionX, motionY, motionZ));*/

		moveEntity(motionX, motionY, motionZ);
		checkKnock();
		for(Object collidingEntity : worldObj.getEntitiesWithinAABBExcludingEntity(this, boundingBox)){
			if(collidingEntity != riddenByEntity){
				applyEntityCollision((Entity) collidingEntity);
			}
		}
		/*float dS = (float) ((distanceWalkedModified - prevDistanceWalkedModified)*UtilStock.tick
						*Math.signum(projectedSpeed));
		if(worldObj.isRemote)
			System.out.println("cl " + dS);
		else
			System.out.println("sv " + dS);*/
		projectMotion();
		for(byte w = 0; w < wheelAngle.length; w++){
			wheelAngle[w] = (float) MathHelper.wrapAngleTo180_double(wheelAngle[w] - Math.toDegrees(projectedSpeed/wheelRadius[w]));
		}
		if(RoWConfig.enableDynamicLighting && hasLight && worldObj.isRemote){
			burnLight();
		}
		if(fuel > fuelCap)
			fuel = fuelCap;
		if(fuel < 0)
			fuel = 0;
		handleMass();
	}

	public void handleMass(){
		workingMass = bareMass + fuel/UtilStock.tonne;
	}

	public void handlePortal(){
		if(!worldObj.isRemote && worldObj instanceof WorldServer){
			worldObj.theProfiler.startSection("portal");
			MinecraftServer minecraftserver = ((WorldServer) worldObj).func_73046_m();
			int i = getMaxInPortalTime();
			if(inPortal){
				if(minecraftserver.getAllowNether()){
					if(portalCounter++ >= i){
						portalCounter = i;
						timeUntilPortal = getPortalCooldown();
						byte id = (byte) (worldObj.provider.dimensionId*-1 - 1);
						if(seat != null && seat.riddenByEntity != null){
							riderUUID = seat.riddenByEntity.getUniqueID().toString();
							Entity ridden = seat.riddenByEntity;
							seat.riddenByEntity.mountEntity(null);
							ridden.travelToDimension(id);
						}else
							riderUUID = "no_rider";
						travelToDimension(id);
					}
					inPortal = false;
				}
			}else{
				if(portalCounter > 0)
					portalCounter -= 4;
				if(portalCounter < 0)
					portalCounter = 0;
			}
			if(timeUntilPortal > 0)
				--timeUntilPortal;
			worldObj.theProfiler.endSection();
		}
	}

	public void handleTeleportation(int[] currentTrackCoords){
		if(justTeleported){
			justTeleported = false;
			byte range = 4;
			if(getMasterTrackPos(currentTrackCoords) == null){
				quitSearch:
				for(int i = currentTrackCoords[0] - range; i < currentTrackCoords[0] + range; i++){
					for(int j = currentTrackCoords[1] - range; j < currentTrackCoords[1] + range; j++){
						for(int k = currentTrackCoords[2] - range; k < currentTrackCoords[2] + range; k++){
							Block block = worldObj.getBlock(i, j, k);
							if(block instanceof BlockTrackNormal || block instanceof BlockGagTrack){
								if(getMasterTrackPos(new int[]{i, j, k}) != null){
									currentTrackCoords = new int[]{i, j, k};
									break quitSearch;
								}
							}
						}
					}
				}
			}
			if(!Objects.equals(riderUUID, "no_rider")){
				for(int i = 0; i < worldObj.loadedEntityList.size(); ++i){
					Entity entity = (Entity) worldObj.loadedEntityList.get(i);
					if(entity != null && entity.getUniqueID().toString().equals(riderUUID)){
						seat = new EntityCartRider(this);
						worldObj.spawnEntityInWorld(seat);
						entity.mountEntity(seat);
					}
				}
			}
		}
	}

	public void applyResistance(){
		float s0 = (float) Math.signum(projectedSpeed);
		float R = getResistance();
		applyForwardMotion(-1F*Math.signum(projectedSpeed)*R*UtilStock.tick2/UtilStock.tonne);
		float s1 = (float) Math.signum(projectedSpeed);
		if(track != null && (s0 != s1 || R == 0)){
			projectedSpeed = 0F;
			motionX = 0F;
			motionY = 0F;
			motionZ = 0F;
			if(!worldObj.isRemote && s0 != s1)
				UtilSync.sync(this);
			//System.out.println("RES");
		}
	}

	// since F = ma, a = F / m, a = specific resistance / tick
	/*public float getResistanceGross(){ // N
		return getResistance()*workingMass;
	}*/

	public float getResistance(){ // specific resistance, N / tonne
		return getResistanceBase() + getResistanceAddition();
	}

	// from friction in wheelset bearings
	// from wheels-rails rolling
	// from wheels sliding
	// float k = 11.98F; // replaced with R_const
	private static final float speed_cr = UtilStock.kmph2mpti(10F); // 10 km/h -> m / ti

	public float getResistanceBase(){ // N / tonne
		if(Math.abs(projectedSpeed) > speed_cr)
			return R_const + (float) (C_drag*projectedSpeed*projectedSpeed/UtilStock.tick2);
		else if(Math.abs(projectedSpeed) > 1e-3F)
			return R_const + (float) (C_stiction*(1 - Math.sqrt(Math.abs(projectedSpeed)/speed_cr)));
		return 0F;
	}

	public float getResistanceAddition(){ // N / tonne
		// gradient
		// turn
		// weather
		return getResistanceInTurn();
	}

	public float getResistanceInTurn(){ // N / tonne
		if(track != null && track.isRadial())
			return 4860/track.getRadius(); // 6860 originally
		return 0F;
	}

	public void projectMotion(){
		updateUnits();
		if(track == null) return;
		if(stockTangentY == 0){
			motionY = 0F;
		}else
			UtilStock.applyGravitation(this, 0.02f);

		projectedSpeed = motionX*stockTangentX + motionY*stockTangentY + motionZ*stockTangentZ;
		if(projectedSpeed == 0)
			return;
		double motion = Math.sqrt(motionX*motionX + motionY*motionY + motionZ*motionZ);
		double scale = Math.abs(motion/projectedSpeed);
		if(stockTangentY != 0)
			scale = 1F;
		if(false){
			projectedSpeed = UtilStock.kmph2mpti(25);
			scale = 1;
		}
		motionX = scale*projectedSpeed*stockTangentX;
		motionY = scale*projectedSpeed*stockTangentY;
		motionZ = scale*projectedSpeed*stockTangentZ;
		projectedSpeed = motionX*stockTangentX + motionY*stockTangentY + motionZ*stockTangentZ;
	}

	public void updateUnits(){
		stockTangentX = -Math.sin(Math.toRadians(rotationYaw))*Math.cos(Math.toRadians(rotationPitch));
		stockTangentZ = +Math.cos(Math.toRadians(rotationYaw))*Math.cos(Math.toRadians(rotationPitch));
		stockTangentY = +Math.sin(Math.toRadians(rotationPitch));

		double module = Math.sqrt(stockTangentX*stockTangentX
				+ stockTangentY*stockTangentY
				+ stockTangentZ*stockTangentZ);
		double scale = 1D/module;
		stockTangentX *= scale;
		stockTangentZ *= scale;
		stockTangentY *= scale;
	}

	public void updateRotatives(){
		riderPos.onUpdate();
		lightsPos.onUpdate();
		couplerFrontPos.onUpdate();
		couplerRearPos.onUpdate();
		mountPos.onUpdate();
		dismountPosRight.onUpdate();
		dismountPosLeft.onUpdate();
	}

	public static final float brakeConst = 8F;
	public static final float brakeError = 1e-5F;

	public void updateBrakes(){
		if(isBrakeOn){
			//Map<RoWRollingStock, Integer> trainData = getStockInTrain();
			float trainMass = 0;
			for(RoWRollingStock stock : trainData.keySet()){
				trainMass += stock.workingMass;
			}
			double motion = 0D;
			projectMotion();
			if(projectedSpeed > brakeError){
				motion = -Math.min(1F/(brakeConst*projectedSpeed*trainMass), projectedSpeed);
			}else if(projectedSpeed < -brakeError){
				motion = -Math.max(1F/(brakeConst*projectedSpeed*trainMass), projectedSpeed);
			}
			/*for(RoWRollingStock stock : trainData.keySet()){
				stock.applyForwardMotion(motion*trainData.get(stock));
			}*/
			for(Map.Entry<RoWRollingStock, Integer> entry : trainData.entrySet()){
				entry.getKey().applyForwardMotion(motion*entry.getValue());
			}
		}

		if(!isBrakeOn && brakeStage == brakeStageMax && this instanceof IRSCompressor)
			((IRSCompressor) this).bleed(30F);
		if(isBrakeOn && brakeStage < brakeStageMax)
			brakeStage++;
		else if(!isBrakeOn && brakeStage > 0)
			brakeStage--;
	}

	public static final float bufferConst = 0.01F;

	public void updateBuffers(){
		//String s0 = couplerFrontCart == null ? "null" : couplerFrontCart.getLastNameLetters(5);
		//String s1 = couplerRearCart == null ? "null" : couplerRearCart.getLastNameLetters(5);
		/*if(worldObj.isRemote)
			System.out.println("cl: " + getLastNameLetters(5) + ": front: " + s0 + ", rear: " + s1);
		else
			System.out.println("sv: " + getLastNameLetters(5) + ": front: " + s0 + ", rear: " + s1);*/
		for(Map.Entry<Integer, RoWRollingStock> entry :
				RoW.stockMap.get(worldObj.isRemote ? 1 : 0).get(worldObj.provider.dimensionId).entrySet()){
			RoWRollingStock stock = entry.getValue();
			if(stock != null && stock != this /*&& stock != couplerFrontCart && stock != couplerRearCart*/){
				updateUnits();
				stock.updateUnits();
				/*if(getLastNameLetters(5).equals("8ece9")){
					System.out.println("lol");
				}*/
				/*if(worldObj.isRemote)
					System.out.println("cl, " + getLastNameLetters(5) + " collides with " + stock.getLastNameLetters(5));
				else
					System.out.println("s, " + getLastNameLetters(5) + " collides with " + stock.getLastNameLetters(5));
				*/
				float dx = 0;
				float dz = 0;
				// dist. from that cart front coupler to this cart
				float df1 = (float) Math.hypot(stock.couplerFrontPos.getX() - posX,
						stock.couplerFrontPos.getZ() - posZ);
				// dist. from that cart rear coupler to this cart
				float dr1 = (float) Math.hypot(stock.couplerRearPos.getX() - posX,
						stock.couplerRearPos.getZ() - posZ);
				// dist. from this cart front coupler to that cart
				float df2 = (float) Math.hypot(couplerFrontPos.getX() - stock.posX,
						couplerFrontPos.getZ() - stock.posZ);
				// dist. from this cart rear coupler to that cart
				float dr2 = (float) Math.hypot(couplerRearPos.getX() - stock.posX,
						couplerRearPos.getZ() - stock.posZ);

				//float i1 = (float) (workingMass * projectedSpeed);
				//float i2 = (float) (stock.workingMass * stock.projectedSpeed);
				//float i = 0F;
				if(df2 < dr2){ // if this cart front buffer
					if(df1 < frontCouplerShift){ // if other cart front buffer
						dx = -couplerFrontPos.getX() + stock.couplerFrontPos.getX();
						dz = -couplerFrontPos.getZ() + stock.couplerFrontPos.getZ();
						//i = i1 - i2;
					}
					if(dr1 < frontCouplerShift){ // if other cart rear buffer
						dx = -couplerFrontPos.getX() + stock.couplerRearPos.getX();
						dz = -couplerFrontPos.getZ() + stock.couplerRearPos.getZ();
						//i = i1 + i2;
					}
				}else{ // if this cart rear buffer
					if(df1 < rearCouplerShift){ // if other cart front buffer
						dx = -couplerRearPos.getX() + stock.couplerFrontPos.getX();
						dz = -couplerRearPos.getZ() + stock.couplerFrontPos.getZ();
						//i = i1 + i2;
					}
					if(dr1 < rearCouplerShift){ // if other cart rear buffer
						dx = -couplerRearPos.getX() + stock.couplerRearPos.getX();
						dz = -couplerRearPos.getZ() + stock.couplerRearPos.getZ();
						//i = i1 - i2;
					}
				}
				//System.out.println(String.format("dx %.3f, dz %.3f", dx, dz));
				/*if(worldObj.isRemote)
					System.out.println(String.format("cl, dx %.3f, dz %.3f", dx, dz));
				else
					System.out.println(String.format("sv, dx %.3f, dz %.3f", dx, dz));*/
				if(!(dx == 0 && dz == 0)){
					float hypot = (float) Math.hypot(dx, dz);
					if(hypot < 2.75F){ // preventing from trains on parallel lane
						/*if(couplingModeOn && stock.couplingModeOn)
							applyEntityCollision(stock);
						else*/
						//System.out.println("COLLISION");
						/*if(worldObj.isRemote)
							System.out.println("cl, " + getLastNameLetters(5) + " collides with " + stock.getLastNameLetters(5));
						else
							System.out.println("sv, " + getLastNameLetters(5) + " collides with " + stock.getLastNameLetters(5));
						*/
						addVelocity(bufferConst*dx, 0, bufferConst*dz);
						/*float nx = dx/hypot;
						float nz = dz/hypot;
						float ix = nx * i;
						float iz = nz * i;*/
						//addVelocity(i*nx/workingMass, 0, i*nz/workingMass);
						//stock.addVelocity(j*nx/stock.workingMass, 0, j*nz/stock.workingMass);*/
						/*float nx = dx/hypot;
						float nz = dz/hypot;
						float vx = (float) (stock.motionX - motionX);
						float vz = (float) (stock.motionZ - motionZ);
						float dot = vx*nx + vz*nz;
						float rest = 1F;
						float j = (-(1 + rest)*dot)/((1F/workingMass) + (1F/stock.workingMass));
						addVelocity(-j*nx/workingMass, 0, -j*nz/workingMass);
						stock.addVelocity(j*nx/stock.workingMass, 0, j*nz/stock.workingMass);*/
						//addVelocity(bufferConst*dx, 0, bufferConst*dz);
						//System.out.println("" + Math.hypot(dx, dz));
						//System.out.println(String.format("dx %.3f, dz %.3f", dx, dz));
					}
				}
			}
		}
	}

	private static final float rigidity = 0.005F;
	private static final float damping = 0.08F;
	private static final float freeDistance = 0.25F;
	private static final float breakingStretch = 3.5F;

	public void updateCoupledStock(boolean force){
		boolean flag = false;
		if(force || couplerFrontCart == null && !frontCartUUID.equals("")
				|| couplerRearCart == null && !rearCartUUID.equals("")){
			for(int i = 0; i < worldObj.loadedEntityList.size(); ++i){
				Entity entity = (Entity) worldObj.loadedEntityList.get(i);
				if(entity instanceof RoWRollingStock){
					if(((RoWRollingStock) entity).UUID.equals(frontCartUUID)){
						couplerFrontCart = (RoWRollingStock) entity;
						flag = true;
					}else if(((RoWRollingStock) entity).UUID.equals(rearCartUUID)){
						couplerRearCart = (RoWRollingStock) entity;
						flag = true;
					}
				}
			}
		}
		if(frontCartUUID.equals("")){
			couplerFrontCart = null;
			if(force && !worldObj.isRemote)
				System.out.println(getLastNameLetters(5) + " could not load the front car!");
		}
		if(rearCartUUID.equals("")){
			couplerRearCart = null;
			if(force && !worldObj.isRemote)
				System.out.println(getLastNameLetters(5) + " could not load the rear car!");
		}
		if(flag){
			updateTrain();
		}
		if(force && !worldObj.isRemote){
			UtilSync.sync(this);
		}
	}

	public void updateCouplings(){
		updateCoupledStock(false);
		float currentDistance = 0F;
		float idealDistance = 0F;
		float stretch = 0F;
		double damper = 0F;
		if(couplerFrontPos != null){
			if(couplerFrontCart != null){
				currentDistance = (float) Math.hypot(this.posX - couplerFrontCart.posX, this.posZ - couplerFrontCart.posZ);
				if(this.equals(couplerFrontCart.couplerRearCart)){
					idealDistance = couplerFrontPos.getRelZ() - couplerFrontCart.couplerRearPos.getRelZ();
					stretch = currentDistance - idealDistance;
					//damper = (stretch > 0) ? 0 : (projectedSpeed - couplerFrontCart.projectedSpeed)*damping;
					damper = (projectedSpeed - couplerFrontCart.projectedSpeed)*damping;
				}else if(this.equals(couplerFrontCart.couplerFrontCart)){
					idealDistance = couplerFrontPos.getRelZ() + couplerFrontCart.couplerFrontPos.getRelZ();
					stretch = currentDistance - idealDistance;
					//damper = (stretch > 0) ? 0 : (projectedSpeed + couplerFrontCart.projectedSpeed)*damping;
					damper = (projectedSpeed + couplerFrontCart.projectedSpeed)*damping;
				}
				if(Math.abs(stretch) < freeDistance)
					stretch = 0;
				if(allowBreakingCouplings && Math.abs(stretch) > couplingBreakingStretch){
					if(!worldObj.isRemote){
						if(this.equals(couplerFrontCart.couplerFrontCart)){
							couplerFrontCart.frontCartUUID = "";
							couplerFrontCart.couplerFrontCart = null;
						}else if(this.equals(couplerFrontCart.couplerRearCart)){
							couplerFrontCart.rearCartUUID = "";
							couplerFrontCart.couplerRearCart = null;
						}
						couplerFrontCart.sendUpdateToClient();
						couplerFrontCart = null;
						frontCartUUID = "";
						sendUpdateToClient();
						playSound("row:coupler_break", 4F, 1F);
					}else{
						String msg = StatCollector.translateToLocal("row.msg.coupler_broke");
						FMLClientHandler.instance().getClient().thePlayer.addChatComponentMessage(
								new ChatComponentText(msg));
					}
				}else if(Math.signum(stretch) > 0 || !RoWConfig.allowBufferPhysics)
					applyForwardMotion(rigidity*stretch - damper);
			}
		}

		if(couplerRearPos != null){
			if(couplerRearCart != null){
				currentDistance = (float) Math.hypot(posX - couplerRearCart.posX, this.posZ - couplerRearCart.posZ);
				if(this.equals(couplerRearCart.couplerRearCart)){
					idealDistance = -this.couplerRearPos.getRelZ() + -couplerRearCart.couplerRearPos.getRelZ();
					stretch = currentDistance - idealDistance;
					//damper = (stretch > 0) ? 0 : (projectedSpeed + couplerRearCart.projectedSpeed)*damping;
					damper = (projectedSpeed + couplerRearCart.projectedSpeed)*damping;
				}else if(this.equals(couplerRearCart.couplerFrontCart)){
					idealDistance = -couplerRearPos.getRelZ() + couplerRearCart.couplerFrontPos.getRelZ();
					stretch = currentDistance - idealDistance;
					//damper = (stretch > 0) ? 0 : (projectedSpeed - couplerRearCart.projectedSpeed)*damping;
					damper = (projectedSpeed - couplerRearCart.projectedSpeed)*damping;
				}
				if(Math.abs(stretch) < freeDistance)
					stretch = 0;
				if(allowBreakingCouplings && Math.abs(stretch) > couplingBreakingStretch){
					if(!worldObj.isRemote){
						if(this.equals(couplerRearCart.couplerFrontCart)){
							couplerRearCart.frontCartUUID = "";
							couplerRearCart.couplerFrontCart = null;
						}else if(this.equals(couplerRearCart.couplerRearCart)){
							couplerRearCart.rearCartUUID = "";
							couplerRearCart.couplerRearCart = null;
						}
						couplerRearCart.sendUpdateToClient();
						rearCartUUID = "";
						couplerRearCart = null;
						sendUpdateToClient();
						playSound("row:coupler_break", 4F, 1F);
					}else{
						String msg = StatCollector.translateToLocal("row.msg.coupler_broke");
						FMLClientHandler.instance().getClient().thePlayer.addChatComponentMessage(
								new ChatComponentText(msg));
					}
				}else if(Math.signum(stretch) > 0 || !RoWConfig.allowBufferPhysics)
					applyForwardMotion(-(rigidity*stretch + damper));
			}
		}
	}

	public int[] getMasterTrackPos(int[] currentPos){
		//Get block below stock and see if it's a rail
		Block blockLevel = worldObj.getBlock(currentPos[0], currentPos[1], currentPos[2]);
		Block blockBottom = worldObj.getBlock(currentPos[0], currentPos[1] - 1, currentPos[2]);

		if(!(blockLevel instanceof BlockGagTrack || blockLevel instanceof BlockTrackNormal)){
			//Block wasn't a rail.  Check again 1 block lower in case we're on a slope.
			if(!(blockBottom instanceof BlockGagTrack || blockBottom instanceof BlockTrackNormal)){
				//Stock not on rail.
				if(track != null){
					if(track.isArc() || track.isLane() || onSwitchSiding && track.isSwitchByType()){
						//Train was on curve previous tick.  Check surrounding blocks to find tile.
						//Needed as block gaps are present between curves which cause stock to think they're not on a rail.
						for(byte i = -1; i <= 1; ++i){
							for(byte j = -1; j <= 1; ++j){
								blockLevel = worldObj.getBlock(currentPos[0] + i, currentPos[1], currentPos[2] + j);
								if(blockLevel instanceof BlockGagTrack || blockLevel instanceof BlockTrackNormal){
									int[] trackPos = RoW.getTrackManager(worldObj).getMasterTrackPos(new int[]{currentPos[0] + i, currentPos[1], currentPos[2] + j});
									if(trackPos != null){
										TileEntityTrackNormal tile = ((TileEntityTrackNormal) worldObj.getTileEntity(trackPos[0], trackPos[1], trackPos[2]));
										if(tile != null){
											track = tile;
											return trackPos;
										}
									}
								}
							}
						}
					}
					track = null;
				}
				track = null;
				motionX *= 0.15;
				motionZ *= 0.15;
				UtilStock.applyGravitation(this, 1f);
				return null;
			}
		}

		if(RoW.getTrackManager(worldObj) != null){
			int[] posLevel = RoW.getTrackManager(worldObj).getMasterTrackPos(new int[]{currentPos[0], currentPos[1], currentPos[2]});
			int[] posBottom = RoW.getTrackManager(worldObj).getMasterTrackPos(new int[]{currentPos[0], currentPos[1] - 1, currentPos[2]});
			if(posLevel != null){
				return posLevel;
			}else if(posBottom != null){
				return posBottom;
			}else{
				if(worldObj.isRemote){
					if(dataCooldown == 0){
						dataCooldown = 20;
						RoW.network.sendToServer(new PacketRequestTrackData());
					}else{
						--dataCooldown;
					}
				}
			}
		}
		return null;
	}

	public void setVectors(int[] masterTrackCoords, int[] currentPos){
		if(currentPos != null){
			for(int x = currentPos[0] - 1; x <= currentPos[0] + 1; x++){
				for(int z = currentPos[2] - 1; z <= currentPos[2] + 1; z++){
					worldObj.notifyBlockChange(x, currentPos[1], z, worldObj.getBlock(x, currentPos[1], z));
				}
			}
		}
		if(masterTrackCoords != null && currentPos != null){
			TileEntity te = worldObj.getTileEntity(masterTrackCoords[0], masterTrackCoords[1], masterTrackCoords[2]);
			if(te != null && te instanceof TileEntityTrackNormal){
				track = (TileEntityTrackNormal) te;
				track.hasTrain = true;
				track.cooldown = 60;
				tangent = getTangent(track, masterTrackCoords, currentPos);

				/*if(worldObj.isRemote)
					System.out.println("cl " + String.format("%.3f, %.3f, %.3f", tangent[0], tangent[1], tangent[2]));
				else
					System.out.println("sv " + String.format("%.3f, %.3f, %.3f", tangent[0], tangent[1], tangent[2]));
*/
				float pitchAngle = (float) MathHelper.wrapAngleTo180_double(Math.toDegrees(Math.atan(tangent[2])));
				float trackAngle = (float) MathHelper.wrapAngleTo180_double(Math.toDegrees(Math.atan2(tangent[1], tangent[0])) - 90F);
				float deltaAngle = MathHelper.wrapAngleTo180_float(rotationYaw - trackAngle);
				if(Math.abs(deltaAngle) > 90F){
					setRotation(MathHelper.wrapAngleTo180_float(trackAngle - 180F), -pitchAngle);
				}else{
					setRotation(trackAngle, pitchAngle);
				}
				if(rotationYaw > 90 && prevRotationYaw < -90)
					prevRotationYaw += 360F;
				else if(rotationYaw < -90 && prevRotationYaw > 90)
					prevRotationYaw -= 360F;
				/*if(worldObj.isRemote)
					System.out.println("cl " + String.format("%.3f, %.3f, %.3f", motionX, motionY, motionZ));
				else
					System.out.println("sv " + String.format("%.3f, %.3f, %.3f", motionX, motionY, motionZ));
*/
			}
		}
		/*if(currentPos != null && track == null){
			//Block block = worldObj.getBlock(currentPos[0], currentPos[1], currentPos[2]);
			//if(!(block instanceof BlockAir)){
				motionX *= 0.7;
				motionZ *= 0.7;
			//}
		}*/
	}

	public final float stockRaise = 7F/16;

	public double[] getTangent(TileEntityTrackNormal track, int[] masterPos, int[] currentPos){
		// System.out.println("TANG");
		setPosition(posX, track.yCoord + stockRaise, posZ); // height correction for all types of track
		int direction = worldObj.getBlockMetadata(track.xCoord, track.yCoord, track.zCoord) & 3;
		int[] stTg = RotationHelper.rotateXZByDir(0, 1, direction);
		float distSq = 0F;
		boolean isOnSpacer = true;
		if(track.isArc() || track.isLane() || track.isSwitchByType()){
			float[] vector = RotationHelper.rotateXZByDir(0, 1F, direction);
			vector[0] += track.xCoord + 0.5F;
			vector[1] += track.zCoord + 0.5F;
			distSq = (float) ((posX - vector[0])*(posX - vector[0])
					+ (posZ - vector[1])*(posZ - vector[1]));
			float flag = (float) (posZ - vector[1]);
			if(direction == 1)
				flag = -(float) (posX - vector[0]);
			else if(direction == 2)
				flag = -(float) (posZ - vector[1]);
			else if(direction == 3)
				flag = (float) (posX - vector[0]);
			isOnSpacer = flag < 0;
			onSwitchSiding = !isOnSpacer && onSwitchSiding; // if on spacer, siding = false, else siding = siding
			//System.out.println("spacer " + isOnSpacer);
			if(isOnSpacer){ // we're on spacer
				onSwitchSiding = track.activated;
			}else{
				if(distSq > 13.5F*13.5F){ // if we're coming from the wide side
					onSwitchSiding = currentPos[0] != masterPos[0] && currentPos[2] != masterPos[2];
				}else{ // we're running on blades
					track.activated = onSwitchSiding;
				}
			}
		}
		// straight pieces
		if(track.isStraight()){
			if(direction == 0 || direction == 2)
				setPosition(track.xCoord + 0.5F, track.yCoord + stockRaise, posZ);
			else
				setPosition(posX, track.yCoord + stockRaise, track.zCoord + 0.5F);
			return new double[]{stTg[0], stTg[1], 0D};
		}
		// flat crossing
		if(track.type == 2){
			setPosition(posX, track.yCoord + stockRaise, posZ);
			return new double[]{stockTangentX, stockTangentZ, 0D};
		}
		// diagonal
		if(track.type == 4 || track.type == 5){
			double angle = Math.toRadians((worldObj.getBlockMetadata(track.xCoord, track.yCoord, track.zCoord) & 3)*90D - 45D);
			float[] centre = {track.xCoord + 0.5F, track.zCoord + 0.5F};
			float[] project = GeomHelper.projectD2L(centre[0], centre[1], (float) Math.tan(angle), (float) posX, (float) posZ);
			setPosition(project[0], track.yCoord + stockRaise, project[1]);
			return new double[]{Math.cos(angle), Math.sin(angle), 0F};
		}
		// slopes
		if(track.isSlope()){
			double gradient = 1D/(track.type == 6 ? 12D : (25D*(track.type - 6)));
			double zenith = Math.atan(gradient);
			double cos = Math.cos(zenith);
			float shiftZ = -0.5F;
			float[] vec = RotationHelper.rotateXZByDir(0, shiftZ, direction);
			vec[0] += track.xCoord + 0.5F - posX;
			vec[1] += track.zCoord + 0.5F - posZ;
			float dist = (float) Math.sqrt(vec[0]*vec[0] + vec[1]*vec[1]);
			float elevation = (float) (dist*gradient + stockRaise);
			if(direction == 0 || direction == 2){
				setPosition(track.xCoord + 0.5F, track.yCoord + elevation, posZ);
			}else{
				setPosition(posX, track.yCoord + elevation, track.zCoord + 0.5F);
			}
			return new double[]{stTg[0]*cos, stTg[1]*cos, Math.sin(zenith)};
		}
		// turns and switches
		if(track.isRadial()){
			float mirror = (track.type & 1) == 0 ? 1 : -1;
			double radius = track.getRadius();
			double shiftZ = -0.15F; // -0.5F;
			double shiftX = mirror*radius;
			double[] vector = RotationHelper.rotateXZByDir(shiftX, shiftZ, direction);
			vector[0] += track.xCoord + 0.5F;
			vector[1] += track.zCoord + 0.5F;
			double radiusAngle = Math.atan2(vector[1] - posZ, vector[0] - posX);
			if(isOnSpacer){ // we're on spacer
				onSwitchSiding = track.activated;
				if(direction == 0 || direction == 2)
					setPosition(track.xCoord + 0.5F, track.yCoord + stockRaise, posZ);
				else
					setPosition(posX, track.yCoord + stockRaise, track.zCoord + 0.5F);
				return new double[]{stTg[0], stTg[1], 0F};
			}else{
				if(distSq < 15.5F*15.5F){ // we're running on blades
					track.activated = onSwitchSiding;
				}else{ // if we're coming from the wide side
					onSwitchSiding = currentPos[0] != masterPos[0] && currentPos[2] != masterPos[2];
				}
				if(track.isArc() || track.isLane() || onSwitchSiding && track.isSwitchByType()){
					setPosition(vector[0] + Math.cos(radiusAngle)*-radius,
							track.yCoord + stockRaise, vector[1] + Math.sin(radiusAngle)*-radius);
					return new double[]{-Math.sin(radiusAngle), Math.cos(radiusAngle), 0F};
				}else{
					return new double[]{stTg[0], stTg[1], 0F};
				}
			}
		}
		return tangent;
	}

	public void burnLight(){
		if(isLightOn){
			wasLightOnLastTick = true;
			int x = MathHelper.floor_double(lightsPos.getX());
			int y = MathHelper.floor_double(lightsPos.getY());
			int z = MathHelper.floor_double(lightsPos.getZ());
			if(x != lastLightPosX || y != lastLightPosY || z != lastLightPosZ){
				worldObj.updateLightByType(EnumSkyBlock.Block, lastLightPosX, lastLightPosY, lastLightPosZ);
				worldObj.setLightValue(EnumSkyBlock.Block, x, y, z, 15);
				worldObj.updateLightByType(EnumSkyBlock.Block, x, y + 1, z);
				worldObj.updateLightByType(EnumSkyBlock.Block, x, y - 1, z);
				lastLightPosX = x;
				lastLightPosY = y;
				lastLightPosZ = z;
			}
		}else{
			if(wasLightOnLastTick){
				wasLightOnLastTick = false;
				worldObj.setLightValue(EnumSkyBlock.Block, lastLightPosX, lastLightPosY, lastLightPosZ, 0);
				for(int i = -2; i < 3; i++){
					for(int j = -2; j < 3; j++){
						for(int k = -2; k < 3; k++){
							worldObj.updateLightByType(EnumSkyBlock.Block, lastLightPosX + i, lastLightPosY + j, lastLightPosZ + k);
						}
					}
				}
			}
			lastLightPosX = lastLightPosY = lastLightPosZ = 0;
		}
	}

	public boolean canBeRidden(){
		return true;
	}

	public boolean canMount(){
		return false;
	}

	public boolean canDismount(){
		return true;
	}

	@Override
	public boolean canRiderInteract(){
		return false;
	}

	@Override
	public double getMountedYOffset(){
		return 0;
	}

	@Override
	public boolean canBeCollidedWith(){
		return true;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void setPositionAndRotation2(double x, double y, double z, float yaw, float pitch, int par9){
		// This method causes nothing but problems.
		// Blame the stupid entity tracking system.
	}

	public void applyForwardMotion(double v){
		addVelocity(stockTangentX*v, stockTangentY*v, stockTangentZ*v);
	}

	public void updateTrain(){
		trainData = getStockInTrain();
		for(RoWRollingStock stock : trainData.keySet()){
			stock.trainData = stock.getStockInTrain();
		}
	}

	public Map<RoWRollingStock, Integer> getStockInTrain(){
		Map<RoWRollingStock, Integer> stockMap = new HashMap<RoWRollingStock, Integer>();
		RoWRollingStock cart = this;
		int currentDir = 1;
		boolean goneForwards = false;
		stockMap.put(this, currentDir);

		while(true){
			if(cart.couplerRearCart != null && !cart.couplerRearCart.isDead){
				if(!stockMap.containsKey(cart.couplerRearCart)){
					if(!cart.equals(cart.couplerRearCart.couplerFrontCart)){
						currentDir *= -1;
					}
					cart = cart.couplerRearCart;
					stockMap.put(cart, currentDir);
					continue;
				}
			}
			if(cart.couplerFrontCart != null && !cart.couplerFrontCart.isDead){
				if(!stockMap.containsKey(cart.couplerFrontCart)){
					if(!cart.equals(cart.couplerFrontCart.couplerRearCart)){
						currentDir *= -1;
					}
					cart = cart.couplerFrontCart;
					stockMap.put(cart, currentDir);
					continue;
				}
			}
			if(!goneForwards){
				goneForwards = true;
				cart = this;
				continue;
			}else{
				return stockMap;
			}
		}
	}

	public boolean sendUpdateToClient(){
		if(!worldObj.isRemote){
			NBTTagCompound nbttagcompound = new NBTTagCompound();
			writeToNBT(nbttagcompound);
			RoW.network.sendToAll(new PacketSendClientNBTData(getEntityId(), nbttagcompound));
			return true;
		}
		return false;
	}

	public ItemStack getDrops(){
		return null; //new ItemStack(RoWItems.itemStock, 1);
	}

	protected void checkKnock(){
		if(worldObj.isRemote) return;
		int i = MathHelper.floor_double(this.posX);
		int j = MathHelper.floor_double(this.posY);
		int k = MathHelper.floor_double(this.posZ);
		Block block = this.worldObj.getBlock(i, j, k);
		float distanceWalked = distanceWalkedOnStepModified/0.6F;
		if(distanceWalked > nextKnockDistance
				&& (block instanceof BlockTrackNormal || block instanceof BlockGagTrack)){
			if(axleSelector >= axleShifts.length){
				nextKnockDistance = distanceWalked + railLength;
				axleSelector = 0;
			}else{
				nextKnockDistance = distanceWalked + axleShifts[axleSelector];
				axleSelector++;
			}
			playKnock();
		}
	}

	protected void playKnock(){
		playSound("row:wheelset_knock", 0.5F, 1F);
	}

	// playStepSound
	@Override
	protected void func_145780_a(int x, int y, int z, Block block){
	}

	public String getLastNameLetters(int n){
		return getUniqueID().toString().substring(getUniqueID().toString().length() - n);
	}

	@Override
	public void copyDataFrom(Entity from, boolean flag){
		NBTTagCompound nbttagcompound = new NBTTagCompound();
		from.writeToNBT(nbttagcompound);
		this.readFromNBT(nbttagcompound);
		this.timeUntilPortal = from.timeUntilPortal;
		this.teleportDirection = from.getTeleportDirection();
		this.justTeleported = true;
		this.needsFirstUpdate = true;
	}

	@Override
	public void readFromNBT(NBTTagCompound tag){
		super.readFromNBT(tag);
		onSwitchSiding = tag.getBoolean("switched");
		isLightOn = tag.getBoolean("isLightOn");
		isBrakeOn = tag.getBoolean("isBrakeOn");
		brakeStage = tag.getByte("brakeStage");
		modified = tag.getByte("mod");
		colourPrimary = tag.getInteger("colour");
		colourSecondary = tag.getInteger("colour2");
		fuel = tag.getInteger("fuel");
		health = tag.getFloat("health");
		placer = tag.getString("placer");
		label = tag.getString("label");
		UUID = tag.getString("UUID");
		riderUUID = tag.getString("riderUUID");
		frontCartUUID = tag.getString("frontCartUUID");
		rearCartUUID = tag.getString("rearCartUUID");
		if(this instanceof IRSReverseD3)
			((IRSReverseD3) this).setReverse(IRSReverseD3.EnumReserveP3.values()[tag.getByte("reverseP3")]);
		if(this instanceof IRSRegulatorD5)
			((IRSRegulatorD5) this).setRegulator(IRSRegulatorD5.EnumRegulatorP5.values()[tag.getByte("regulatorP5")]);
		if(this instanceof IRSRegulatorA){
			((IRSRegulatorA) this).setRegulator(tag.getInteger("regulatorA"));
			((IRSRegulatorA) this).setIsRegulatorZeroed(tag.getBoolean("regulatorA_isZeroed"));
		}
		if(this instanceof IRSCompressor){
			((IRSCompressor) this).setPressure(tag.getFloat("compressorPressure"));
			((IRSCompressor) this).setTriggered(tag.getBoolean("compressorTriggered"));
		}
		//updateCoupledStock(true);
		updateTrain();
	}

	@Override
	public void writeToNBT(NBTTagCompound tag){
		super.writeToNBT(tag);
		//tag.setBoolean("force");
		tag.setBoolean("switched", onSwitchSiding);
		tag.setBoolean("isLightOn", isLightOn);
		tag.setBoolean("isBrakeOn", isBrakeOn);
		tag.setByte("brakeStage", brakeStage);
		tag.setByte("mod", modified);
		tag.setInteger("colour", colourPrimary);
		tag.setInteger("colour2", colourSecondary);
		tag.setInteger("fuel", fuel);
		tag.setFloat("health", this.health);
		tag.setString("placer", placer);
		tag.setString("label", label);
		tag.setString("UUID", UUID);
		tag.setString("riderUUID", riderUUID);
		tag.setString("frontCartUUID", frontCartUUID);
		tag.setString("rearCartUUID", rearCartUUID);
		if(this instanceof IRSReverseD3)
			tag.setByte("reverseP3", (byte) ((IRSReverseD3) this).getReverse().ordinal());
		if(this instanceof IRSRegulatorD5)
			tag.setByte("regulatorP5", (byte) ((IRSRegulatorD5) this).getRegulator().ordinal());
		if(this instanceof IRSRegulatorA){
			tag.setInteger("regulatorA", ((IRSRegulatorA) this).getRegulator());
			tag.setBoolean("regulatorA_isZeroed", ((IRSRegulatorA) this).getIsRegulatorZeroed());
		}
		if(this instanceof IRSCompressor){
			tag.setFloat("compressorPressure", ((IRSCompressor) this).getPressure());
			tag.setBoolean("compressorTriggered", ((IRSCompressor) this).getTriggered());
		}
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound tag){
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound tag){
	}

	public enum CouplerType{
		NONE(0F, 0F, 0F), CHER(1F/16F, 12F/16, 3F/16), BnC_RUSS(1.5F/16F, 12F/16, 9F/16), LT_Ov(1.5F/16F, 12F/16, 9F/16);

		public final float plate2beam; // distance between buffer plate and buffer beam
		public final float height;
		// TODO width
		public final float maxDist;

		CouplerType(float d, float p, float h){
			this.maxDist = d;
			this.plate2beam = p;
			this.height = h;
		}

		public final float getMaxDist(){
			return this.maxDist;
		}
	}

	@SideOnly(Side.CLIENT)
	public boolean isInRangeToRenderDist(double distanceSq){
		//double d1 = this.boundingBox.getAverageEdgeLength();
		//d1 *= 64.0D*this.renderDistanceWeight;
		return distanceSq < 16*16*16*16;
	}
}
