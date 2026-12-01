package net.row.renderer.stock;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.row.registry.RoWConfig;
import net.row.renderer.util.RenderUtils;
import net.row.stock.UtilStock;
import net.row.stock.core.RoWLocomotive;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.core.RoWTender;
import net.row.stock.core.plugin.IRSCompressor;
import net.row.stock.loco.LocoYer;

public abstract class RoWRenderRollingStock extends Render{

	@Override
	protected ResourceLocation getEntityTexture(Entity entity){
		return null;
	}

	abstract void render(RoWRollingStock stock, float dx, float dy, float dz, float yaw, float pitch, float partialTick);

	@Override
	public void doRender(Entity entity, double dx, double dy, double dz, float vanillaYaw, float partialTick){
		entity.worldObj.theProfiler.startSection("rollingStockRender");
		float yaw = entity.prevRotationYaw +
				MathHelper.wrapAngleTo180_float(entity.rotationYaw - entity.prevRotationYaw)*partialTick;
		float pitch = entity.prevRotationPitch +
				MathHelper.wrapAngleTo180_float(entity.rotationPitch - entity.prevRotationPitch)*partialTick;
		render((RoWRollingStock) entity, (float) dx, (float) dy, (float) dz, yaw, pitch, partialTick);
		if(RoWConfig.drawDebug)
			renderOverheadDebugInfo((RoWRollingStock) entity, (float) dx, (float) dy, (float) dz);

		entity.worldObj.theProfiler.endSection();
	}

	private void renderOverheadDebugInfo(RoWRollingStock stock, float dx, float dy, float dz){
		RenderUtils.renderOverhead(stock, String.format("...%s", stock.getLastNameLetters(5)), 45F/16F, dx, dy, dz);
		if(RoWConfig.useMHP)
			RenderUtils.renderOverhead(stock, String.format("%.1f mi/h", UtilStock.mpti2miph((float) stock.projectedSpeed)), 40F/16F, dx, dy, dz);
		else
			RenderUtils.renderOverhead(stock, String.format("%.1f km/h", UtilStock.mpti2kmph((float) stock.projectedSpeed)), 40F/16F, dx, dy, dz);
		RenderUtils.renderOverhead(stock, String.format("%.3f, %.3f, %.3f", stock.stockTangentX, stock.stockTangentY, stock.stockTangentZ), 35F/16F, dx, dy, dz);
		RenderUtils.renderOverhead(stock, String.format("%.2f / %.2f t", stock.workingMass, stock.bareMass), 30F/16F, dx, dy, dz);
		if(stock instanceof RoWLocomotive || stock instanceof RoWTender)
			RenderUtils.renderOverhead(stock, String.format("%.3f / %.3f teu", stock.fuel/1000F, stock.fuelCap/1000F), 25F/16F, dx, dy, dz);
		if(stock instanceof LocoYer)
			RenderUtils.renderOverhead(stock, String.format("%.3f / %.3f teu", ((LocoYer) stock).tankFuel/1000F, ((LocoYer) stock).tankFuelCap/1000F), 20F/16F, dx, dy, dz);
		if(stock instanceof IRSCompressor)
			RenderUtils.renderOverhead(stock, String.format("%.2f / %.2f kPa", ((IRSCompressor) stock).getPressure(), ((IRSCompressor) stock).getPressureCap()), 20F/16F, dx, dy, dz);

	}
}
