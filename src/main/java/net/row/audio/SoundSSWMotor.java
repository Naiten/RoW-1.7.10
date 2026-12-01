package net.row.audio;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.util.ResourceLocation;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.plugin.IRSRegulatorD5;
import net.row.stock.loco.LocoSSW;

@SideOnly(Side.CLIENT)
public class SoundSSWMotor extends MovingSound{
	private final RoWRollingStock loco;
	private float pitchTarget;
	private float volumeTarget;
	private final float volumeCap;

	public SoundSSWMotor(LocoSSW loco){
		super(new ResourceLocation("row:ssw_motor"));
		this.loco = loco;
		volume = 0.001F;
		field_147663_c = 1F; // pitch
		repeat = true;
		field_147665_h = 0; // repeat delay
		volumeCap = 0.61F;
	}

	public void update(){
		if(loco.isDead)
			donePlaying = true;
		else{
			xPosF = (float) loco.posX;
			yPosF = (float) loco.posY;
			zPosF = (float) loco.posZ;
			if(((IRSRegulatorD5) loco).getRegulator() != null && ((IRSRegulatorD5) loco).getRegulator() != IRSRegulatorD5.EnumRegulatorP5.STOP){
				volumeTarget = volumeCap;
				pitchTarget = 1F + 0.75F*(((IRSRegulatorD5) loco).getRegulator().ordinal() - 1F)/4F;
			}else{
				volumeTarget = 0F;
				pitchTarget = 1F;
			}

			if(loco.fuel <= 0)
				volumeTarget = 0F;

			if(volume < volumeTarget - 0.06F)
				volume += 0.03F;
			else if(volume > volumeTarget + 0.06F)
				volume -= 0.03F;
			else
				volume = volumeTarget;

			if(field_147663_c < pitchTarget - 0.02F)
				field_147663_c += 0.01F;
			else if(field_147663_c > pitchTarget + 0.02F)
				field_147663_c -= 0.01F;
			else
				field_147663_c = pitchTarget;
		}
	}
}