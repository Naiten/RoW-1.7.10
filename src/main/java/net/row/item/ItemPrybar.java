package net.row.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.RoWRollingStock.CouplerType;

import java.util.List;

public class ItemPrybar extends Item{
	private boolean wasFirstCouplerFront;
	private RoWRollingStock firstCart;
	private String chatMsg = "";

	public ItemPrybar(){
		super();
		maxStackSize = 1;
		setUnlocalizedName("row.prybar");
		setTextureName("row:prybar");
		setFull3D();
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer player, List list, boolean flag){
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.prybar.1"));
		list.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("row.tooltip.prybar.2"));
	}

	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side, float dx, float dy, float dz){
		if(!player.worldObj.isRemote){
			firstCart = null;
			player.addChatComponentMessage(new ChatComponentTranslation("row.msg.prybar.clear"));
			world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		}
		return true;
	}

	@Override
	public boolean onLeftClickEntity(ItemStack stack, EntityPlayer player, Entity entity){
		player.worldObj.playSoundAtEntity(player, "random.break", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		if(!player.worldObj.isRemote && entity instanceof RoWRollingStock){
			if(firstCart == null){
				firstCart = (RoWRollingStock) entity;
				float dist_front = dist_p2l(firstCart.couplerFrontPos.getX(), firstCart.couplerFrontPos.getZ(), (float) player.posX, (float) player.posZ, player.rotationYaw + 90);
				float dist_rear = dist_p2l(firstCart.couplerRearPos.getX(), firstCart.couplerRearPos.getZ(), (float) player.posX, (float) player.posZ, player.rotationYaw + 90);
				wasFirstCouplerFront = dist_front < dist_rear;
				if(wasFirstCouplerFront ? firstCart.couplerFrontType.equals(RoWRollingStock.CouplerType.NONE) : firstCart.couplerRearType.equals(RoWRollingStock.CouplerType.NONE)){
					player.addChatComponentMessage(new ChatComponentTranslation("row.msg.prybar.no_coupler"));
					firstCart = null;
				}else{
					chatMsg = StatCollector.translateToLocal("row.msg.prybar.couple_pre")
							+ " " + (wasFirstCouplerFront ?
							StatCollector.translateToLocal("row.msg.prybar.front").toLowerCase() :
							StatCollector.translateToLocal("row.msg.prybar.rear").toLowerCase())
							+ " " + StatCollector.translateToLocal("row.msg.prybar.couple_suf");
					player.addChatComponentMessage(new ChatComponentText(chatMsg));
				}
			}else{
				RoWRollingStock cart = (RoWRollingStock) entity;
				if(cart.equals(firstCart)){
					firstCart = null;
					chatMsg = StatCollector.translateToLocal("row.msg.prybar.release_pre")
							+ " " + (wasFirstCouplerFront ?
							StatCollector.translateToLocal("row.msg.prybar.front").toLowerCase() :
							StatCollector.translateToLocal("row.msg.prybar.rear")).toLowerCase()
							+ " " + StatCollector.translateToLocal("row.msg.prybar.release_suf");
					player.addChatComponentMessage(new ChatComponentText(chatMsg));
					if(wasFirstCouplerFront){
						cart.frontCartUUID = "";
						if(cart.couplerFrontCart != null){
							if(cart.couplerFrontCart.frontCartUUID.equals(cart.UUID)){
								cart.couplerFrontCart.frontCartUUID = "";
							}else if(cart.couplerFrontCart.rearCartUUID.equals(cart.UUID)){
								cart.couplerFrontCart.rearCartUUID = "";
							}
							cart.couplerFrontCart.updateCoupledStock(true);
							cart.couplerFrontCart.updateTrain();
							cart.couplerFrontCart.sendUpdateToClient();
							cart.couplerFrontCart = null;
						}
					}else{
						cart.rearCartUUID = "";
						if(cart.couplerRearCart != null){
							if(cart.couplerRearCart.frontCartUUID.equals(cart.UUID)){
								cart.couplerRearCart.frontCartUUID = "";
							}else if(cart.couplerRearCart.rearCartUUID.equals(cart.UUID)){
								cart.couplerRearCart.rearCartUUID = "";
							}
							cart.couplerRearCart.updateCoupledStock(true);
							cart.couplerRearCart.updateTrain();
							cart.couplerRearCart.sendUpdateToClient();
							cart.couplerRearCart = null;
						}
					}
					cart.updateCoupledStock(true);
					cart.updateTrain();
					cart.sendUpdateToClient();
				}else{
					float dist_front = dist_p2l(cart.couplerFrontPos.getX(), cart.couplerFrontPos.getZ(), (float) player.posX, (float) player.posZ, player.rotationYaw + 90);
					float dist_rear = dist_p2l(cart.couplerRearPos.getX(), cart.couplerRearPos.getZ(), (float) player.posX, (float) player.posZ, player.rotationYaw + 90);
					float dx = wasFirstCouplerFront ? firstCart.couplerFrontPos.getX() : firstCart.couplerRearPos.getX();
					float dz = wasFirstCouplerFront ? firstCart.couplerFrontPos.getZ() : firstCart.couplerRearPos.getZ();
					dx -= dist_front < dist_rear ? cart.couplerFrontPos.getX() : cart.couplerRearPos.getX();
					dz -= dist_front < dist_rear ? cart.couplerFrontPos.getZ() : cart.couplerRearPos.getZ();
					float d = (float) Math.hypot(dx, dz);
					CouplerType firstCoupler = wasFirstCouplerFront ? firstCart.couplerFrontType : firstCart.couplerRearType;
					CouplerType secondCoupler = dist_front > dist_rear ? cart.couplerRearType : cart.couplerFrontType;
					if(firstCoupler != secondCoupler){
						player.addChatComponentMessage(new ChatComponentTranslation("row.msg.prybar.mismatch"));
						firstCart = null;
						return true;
					}else if(d > 3){
						chatMsg = (dist_front < dist_rear ?
								StatCollector.translateToLocal("row.msg.prybar.front") :
								StatCollector.translateToLocal("row.msg.prybar.rear"))
								+ " " + StatCollector.translateToLocal("row.msg.prybar.distance");

						player.addChatComponentMessage(new ChatComponentText(chatMsg));
						firstCart = null;
						return true;
					}

					boolean canCouple = true;
					if(wasFirstCouplerFront && firstCart.couplerFrontCart != null){
						canCouple = false;
					}else if(!wasFirstCouplerFront && firstCart.couplerRearCart != null){
						canCouple = false;
					}else if(dist_front < dist_rear && cart.couplerFrontCart != null){
						canCouple = false;
					}else if(dist_front >= dist_rear && cart.couplerRearCart != null){
						canCouple = false;
					}

					if(!canCouple){
						player.addChatComponentMessage(new ChatComponentTranslation("row.msg.prybar.occupied"));
						firstCart = null;
						return true;
					}

					if(wasFirstCouplerFront){
						firstCart.frontCartUUID = cart.UUID;
					}else{
						firstCart.rearCartUUID = cart.UUID;
					}
					if(dist_front < dist_rear){
						cart.frontCartUUID = firstCart.UUID;
					}else{
						cart.rearCartUUID = firstCart.UUID;
					}
					player.addChatComponentMessage(new ChatComponentTranslation("row.msg.prybar.done"));
					cart.updateCoupledStock(true);
					cart.updateTrain();
					cart.sendUpdateToClient();
					firstCart.updateCoupledStock(true);
					firstCart.updateTrain();
					firstCart.sendUpdateToClient();
					firstCart = null;
				}
			}
			return true;
		}
		return false;
	}

	public float dist_p2l(float mx, float mz, float qx, float qz, float angle){
		float k = (float) Math.tan(Math.toRadians(angle));
		float k1 = (float) Math.tan(Math.toRadians(angle + 90F));
		float b = (qz - k*qx);
		float b1 = (mz - k1*mx);
		float hx = (b - b1)/(k1 - k);
		float hz = k*hx + b;
		return (float) Math.sqrt((hx - mx)*(hx - mx) + (hz - mz)*(hz - mz));
	}
}
