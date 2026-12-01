package net.row.handlers;

import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.row.container.RSContainerCrafting;
import net.row.container.RSContainerSmelting;
import net.row.container.specific.ContainerNTV;
import net.row.container.specific.ContainerTub;
import net.row.gui.GuiRSCrafting;
import net.row.gui.GuiRSFurnace;
import net.row.gui.specific.GuiNTV;
import net.row.gui.specific.GuiTub;
import net.row.stock.cart.CartCaboose;
import net.row.stock.cart.CartCherepanovTub;
import net.row.stock.cart.CartNTV;

public class HandlerGUI implements IGuiHandler{

	@Override
	public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z){
		Entity entity = world.getEntityByID(ID);
		if(entity instanceof CartCherepanovTub){
			return new ContainerTub(player.inventory, (CartCherepanovTub) entity);
		}else if(entity instanceof CartNTV){
			return new ContainerNTV(player.inventory, (CartNTV) entity);
		}else if(entity instanceof CartCaboose){
			if(y == -1)
				return new RSContainerSmelting(player.inventory, (CartCaboose) entity);
			if(y == -2)
				return new RSContainerCrafting(player.inventory, (CartCaboose) entity);
		}/*else if(entity instanceof CartBobber){
		}*/
		return null;
	}

	@Override
	public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z){
		Entity entity = world.getEntityByID(ID);
		if(entity instanceof CartCherepanovTub){
			return new GuiTub(player.inventory, (CartCherepanovTub) entity);
		}else if(entity instanceof CartNTV){
			return new GuiNTV(player.inventory, (CartNTV) entity);
		}else if(entity instanceof CartCaboose){
			if(y == -1)
				return new GuiRSFurnace(player.inventory, (CartCaboose) entity);
			if(y == -2)
				return new GuiRSCrafting(player.inventory, (CartCaboose) entity);
		}/*else if(entity instanceof CartBobber){
			return new GuiRSCrafting(player.inventory, (CartBobber)entity);
		}*/
		return null;
	}
}