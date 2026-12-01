package net.row.renderer.armour;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.IModelCustom;
import net.row.registry.RoWItems;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderCap extends ModelBiped{
	IModelCustom cap;
	IModelCustom brodie;
	ResourceLocation txEngineer;
	ResourceLocation txArmy;
	ResourceLocation txBrodie;

	public RenderCap(){
		super();
		this.cap = AdvancedModelLoader.loadModel(new ResourceLocation("row", "models/armour/cap_rus_eng.obj"));
		this.brodie = AdvancedModelLoader.loadModel(new ResourceLocation("row", "models/armour/cap_brodie.obj"));
		this.txEngineer = new ResourceLocation("row", "textures/armour/cap_rus_eng.png");
		this.txArmy = new ResourceLocation("row", "textures/armour/cap_en_arm.png");
		this.txBrodie = new ResourceLocation("row", "textures/armour/cap_brodie.png");
	}

	@Override
	public void render(Entity entity, float time, float armsLegs, float p_78088_3_, float headAngleY, float headAngleX, float p_78088_7_){
		if(entity instanceof EntityPlayer){
			GL11.glPushMatrix();
			GL11.glRotatef(-90F + headAngleY, 0F, 1F, 0F);
			if(entity.isSneaking()){
				GL11.glTranslatef(0.0F, 0.0625F, 0.0F);
			}
			GL11.glRotatef(-headAngleX, 0F, 0F, 1F);
			GL11.glRotatef(180F, 1F, 0F, 0F);
			if(((EntityPlayer) entity).inventory.armorInventory[3].getItem() == RoWItems.itemSuitRusEngCap){
				Minecraft.getMinecraft().getTextureManager().bindTexture(txEngineer);
				cap.renderAll();
			}else if(((EntityPlayer) entity).inventory.armorInventory[3].getItem() == RoWItems.itemSuitEnArmyCap){
				Minecraft.getMinecraft().getTextureManager().bindTexture(txArmy);
				cap.renderAll();
			}else if(((EntityPlayer) entity).inventory.armorInventory[3].getItem() == RoWItems.itemSuitBrodie){
				Minecraft.getMinecraft().getTextureManager().bindTexture(txBrodie);
				brodie.renderAll();
			}
			GL11.glPopMatrix();
		}
	}
}