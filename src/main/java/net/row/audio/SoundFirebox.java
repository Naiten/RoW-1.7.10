package net.row.audio;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.util.ResourceLocation;
import net.row.stock.core.RoWLocomotiveSteam;

@SideOnly(Side.CLIENT)
public class SoundFirebox extends MovingSound{
	private final RoWLocomotiveSteam loco;

	public SoundFirebox(RoWLocomotiveSteam loco){
		super(new ResourceLocation("row:firebox_idle"));
		this.loco = loco;
		volume = 0.001F;
		field_147663_c = 1F; // pitch
		repeat = true;
		field_147665_h = 0; // repeat delay
	}

	public void update(){
		if(loco.isDead)
			donePlaying = true;
		else{
			xPosF = (float) loco.posX;
			yPosF = (float) loco.posY;
			zPosF = (float) loco.posZ;
			if(loco.fuel > 0)
				volume = volume < 0.3F ? volume + 0.001F : 0.3F;
			else
				volume = volume > 0 ? volume - 0.001F : 0F;
		}
	}
}