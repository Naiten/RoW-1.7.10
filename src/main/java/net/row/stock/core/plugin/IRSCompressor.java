package net.row.stock.core.plugin;

public interface IRSCompressor{
	// Everything is in kPa
	float getPressureCap();

	float getPressure();

	void setPressure(float p);

	float getTriggerPressure();

	boolean getTriggered();

	void setTriggered(boolean t);

	default void feed(float dp){
		setPressure(getPressure() + dp);
		if(getPressure() > getPressureCap())
			setPressure(getPressureCap());
	}

	default void bleed(float dp){
		setPressure(getPressure() - dp);
		if(getPressure() < 0F)
			setPressure(0f);
	}

	default void runCompressor(boolean flag, float dp){
		if(getPressure() < getTriggerPressure()){
			setTriggered(true);
		}
		if(flag && getTriggered()){
			feed(dp);
			if(getPressure() >= getPressureCap()){
				setPressure(getPressureCap());
				setTriggered(false);
			}
		}
	}
}
