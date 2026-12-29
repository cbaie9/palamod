package palamod.world.inventory;

import palamod.init.PalamodModMenus;

import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.item.VanillaContainerWrapper;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.Container;
import net.minecraft.util.Prediction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import java.util.function.Supplier;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class StockhdvMenu extends AbstractContainerMenu implements PalamodModMenus.MenuAccessor {
	public final Map<String, Object> menuState = new HashMap<>() {
		@Override
		public Object put(String key, Object value) {
			if (!this.containsKey(key) && this.size() >= 101)
				return null;
			return super.put(key, value);
		}
	};
	public final Level world;
	public final Player entity;
	public int x, y, z;
	private ContainerLevelAccess access = ContainerLevelAccess.NULL;
	private ResourceHandler<ItemResource> internal;
	private final Map<Integer, Slot> customSlots = new HashMap<>();
	private boolean bound = false;
	private Supplier<Boolean> boundItemMatcher = null;
	private Entity boundEntity = null;
	private BlockEntity boundBlockEntity = null;

	public StockhdvMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
		super(PalamodModMenus.STOCKHDV.get(), id);
		this.entity = inv.player;
		this.world = inv.player.level();
		this.internal = new ItemStacksResourceHandler(92);
		BlockPos pos = null;
		if (extraData != null) {
			pos = extraData.readBlockPos();
			this.x = pos.getX();
			this.y = pos.getY();
			this.z = pos.getZ();
			access = ContainerLevelAccess.create(world, pos);
		}
		if (pos != null) {
			if (extraData.readableBytes() == 1) {
				byte hand = extraData.readByte();
				ItemStack itemstack = hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem();
				this.boundItemMatcher = () -> itemstack == (hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem());
				ResourceHandler<ItemResource> cap = itemstack.getCapability(Capabilities.Item.ITEM, ItemAccess.forPlayerSlot(this.entity, hand == 0 ? this.entity.getInventory().getSelectedSlot() : Inventory.SLOT_OFFHAND));
				if (cap != null) {
					this.internal = cap;
					this.bound = true;
				}
			} else if (extraData.readableBytes() > 1) {
				extraData.readByte();
				boundEntity = world.getEntity(extraData.readVarInt());
				if (boundEntity != null) {
					ResourceHandler<ItemResource> cap = boundEntity.getCapability(Capabilities.Item.ENTITY);
					if (cap != null) {
						this.internal = cap;
						this.bound = true;
					}
				}
			} else {
				boundBlockEntity = this.world.getBlockEntity(pos);
				if (boundBlockEntity instanceof BaseContainerBlockEntity baseContainerBlockEntity) {
					if (this.world.getBlockState(pos).getBlock() instanceof PalamodModMenus.BoundBlock boundBlock && boundBlock.getBoundMenuClass() == StockhdvMenu.class) {
						this.internal = VanillaContainerWrapper.of(baseContainerBlockEntity);
						this.bound = true;
					} else if (baseContainerBlockEntity.getContainerSize() > 91) {
						this.internal = VanillaContainerWrapper.of(baseContainerBlockEntity);
						this.bound = true;
					}
				}
			}
		}
		this.customSlots.put(0, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 0, 3, 14) {
			private final int slot = 0;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(1, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 1, 21, 14) {
			private final int slot = 1;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(2, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 2, 39, 14) {
			private final int slot = 2;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(3, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 3, 57, 14) {
			private final int slot = 3;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(4, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 4, 75, 14) {
			private final int slot = 4;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(5, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 5, 93, 14) {
			private final int slot = 5;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(6, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 6, 111, 14) {
			private final int slot = 6;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(7, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 7, 129, 14) {
			private final int slot = 7;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(8, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 8, 147, 14) {
			private final int slot = 8;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(9, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 9, 165, 14) {
			private final int slot = 9;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(10, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 10, 183, 14) {
			private final int slot = 10;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(11, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 11, 201, 14) {
			private final int slot = 11;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(12, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 12, 219, 14) {
			private final int slot = 12;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(13, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 13, 237, 14) {
			private final int slot = 13;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(14, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 14, 255, 14) {
			private final int slot = 14;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(15, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 15, 273, 14) {
			private final int slot = 15;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(16, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 16, 291, 14) {
			private final int slot = 16;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(17, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 17, 309, 14) {
			private final int slot = 17;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(18, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 18, 327, 14) {
			private final int slot = 18;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(19, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 19, 345, 14) {
			private final int slot = 19;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(20, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 20, 363, 14) {
			private final int slot = 20;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(21, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 21, 381, 14) {
			private final int slot = 21;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(22, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 22, 399, 14) {
			private final int slot = 22;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(23, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 23, 3, 43) {
			private final int slot = 23;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(24, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 24, 21, 43) {
			private final int slot = 24;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(25, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 25, 39, 43) {
			private final int slot = 25;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(26, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 26, 57, 43) {
			private final int slot = 26;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(27, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 27, 75, 43) {
			private final int slot = 27;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(28, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 28, 93, 43) {
			private final int slot = 28;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(29, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 29, 111, 43) {
			private final int slot = 29;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(30, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 30, 129, 43) {
			private final int slot = 30;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(31, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 31, 147, 43) {
			private final int slot = 31;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(32, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 32, 165, 43) {
			private final int slot = 32;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(33, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 33, 183, 43) {
			private final int slot = 33;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(34, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 34, 201, 43) {
			private final int slot = 34;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(35, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 35, 219, 43) {
			private final int slot = 35;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(36, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 36, 237, 43) {
			private final int slot = 36;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(37, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 37, 255, 43) {
			private final int slot = 37;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(38, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 38, 273, 43) {
			private final int slot = 38;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(39, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 39, 291, 43) {
			private final int slot = 39;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(40, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 40, 309, 43) {
			private final int slot = 40;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(41, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 41, 327, 43) {
			private final int slot = 41;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(42, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 42, 345, 43) {
			private final int slot = 42;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(43, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 43, 363, 43) {
			private final int slot = 43;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(44, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 44, 381, 43) {
			private final int slot = 44;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(45, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 45, 399, 43) {
			private final int slot = 45;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(46, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 46, 3, 71) {
			private final int slot = 46;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(47, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 47, 21, 71) {
			private final int slot = 47;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(48, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 48, 39, 71) {
			private final int slot = 48;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(49, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 49, 57, 71) {
			private final int slot = 49;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(50, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 50, 75, 71) {
			private final int slot = 50;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(51, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 51, 93, 71) {
			private final int slot = 51;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(52, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 52, 111, 71) {
			private final int slot = 52;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(53, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 53, 129, 71) {
			private final int slot = 53;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(54, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 54, 147, 71) {
			private final int slot = 54;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(55, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 55, 165, 71) {
			private final int slot = 55;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(56, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 56, 183, 71) {
			private final int slot = 56;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(57, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 57, 201, 71) {
			private final int slot = 57;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(58, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 58, 219, 71) {
			private final int slot = 58;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(59, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 59, 237, 71) {
			private final int slot = 59;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(60, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 60, 255, 71) {
			private final int slot = 60;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(61, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 61, 273, 71) {
			private final int slot = 61;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(62, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 62, 291, 71) {
			private final int slot = 62;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(63, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 63, 309, 71) {
			private final int slot = 63;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(64, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 64, 327, 71) {
			private final int slot = 64;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(65, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 65, 345, 71) {
			private final int slot = 65;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(66, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 66, 363, 71) {
			private final int slot = 66;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(67, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 67, 381, 71) {
			private final int slot = 67;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(68, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 68, 399, 71) {
			private final int slot = 68;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(69, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 69, 3, 98) {
			private final int slot = 69;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(70, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 70, 21, 98) {
			private final int slot = 70;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(71, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 71, 39, 98) {
			private final int slot = 71;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(72, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 72, 57, 98) {
			private final int slot = 72;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(73, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 73, 75, 98) {
			private final int slot = 73;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(74, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 74, 93, 98) {
			private final int slot = 74;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(75, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 75, 111, 98) {
			private final int slot = 75;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(76, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 76, 129, 98) {
			private final int slot = 76;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(77, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 77, 147, 98) {
			private final int slot = 77;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(78, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 78, 165, 98) {
			private final int slot = 78;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(79, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 79, 183, 98) {
			private final int slot = 79;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(80, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 80, 201, 98) {
			private final int slot = 80;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(81, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 81, 219, 98) {
			private final int slot = 81;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(82, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 82, 237, 98) {
			private final int slot = 82;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(83, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 83, 255, 98) {
			private final int slot = 83;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(84, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 84, 273, 98) {
			private final int slot = 84;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(85, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 85, 291, 98) {
			private final int slot = 85;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(86, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 86, 309, 98) {
			private final int slot = 86;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(87, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 87, 327, 98) {
			private final int slot = 87;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(88, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 88, 345, 98) {
			private final int slot = 88;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(89, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 89, 363, 98) {
			private final int slot = 89;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(90, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 90, 381, 98) {
			private final int slot = 90;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		this.customSlots.put(91, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 91, 399, 98) {
			private final int slot = 91;
			private int x = StockhdvMenu.this.x;
			private int y = StockhdvMenu.this.y;
		}));
		for (int si = 0; si < 3; ++si)
			for (int sj = 0; sj < 9; ++sj)
				this.addSlot(new Slot(inv, sj + (si + 1) * 9, 245 + 8 + sj * 18, 72 + 84 + si * 18));
		for (int si = 0; si < 9; ++si)
			this.addSlot(new Slot(inv, si, 245 + 8 + si * 18, 72 + 142));
	}

	private void setItemInSlot(int index, ItemResource resource, int amount) {
		if (internal instanceof ItemStacksResourceHandler handler) {
			handler.set(index, resource, amount);
		} else if (boundBlockEntity instanceof Container container) {
			container.setItem(index, resource.toStack(Math.max(0, amount)));
		} else {
			try (var tx = Transaction.openRoot()) {
				if (!internal.getResource(index).isEmpty())
					internal.extract(index, internal.getResource(index), internal.getAmountAsInt(index), tx);
				if (!resource.isEmpty() && amount > 0)
					internal.insert(index, resource, amount, tx);
				tx.commit();
			}
		}
	}

	@Override
	public boolean stillValid(Player player) {
		if (this.bound) {
			if (this.boundItemMatcher != null)
				return this.boundItemMatcher.get();
			else if (this.boundBlockEntity != null)
				return AbstractContainerMenu.stillValid(this.access, player, this.boundBlockEntity.getBlockState().getBlock());
			else if (this.boundEntity != null)
				return this.boundEntity.isAlive();
		}
		return true;
	}

	@Override
	public ItemStack quickMoveStack(Player playerIn, int index) {
		ItemStack itemstack = ItemStack.EMPTY;
		Slot slot = this.slots.get(index);
		if (slot != null && slot.hasItem()) {
			ItemStack itemstack1 = slot.getItem();
			itemstack = itemstack1.copy();
			if (index < 92) {
				if (!this.moveItemStackTo(itemstack1, 92, this.slots.size(), true))
					return ItemStack.EMPTY;
				slot.onQuickCraft(itemstack1, itemstack);
			} else if (!this.moveItemStackTo(itemstack1, 0, 92, false)) {
				if (index < 92 + 27) {
					if (!this.moveItemStackTo(itemstack1, 92 + 27, this.slots.size(), true))
						return ItemStack.EMPTY;
				} else {
					if (!this.moveItemStackTo(itemstack1, 92, 92 + 27, false))
						return ItemStack.EMPTY;
				}
				return ItemStack.EMPTY;
			}
			if (itemstack1.isEmpty()) {
				slot.setByPlayer(ItemStack.EMPTY);
			} else {
				slot.setChanged();
			}
			if (itemstack1.getCount() == itemstack.getCount()) {
				return ItemStack.EMPTY;
			}
			slot.onTake(playerIn, itemstack1);
		}
		return itemstack;
	}

	@Override
	protected boolean moveItemStackTo(ItemStack itemStack, int startSlot, int endSlot, boolean backwards) {
		boolean anythingChanged = false;
		int destSlot = startSlot;
		if (backwards) {
			destSlot = endSlot - 1;
		}
		if (itemStack.isStackable()) {
			while (!itemStack.isEmpty() && (backwards ? destSlot >= startSlot : destSlot < endSlot)) {
				Slot slot = this.slots.get(destSlot);
				ItemStack target = slot.getItem();
				if (slot.mayPlace(target) && !target.isEmpty() && ItemStack.isSameItemSameComponents(itemStack, target)) {
					int totalStack = target.getCount() + itemStack.getCount();
					int maxStackSize = slot.getMaxStackSize(target);
					if (totalStack <= maxStackSize) {
						itemStack.setCount(0);
						target.setCount(totalStack);
						slot.setChanged();
						anythingChanged = true;
					} else if (target.getCount() < maxStackSize) {
						itemStack.shrink(maxStackSize - target.getCount());
						target.setCount(maxStackSize);
						slot.setChanged();
						anythingChanged = true;
					}
				}
				if (backwards) {
					destSlot--;
				} else {
					destSlot++;
				}
			}
		}
		if (!itemStack.isEmpty()) {
			if (backwards) {
				destSlot = endSlot - 1;
			} else {
				destSlot = startSlot;
			}
			while (backwards ? destSlot >= startSlot : destSlot < endSlot) {
				Slot slot = this.slots.get(destSlot);
				ItemStack target = slot.getItem();
				if (target.isEmpty() && slot.mayPlace(itemStack)) {
					int maxStackSize = slot.getMaxStackSize(itemStack);
					slot.setByPlayer(itemStack.split(Math.min(itemStack.getCount(), maxStackSize)));
					slot.setChanged();
					anythingChanged = true;
					break;
				}
				if (backwards) {
					destSlot--;
				} else {
					destSlot++;
				}
			}
		}
		return anythingChanged;
	}

	@Override
	public void removed(Player playerIn) {
		super.removed(playerIn);
		if (!bound && playerIn instanceof ServerPlayer serverPlayer) {
			if (!serverPlayer.isAlive() || serverPlayer.hasDisconnected()) {
				for (int j = 0; j < internal.size(); ++j) {
					playerIn.drop(ItemUtil.getStack(internal, j), false, Prediction.SERVER_ONLY);
					setItemInSlot(j, ItemResource.EMPTY, 0);
				}
			} else {
				for (int i = 0; i < internal.size(); ++i) {
					playerIn.getInventory().placeItemBackInInventory(ItemUtil.getStack(internal, i), Prediction.SERVER_ONLY);
					setItemInSlot(i, ItemResource.EMPTY, 0);
				}
			}
		}
	}

	@Override
	public Map<Integer, Slot> getSlots() {
		return Collections.unmodifiableMap(customSlots);
	}

	@Override
	public Map<String, Object> getMenuState() {
		return menuState;
	}
}