package net.row.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.*;
import net.minecraft.world.World;
import net.row.RoW;
import net.row.stock.cart.CartNT;
import net.row.stock.cart.CartNTV;
import net.row.stock.core.RoWLocomotiveSteam;
import net.row.stock.core.RoWRollingStock;
import net.row.stock.loco.LocoYer;
import net.row.tileentity.TileEntityTrackNormal;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class ItemRollingStock extends Item{
	@SideOnly(Side.CLIENT)
	private IIcon[] ico;

	public int countRS = RSEnum.values().length;

	public ItemRollingStock(){
		super();
		setHasSubtypes(true);
		setMaxDamage(0);
		maxStackSize = 1;
		setUnlocalizedName("row.stock");
	}

	@Override
	public String getUnlocalizedName(ItemStack stack){
		return "item.row.stock." + RSEnum.values()[MathHelper.clamp_int(stack.getItemDamage(), 0, countRS - 1)].name;
	}

	@SideOnly(Side.CLIENT)
	public void getSubItems(Item par1, CreativeTabs par2CreativeTabs, List par3List){
		for(RSEnum en : RSEnum.values()) par3List.add(new ItemStack(par1, 1, en.ordinal()));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerIcons(IIconRegister par1IconRegister){
		ico = new IIcon[countRS];
		for(RSEnum en : RSEnum.values())
			ico[en.ordinal()] = par1IconRegister.registerIcon("row:" + en.name);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIconFromDamage(int damage){
		return this.ico[MathHelper.clamp_int(damage, 0, countRS - 1)];
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemStack, EntityPlayer entityPlayer, List list, boolean flag){
		RSEnum en = itemStack.getItemDamage() < RSEnum.values().length ? RSEnum.values()[itemStack.getItemDamage()] : RSEnum.values()[0];

		if((en.type == RSEnum.RSType.LOCO_STEAM || en.type == RSEnum.RSType.LOCO_ELECTRIC)
				&& !en.formula.isEmpty()){
			String formula = StatCollector.translateToLocal("row.rs_formulas." + en.formula);
			formula = formula + " " + StatCollector.translateToLocal("row.rs_types." + en.type);
			if(formula.length() > 0)
				list.add("" + EnumChatFormatting.GRAY + formula);
		}

		String country = StatCollector.translateToLocal("row.countries." + en.country);
		if(country.length() > 0)
			list.add("" + EnumChatFormatting.GRAY + country);

		String meta = StatCollector.translateToLocal("row.rs_meta." + en.name);
		if(meta.length() > 0)
			list.add("" + EnumChatFormatting.GRAY + meta);

		list.add("" + EnumChatFormatting.GRAY + en.year);
	}

	@Override
	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side, float xOffset, float yOffset, float zOffSet){
		if(world.isRemote){
			return false;
		}
		int rid = -1;
		int rsid = itemStack.getItemDamage();
		int[] blockCoords = RoW.getTrackManager(world).getMasterTrackPos(new int[]{x, y, z});
		if(blockCoords != null){
			TileEntity te = world.getTileEntity(blockCoords[0], blockCoords[1], blockCoords[2]);
			if(te != null && te instanceof TileEntityTrackNormal){
				rid = ((TileEntityTrackNormal) te).type;
			}else{
				player.addChatComponentMessage(new ChatComponentTranslation("row.msg.rs.unexpected"));
				return false;
			}
		}
		if(!(rid == 0 || rid == 1 || rid == 33)){
			return false;
		}else if(!(x == blockCoords[0] || z == blockCoords[2])){
			return false;
		}
		if(!player.capabilities.isCreativeMode){
			--itemStack.stackSize;
			if(itemStack.stackSize == 0){
				player.clearItemInUse();
			}
		}
		world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F/(itemRand.nextFloat()*0.4F + 0.8F));
		if(!world.isRemote && rsid < RSEnum.values().length){
			float dir = MathHelper.floor_double((double) (player.rotationYaw*4F/360F) + 0.5D) & 3;
			RoWRollingStock stock;
			RSEnum en = RSEnum.values()[rsid];
			try{
				stock = (RoWRollingStock) Class.forName(en.RSClass).getConstructor(World.class).newInstance(world);
				stock.entityInit();
				stock.placer = player.getDisplayName();
				if(rsid == RSEnum.YER_62_OIL.ordinal())
					((LocoYer) stock).modified = 1;
				if(rsid == RSEnum.TANK_BRAKE.ordinal())
					((CartNT) stock).modified = 1;
				if(rsid == RSEnum.NTV_BEDS.ordinal())
					((CartNTV) stock).modified = 1;
				if(en.type == RSEnum.RSType.LOCO_STEAM)
					((RoWLocomotiveSteam) stock).colourPrimary = RoWLocomotiveSteam.colours[en.colour];
				stock.setPositionAndRotation(x + 0.5, y + 16F/16F, z + 0.5, dir*90F, 0.0F);
				world.spawnEntityInWorld(stock);
				return true;
			}catch(ClassNotFoundException | InvocationTargetException | NoSuchMethodException | IllegalAccessException | InstantiationException e){
				e.printStackTrace();
			}
		}
		return false;
	}

	public enum RSEnum{
		HANDCAR("handcar", RSType.Z, "", RSCountry.WORLD, 1839, 0, "net.row.stock.loco.LocoHandcar"),
		CHEREPANOV_TUB("cart_cherepanov_tub", RSType.CART_GOODS, "", RSCountry.RUSSIAN_EMPIRE, 1834, 0, "net.row.stock.cart.CartCherepanovTub"),
		TENDER_CHEREPANOV("tender_cherepanov", RSType.TENDER, "", RSCountry.RUSSIAN_EMPIRE, 1834, 0, "net.row.stock.tender.TenderCherepanov"),
		CHEREPANOV("loco_cherepanov", RSType.LOCO_STEAM, "1-1-0", RSCountry.RUSSIAN_EMPIRE, 1834, 0, "net.row.stock.loco.LocoCherepanov"),
		YER_62("loco_yer_62", RSType.LOCO_STEAM, "0-3-0", RSCountry.RUSSIAN_EMPIRE, 1897, 10, "net.row.stock.loco.LocoYer"),
		YER_62_OIL("loco_yer_62_oil", RSType.LOCO_STEAM, "0-3-0", RSCountry.RUSSIAN_EMPIRE, 1897, 12, "net.row.stock.loco.LocoYer"),
		TENDER_OV("tender_ov", RSType.TENDER, "", RSCountry.RUSSIAN_EMPIRE, 1904, 0, "net.row.stock.tender.TenderOv"),
		OV("loco_ov", RSType.LOCO_STEAM, "0-4-0", RSCountry.RUSSIAN_EMPIRE, 1904, 0, "net.row.stock.loco.LocoOv"),
		SSW("loco_ssw", RSType.LOCO_ELECTRIC, "0-2-0", RSCountry.GERMANY, 1924, 0, "net.row.stock.loco.LocoSSW"),

		TANK("cart_tank", RSType.CART_TANK, "", RSCountry.RUSSIAN_EMPIRE, 1900, 0, "net.row.stock.cart.CartNT"),
		TANK_BRAKE("cart_tank_brake", RSType.CART_TANK, "", RSCountry.RUSSIAN_EMPIRE, 1900, 0, "net.row.stock.cart.CartNT"),
		FLATBED("cart_flatbed", RSType.CART_GOODS, "", RSCountry.SOVIET_UNION, 1920, 0, "net.row.stock.cart.CartFlatbed"),
		FLATBED_LONG("cart_flatbed_long", RSType.CART_GOODS, "", RSCountry.SOVIET_UNION, 1920, 0, "net.row.stock.cart.CartFlatbedLong"),
		NTV("cart_ntv", RSType.CART_GOODS, "", RSCountry.RUSSIAN_EMPIRE, 1875, 0, "net.row.stock.cart.CartNTV"),
		NTV_BEDS("cart_ntv_beds", RSType.CART_PASSENGER, "", RSCountry.RUSSIAN_EMPIRE, 1875, 0, "net.row.stock.cart.CartNTV"),
		III2L12("cart_iii2l12", RSType.CART_PASSENGER, "", RSCountry.RUSSIAN_EMPIRE, 1914, 0, "net.row.stock.cart.CartIII2L12"),
		CABOOSE("cart_caboose", RSType.CART_PASSENGER, "", RSCountry.WORLD, 1900, 0, "net.row.stock.cart.CartCaboose");

		RSEnum(String n, RSType t, String f, RSCountry c, int y, int clr, String cl){
			this.name = n;
			this.type = t;
			this.formula = f;
			this.country = c;
			this.year = (short) y;
			this.colour = (byte) clr;
			this.RSClass = cl;
		}

		public String name;
		public RSType type;
		public String formula;
		public RSCountry country;
		public short year;
		public byte colour;
		public String RSClass;

		public enum RSType{
			Z, LOCO_STEAM, TENDER, LOCO_ELECTRIC, CART_PASSENGER, CART_GOODS, CART_TANK
		}

		public enum RSCountry{
			Z, RUSSIAN_EMPIRE, SOVIET_UNION, WORLD, GERMANY
		}
	}
}
