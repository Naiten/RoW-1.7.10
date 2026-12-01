package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;

public class BlockCrossingFull extends BlockCrossingBase{

	public BlockCrossingFull(){
		super();
		setBlockName("row.blockCrossingFull");
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(int side, int meta){
		if(meta < 8){
			return rampIcon;
		}else{
			return super.getIcon(side, meta);
		}
	}
}
