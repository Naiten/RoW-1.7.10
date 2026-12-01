package net.row.renderer.tileentity;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.row.registry.RoWConfig;

public class RenderTrackGag extends TileEntitySpecialRenderer{
	@Override
	public void renderTileEntityAt(TileEntity te, double dx, double dy, double dz, float p_147500_8_){
		if(RoWConfig.drawBoxes)
			RendererTrackNormal.renderTrackBox(dx, dy, dz, 0xFFFFFFFF);
	}
}
