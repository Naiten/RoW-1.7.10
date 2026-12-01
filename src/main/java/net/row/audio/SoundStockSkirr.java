package net.row.audio;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.util.ResourceLocation;
import net.row.stock.core.RoWRollingStock;

@SideOnly(Side.CLIENT)
public class SoundStockSkirr extends MovingSound{
	private final RoWRollingStock stock;
	private float speed;
	private final float speedCap;
	private final float volumeCap;

	public SoundStockSkirr(RoWRollingStock stock){
		super(new ResourceLocation("row:stock_skirr"));
		this.stock = stock;
		volume = 0.001F;
		field_147663_c = 1F; // pitch
		repeat = true;
		field_147665_h = 0; // repeat delay
		speedCap = 0.27F;
		volumeCap = 0.23F;
	}

	public void update(){
		if(stock.isDead)
			donePlaying = true;
		else{
			xPosF = (float) stock.posX;
			yPosF = (float) stock.posY;
			zPosF = (float) stock.posZ;
			speed = (float) Math.abs(stock.projectedSpeed);
			if(speed >= 1e-3F)
				if(speed < speedCap)
					volume = volumeCap*(speed/speedCap);
				else
					volume = volumeCap;
			else
				volume = 0F;
		}
	}
}