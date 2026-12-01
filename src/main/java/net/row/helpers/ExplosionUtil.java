package net.row.helpers;

import net.minecraft.entity.Entity;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class ExplosionUtil{

	public Explosion createExplosion(World world, Entity entity, double x, double y, double z, float strength, boolean doSmoke){
		return newExplosion(world, entity, x, y, z, strength, false, doSmoke);
	}

	public Explosion newExplosion(World world, Entity entity, double x, double y, double z, float strength, boolean doFlame, boolean doSmoke){
		Explosion explosion = new Explosion(world, entity, x, y, z, strength);
		explosion.isFlaming = doFlame;
		explosion.isSmoking = doSmoke;
		if(net.minecraftforge.event.ForgeEventFactory.onExplosionStart(world, explosion)) return explosion;
		explosion.doExplosionA();
		explosion.doExplosionB(true);
		return explosion;
	}
}
