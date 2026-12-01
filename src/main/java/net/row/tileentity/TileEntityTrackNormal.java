package net.row.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.row.RoW;

public class TileEntityTrackNormal extends TileEntity{
	public int type = -1;
	public byte state = 0;
	public byte progress = 0;
	public float turntableProgress = 0;
	public boolean activated = false;
	public boolean prevActivated = false;
	public boolean hasSwitchmotor = false;
	public boolean hasTrain = false;
	public byte cooldown = 0;

	public boolean canUpdate(){
		return true;
	}

	/*public boolean canCurveConverge(TileEntityTrackNormal e){
		if(!(isArc() || isLane() || isSwitchByType())) return false;
		if(!(e.isArc() || e.isLane() || e.isSwitchByType())) return false;

		if(isArcLeft() && e.isArcRight() || isArcRight() && e.isArcLeft()) return true;
		if(isLaneLeft() && e.isLaneRight() || isLaneRight() && e.isLaneLeft()) return true;

		return false;
	}*/

	public boolean isStraight(){
		return type == 0 || type == 1 || type == 33;
	}

	public boolean isSlope(){
		return type >= 6 && type <= 8;
	}

	public boolean isRadial(){
		return isArc() || isLane() || isSwitchByType();
	}

	public float getRadius(){
		if(isRadial()){
			if(type == 9 || type == 10 || type == 15 || type == 16) // 30 m arc & switch
				return 31.695F;
			if(type == 11 || type == 12 || type == 17 || type == 18) // 60 m arc & switch
				return 63.08F;
			if(type == 13 || type == 14 || type == 19 || type == 20) // 90 m arc & switch
				return 89.6375F;
			if(type == 21 || type == 22 || type == 27 || type == 28) // parallel x1
				return 62.0352F;
			if(type == 23 || type == 24 || type == 29 || type == 30) // parallel x2
				return 59.9031F;
			if(type == 25 || type == 26 || type == 31 || type == 32) // parallel x3
				return 62.4609F;
		}
		return Float.POSITIVE_INFINITY;
	}

	/* ---------- ARC ---------- */
	public boolean isArc(){
		return type >= 9 && type <= 14;
	}
/*

	public boolean isArcLeft(){
		return type == 10 || type == 12 || type == 14;
	}

	public boolean isArcRight(){
		return type == 9 || type == 11 || type == 13;
	}
*/

	/* ---------- Lane ---------- */
	public boolean isLane(){
		return type >= 21 && type <= 26;
	}
/*

	public boolean isLaneLeft(){
		return type == 28 || type == 30 || type == 32;
	}

	public boolean isLaneRight(){
		return type == 27 || type == 29 || type == 31;
	}
*/

	/* ---------- Sw. Circular ---------- */
	public boolean isSwitchCircular(){
		return type >= 15 && type <= 20;
	}
/*

	public boolean isSwitchCircularLeft(){
		return type == 16 || type == 18 || type == 20;
	}

	public boolean isSwitchCircularRight(){
		return type == 15 || type == 17 || type == 19;
	}
*/

	/* ---------- Sw. Parallel---------- */
	public boolean isSwitchParallel(){
		return type >= 27 && type <= 32;
	}

	public boolean isSwitchByType(){
		return isSwitchCircular() || isSwitchParallel();
	}

	public boolean isSwitchBySize(){
		return isSwitch1() || isSwitch2();
	}

	public boolean isSwitch1(){
		return type == 15 || type == 16;
	}

	public boolean isSwitch2(){
		return type >= 17 && type <= 20 || type >= 27 && type <= 32;
	}

	public boolean isTurntable(){
		return type == 16;
	}

	@Override
	public void updateEntity(){
		if(cooldown > 0)
			cooldown--;
		else{
			hasTrain = false;
			RoW.getTrackManager(worldObj).updateTrack(worldObj, new int[]{xCoord, yCoord, zCoord});
		}
		if(!(isSwitchBySize() || isTurntable())) return;
		if(activated){
			if(progress < 10){
				progress++;
			}else{
				progress = 10;
			}
		}else{
			if(progress > 0){
				progress--;
			}else{
				progress = 0;
			}
		}

		if(type == 16){
			float angle = MathHelper.wrapAngleTo180_float(state*45F);
			turntableProgress = MathHelper.wrapAngleTo180_float(turntableProgress);
			float d = MathHelper.wrapAngleTo180_float(angle - turntableProgress);
			if(Math.abs(angle - turntableProgress) < 0.5){
				turntableProgress = angle;
			}else{
				turntableProgress += 0.5F*Math.signum(d);
			}
		}
		if(hasSwitchmotor && (activated && !prevActivated
				|| !activated && prevActivated)){
			worldObj.playSound(xCoord, yCoord, zCoord, "row:switchmotor", 1F, 1F, false);
		}
		prevActivated = activated;
	}

	@Override
	public void writeToNBT(NBTTagCompound par1NBTTagCompound){
		super.writeToNBT(par1NBTTagCompound);
		par1NBTTagCompound.setInteger("mid", type);
		par1NBTTagCompound.setByte("state", state);
		par1NBTTagCompound.setFloat("trt", turntableProgress);
		par1NBTTagCompound.setBoolean("act", activated);
		par1NBTTagCompound.setBoolean("motor", hasSwitchmotor);
	}

	@Override
	public void readFromNBT(NBTTagCompound par1NBTTagCompound){
		super.readFromNBT(par1NBTTagCompound);
		this.type = par1NBTTagCompound.getInteger("mid");
		this.state = par1NBTTagCompound.getByte("state");
		this.turntableProgress = par1NBTTagCompound.getFloat("trt");
		this.activated = par1NBTTagCompound.getBoolean("act");
		this.hasSwitchmotor = par1NBTTagCompound.getBoolean("motor");
	}

	@Override
	@SideOnly(Side.CLIENT)
	public AxisAlignedBB getRenderBoundingBox(){
		return INFINITE_EXTENT_AABB;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public double getMaxRenderDistanceSquared(){
		return 65536.0D;
	}

	@Override
	public Packet getDescriptionPacket(){
		NBTTagCompound nbtTag = new NBTTagCompound();
		this.writeToNBT(nbtTag);
		return new S35PacketUpdateTileEntity(this.xCoord, this.yCoord, this.zCoord, 1, nbtTag);
	}

	@Override
	public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity packet){
		readFromNBT(packet.func_148857_g());
	}
}