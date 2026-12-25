package net.kay.expedition.screen;

import net.kay.expedition.item.ModItems;
import net.kay.expedition.item.custom.blades.Blade;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemStackResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import org.jspecify.annotations.Nullable;

public class ExpeditionInventoryMenu extends AbstractContainerMenu {
    private final ItemStacksResourceHandler gear;

    public ExpeditionInventoryMenu(int containerId, Inventory playerInv) {

        this(containerId, playerInv, new ItemStacksResourceHandler(4));

    }

    public ExpeditionInventoryMenu(int containerId, Inventory playerInv, ItemStacksResourceHandler gear) {
        super(ModMenus.EXPEDITION_INVENTORY.get(), containerId);

        this.gear = gear;

        this.addSlot(new ResourceHandlerSlot(gear, gear::set, 0, 80, 25) {

            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof Blade;
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });

        this.addSlot(new ResourceHandlerSlot(gear, gear::set, 1, 80, 45) {

            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof Blade;
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });

        for (int row = 0; row < 3; ++row) {

            for (int col = 0; col < 9; ++col) {

                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));

            }

        }

        for (int col = 0; col < 9; ++col) {

            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));

        }

    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {

        Slot slot = this.slots.get(i);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (i < 2) {

            if (!this.moveItemStackTo(stack, 2, this.slots.size(), true)) {

                return ItemStack.EMPTY;

            }

        } else {

            if (!this.moveItemStackTo(stack, 0, 2, false)) {
                if (i < 29) {
                    if (!this.moveItemStackTo(stack, 29, 38, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!this.moveItemStackTo(stack, 2, 29, false)) {
                    return ItemStack.EMPTY;
                }
            }

        }

        if (stack.isEmpty()) {

            slot.setByPlayer(ItemStack.EMPTY);

        } else {

            slot.setChanged();

        }
        return copy;

    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
