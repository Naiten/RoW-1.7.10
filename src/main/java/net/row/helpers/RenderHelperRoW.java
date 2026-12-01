package net.row.helpers;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraftforge.client.model.obj.*;

public class RenderHelperRoW{
	private static float radius = 0F;
	private static float azimuth = 0F;
	private static float centre_u = 0F;
	private static float centre_v = 0F;
	private static final float mapping_factor = 0.98F;

	/**
	 * Rotates given model about Y axis and renders it with given texture.
	 * Args: model, angle (degrees), icon, tessellator.
	 */
	public static void renderRT(WavefrontObject model, float angle, float x, float y, float z, IIcon icon, Tessellator tessellator){
		for(GroupObject group : model.groupObjects){
			for(Face face : group.faces){
				Vertex normal = face.faceNormal;
				tessellator.setNormal(normal.x, normal.y, normal.z);
				centre_u = centre_v = 0F;
				for(TextureCoordinate coordinate : face.textureCoordinates){
					centre_u += coordinate.u;
					centre_v += coordinate.v;
				}
				centre_u /= face.textureCoordinates.length;
				centre_v /= face.textureCoordinates.length;
				for(int i = 0; i < face.vertices.length; i++){
					Vertex vertex = face.vertices[i];
					float xx = (x + vertex.x);
					float yy = (y + vertex.y);
					float zz = (z + vertex.z);
					radius = (float) Math.sqrt(xx*xx + zz*zz);
					azimuth = (float) (Math.atan2(zz, xx));
					TextureCoordinate coordinate = face.textureCoordinates[i];
					tessellator.addVertexWithUV(
							radius*Math.cos(azimuth + Math.toRadians(angle)),
							yy,
							radius*Math.sin(azimuth + Math.toRadians(angle)),
							(icon == null?0:icon.getInterpolatedU((centre_u + (coordinate.u - centre_u)*mapping_factor)*16)),
							(icon == null?0:icon.getInterpolatedV((centre_v + (coordinate.v - centre_v)*mapping_factor)*16)));
				}
			}
		}
	}
}