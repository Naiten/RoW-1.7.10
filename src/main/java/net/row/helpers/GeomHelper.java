package net.row.helpers;

public class GeomHelper{
	public static float[] projectD2L(float x0, float y0, float k, float xm, float ym){
		if(Math.abs(k) < 1E-10)
			return new float[]{xm, y0};
		else if(Math.abs(k) > 5E3)
			return new float[]{x0, ym};
		else{
			float b0 = y0 - k*x0;
			float b1 = ym + 1/k*xm;
			float x = (b1 - b0)/(k + 1/k);
			return new float[]{x, k*x + b0};
		}
	}
}
