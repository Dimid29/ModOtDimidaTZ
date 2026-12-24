package com.example.arcanemod.menu;

import com.example.arcanemod.registry.ModItems;
import com.example.arcanemod.registry.ModMenus;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ArcaneWorkbenchMenu extends AbstractContainerMenu {
    private final CraftingContainer craftSlots = new TransientCraftingContainer(this, 5, 5);
    private final Container resultContainer = new SimpleContainer(1);
    private final Slot resultSlot;
    private final Inventory playerInventory;

    public ArcaneWorkbenchMenu(int id, Inventory playerInventory) {
        super(ModMenus.ARCANE_WORKBENCH.get(), id);
        this.playerInventory = playerInventory;

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                this.addSlot(new Slot(craftSlots, col + row * 5, 30 + col * 18, 17 + row * 18));
            }
        }

        this.resultSlot = this.addSlot(new Slot(resultContainer, 0, 140, 44) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
            @Override public void onTake(Player player, ItemStack stack) {
                consumeIngredients();
                super.onTake(player, stack);
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 114 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 172));
        }
    }

    private void consumeIngredients() {
        for (int i = 0; i < 25; i++) {
            ItemStack s = craftSlots.getItem(i);
            if (!s.isEmpty()) s.shrink(1);
        }
        craftSlots.setChanged();
    }

    @Override
    public void slotsChanged(net.minecraft.world.Container container) {
        if (container == craftSlots && !playerInventory.player.level().isClientSide) {
            resultContainer.setItem(0, checkRecipe());
        }
        super.slotsChanged(container);
    }

    private ItemStack checkRecipe() {
        Item pink = ModItems.PINK_BLOCK_ITEM.get();
        Item gray = ModItems.GRAY_BLOCK_ITEM.get();
        Item magenta = ModItems.MAGENTA_BLOCK_ITEM.get();
        Item white = ModItems.WHITE_BLOCK_ITEM.get();
        Item orange = ModItems.ORANGE_BLOCK_ITEM.get();
        Item yellow = ModItems.YELLOW_BLOCK_ITEM.get();

        boolean zayats =
            is(pink, 0) && is(pink, 1) && is(pink, 2) && is(pink, 3) && is(pink, 4) &&
            is(pink, 5) && is(gray, 6) && is(gray, 7) && is(gray, 8) && is(pink, 9) &&
            is(pink, 10) && is(gray, 11) && is(magenta, 12) && is(gray, 13) && is(pink, 14) &&
            is(pink, 15) && is(gray, 16) && is(gray, 17) && is(gray, 18) && is(pink, 19) &&
            is(pink, 20) && is(pink, 21) && is(pink, 22) && is(pink, 23) && is(pink, 24);
        if (zayats) return new ItemStack(ModItems.ZLOIBNIY_ZAYATS.get());

        boolean sword =
            is(white, 0) && is(white, 1) && is(white, 2) && is(white, 3) && is(white, 4) &&
            is(white, 5) && is(orange, 6) && is(orange, 7) && is(orange, 8) && is(white, 9) &&
            is(white, 10) && is(orange, 11) && is(yellow, 12) && is(orange, 13) && is(white, 14) &&
            is(white, 15) && is(orange, 16) && is(orange, 17) && is(orange, 18) && is(white, 19) &&
            is(white, 20) && is(white, 21) && is(white, 22) && is(white, 23) && is(white, 24);
        if (sword) return new ItemStack(ModItems.ROSKOMNADZOR_SWORD.get());

        return ItemStack.EMPTY;
    }

    private boolean is(Item item, int index) {
        ItemStack stack = craftSlots.getItem(index);
        return !stack.isEmpty() && stack.getItem() == item;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
