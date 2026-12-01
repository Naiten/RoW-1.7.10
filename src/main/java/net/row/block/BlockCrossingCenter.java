package net.row.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;

public class BlockCrossingCenter extends BlockCrossingBase{

	public BlockCrossingCenter(){
		super();
		this.setBlockName("row.blockCrossingCenter");
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(int side, int meta){
		if(meta < 8){
			return centerIcon;
		}else{
			return super.getIcon(side, meta);
		}
	}
}
