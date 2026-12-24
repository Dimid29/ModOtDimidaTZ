package com.example.arcanemod.client;

import com.example.arcanemod.menu.ArcaneWorkbenchMenu;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class ArcaneWorkbenchScreen extends AbstractContainerScreen<ArcaneWorkbenchMenu> {
    public ArcaneWorkbenchScreen(ArcaneWorkbenchMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 196;
        this.inventoryLabelY = 101;
        this.titleLabelY = 6;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // Фон окна
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        // Рамка
        graphics.fill(x, y, x + imageWidth, y + 1, 0xFF000000);
        graphics.fill(x, y + imageHeight - 1, x + imageWidth, y + imageHeight, 0xFF000000);
        graphics.fill(x, y, x + 1, y + imageHeight, 0xFF000000);
        graphics.fill(x + imageWidth - 1, y, x + imageWidth, y + imageHeight, 0xFF000000);

        // Слоты 5x5
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                int sx = x + 29 + col * 18;
                int sy = y + 16 + row * 18;
                graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF8B8B8B);
                graphics.fill(sx + 1, sy + 1, sx + 17, sy + 17, 0xFFC6C6C6);
            }
        }

        // Слот результата
        int rx = x + 139;
        int ry = y + 43;
        graphics.fill(rx, ry, rx + 18, ry + 18, 0xFF8B8B8B);
        graphics.fill(rx + 1, ry + 1, rx + 17, ry + 17, 0xFFC6C6C6);

        // Стрелка
        graphics.fill(x + 112, y + 50, x + 130, y + 54, 0xFF8B8B8B);

        // Инвентарь
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int sx = x + 7 + col * 18;
                int sy = y + 113 + row * 18;
                graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF8B8B8B);
                graphics.fill(sx + 1, sy + 1, sx + 17, sy + 17, 0xFFC6C6C6);
            }
        }
        // Хотбар
        for (int col = 0; col < 9; col++) {
            int sx = x + 7 + col * 18;
            int sy = y + 171;
            graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF8B8B8B);
            graphics.fill(sx + 1, sy + 1, sx + 17, sy + 17, 0xFFC6C6C6);
        }
    }
}
