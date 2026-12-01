package net.row.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.row.ProxyClient;

public class ItemRoWArmour extends ItemArmor{
	private final String texture;
	private final int id;

	public ItemRoWArmour(int id, String txName){
		super(ItemArmor.ArmorMaterial.CLOTH, 0, id==4?1:id);
		this.id = id;
		maxStackSize = 1;
		texture = txName;
	}

	@Override
	public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type){
		return "row:textures/armour/" + texture + ".png";
	}

	@Override
	@SideOnly(Side.CLIENT)
	public ModelBiped getArmorModel(EntityLivingBase entityLiving, ItemStack stackArmour, int armorSlot){
		ModelBiped armourModel = null;
		if(stackArmour != null){
			if(stackArmour.getItem() instanceof ItemArmor){
				if(((ItemArmor) stackArmour.getItem()).armorType == 0){
					return ProxyClient.renderCap;
				}
				switch(id){
					case 1: armourModel = ProxyClient.armourShirt; break;
					case 2: armourModel = ProxyClient.armourPants; break;
					case 3: armourModel = ProxyClient.armourBoots; break;
					case 4: armourModel = ProxyClient.armourCoat; break;
				}
				if(armourModel != null){
					ItemStack stackHeld = ((EntityPlayer) entityLiving).inventory.getCurrentItem();
					armourModel.heldItemRight = stackHeld != null ? 1 : 0;
					armourModel.isSneak = entityLiving.isSneaking();
					if(stackHeld != null && ((EntityPlayer) entityLiving).getItemInUseCount() > 0){
						EnumAction enumaction = stackHeld.getItemUseAction();
						if(enumaction == EnumAction.block){
							armourModel.heldItemRight = 3;
						}else if(enumaction == EnumAction.bow){
							armourModel.aimedBow = true;
						}
					}
				}
			}
		}
		return armourModel;
	}

	@Override
	public int getColor(ItemStack par1ItemStack){
		return 0xFFFFFF;
	}

	@Override
	public int getColorFromItemStack(ItemStack itemStack, int par2){
		return 0xFFFFFF;
	}

	@SideOnly(Side.CLIENT)
	public boolean requiresMultipleRenderPasses(){
		return false;
	}
}
