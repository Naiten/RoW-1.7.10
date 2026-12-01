package net.row.helpers;

public class RotationHelper{

	public static int[] rotateXZByDir(int x, int z, int dir){
		if(dir == 0){
			return new int[]{x, z};
		}else if(dir == 1){
			return new int[]{-z, x};
		}else if(dir == 2){
			return new int[]{-x, -z};
		}else{
			return new int[]{z, -x};
		}
	}

	public static double[] rotateXZByDir(double x, double z, int dir){
		if(dir == 0){
			return new double[]{x, z};
		}else if(dir == 1){
			return new double[]{-z, x};
		}else if(dir == 2){
			return new double[]{-x, -z};
		}else{
			return new double[]{z, -x};
		}
	}

	public static float[] rotateXZByDir(float x, float z, int dir){
		if(dir == 0){
			return new float[]{x, z};
		}else if(dir == 1){
			return new float[]{-z, x};
		}else if(dir == 2){
			return new float[]{-x, -z};
		}else{
			return new float[]{z, -x};
		}
	}

	public static int oppositeDir(int dir){
		switch(dir){
			case 0:
				return 2;
			case 1:
				return 3;
			case 2:
				return 0;
			default:
				return 1;
		}
	}
}
