package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;

public class BlockCrossingHalf extends BlockCrossingBase{

	public BlockCrossingHalf(){
		super();
		this.setBlockName("row.blockCrossingHalf");
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(int side, int meta){
		if(meta < 8){
			return sideIcon;
		}else{
			return super.getIcon(side, meta);
		}
	}
}
