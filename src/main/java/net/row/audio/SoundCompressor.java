package net.row.audio;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.util.ResourceLocation;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.plugin.IRSCompressor;
import net.row.stock.loco.LocoSSW;

@SideOnly(Side.CLIENT)
public class SoundCompressor extends MovingSound{
	private final RoWRollingStock loco;
	private float pitchTarget;
	private float volumeTarget;
	private final float volumeCap;

	public SoundCompressor(LocoSSW loco){
		super(new ResourceLocation("row:compressor"));
		this.loco = loco;
		volume = 0.001F;
		field_147663_c = 1F; // pitch
		repeat = true;
		field_147665_h = 0; // repeat delay
		volumeCap = 0.15F;
	}

	public void update(){
		if(loco.isDead)
			donePlaying = true;
		else{
			xPosF = (float) loco.posX;
			yPosF = (float) loco.posY;
			zPosF = (float) loco.posZ;
			if(((IRSCompressor) loco).getTriggered())
				volumeTarget = volumeCap;
			else
				volumeTarget = 0F;

			if(loco.fuel <= 0)
				volumeTarget = 0F;

			if(volume < volumeTarget - 0.13F)
				volume += 0.06F;
			else if(volume > volumeTarget + 0.13F)
				volume -= 0.06F;
			else
				volume = volumeTarget;
		}
	}
}