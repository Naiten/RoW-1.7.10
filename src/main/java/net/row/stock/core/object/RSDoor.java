package net.row.stock.core.object;

public class RSDoor{
	boolean opened;
	byte stage;
	byte stagePrev;
	final byte stageMax;

	public RSDoor(byte stageMax){
		this(stageMax, (byte) 0, false);
	}

	public RSDoor(byte stageMax, byte stage, boolean opened){
		this.stageMax = stageMax;
		this.stage = stage;
		this.stagePrev = stage;
		this.opened = opened;
	}

	public boolean tryTrigger(){
		if(stage == 0 || stage == stageMax){
			forceTrigger();
			return true;
		}
		return false;
	}

	public void forceTrigger(){
		opened = !opened;
	}

	public void onUpdate(){
		stagePrev = stage;
		if(opened)
			if(stage < stageMax)
				stage++;
			else
				stage = stageMax;
		else if(stage > 0)
			stage--;
		else
			stage = 0;
	}

	public boolean isFullyOpened(){
		return opened && stage == stageMax;
	}

	public boolean isFullyClosed(){
		return !opened && stage == 0;
	}

	public boolean isOpened(){
		return opened;
	}

	public byte getStage(){
		return stage;
	}

	public float getStage(float partialTick){
		return stagePrev + (stage - stagePrev)*partialTick;
	}

	public float getStageRelative(float partialTick){
		return getStage(partialTick)/stageMax;
	}
}
