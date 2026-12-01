package net.row.stock.core.plugin;

public interface IRSReverseD3{
	EnumReserveP3 getReverse();

	void setReverse(EnumReserveP3 state);

	enum EnumReserveP3{
		BACKWARD(),
		NEUTRAL(),
		FORWARD();

		public boolean canGoUp(){
			return !(this == FORWARD);
		}

		public boolean canGoDown(){
			return !(this == BACKWARD);
		}

		public EnumReserveP3 goUp(){
			return (this == BACKWARD) ? NEUTRAL : FORWARD;
		}

		public EnumReserveP3 goDown(){
			return (this == FORWARD) ? NEUTRAL : BACKWARD;
		}
	}
}
