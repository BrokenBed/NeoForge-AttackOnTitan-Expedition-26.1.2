package net.kay.expedition.screen.client.classes;


import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.screen.client.ExpeditionInventoryScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class AbstractTab extends AbstractButton {

    private final Identifier TEXTURE;
    private final Identifier HOVER_TEXTURE;
    private final ItemStack iconStack;
    private final Runnable onPressAction;

    private final Enum xEnum;
    private final Enum yEnum;

    public AbstractTab(Enum x, Enum y, Component message, ItemStack iconStack, Runnable press, Identifier texture, Identifier hoverTexture) {

        super(0, 0, 23, 23, message);
        this.iconStack = iconStack;
        this.onPressAction = press;
        this.TEXTURE = texture;
        this.HOVER_TEXTURE = hoverTexture;
        this.xEnum = x;
        this.yEnum = y;

    }

    @Override
    public void onPress(InputWithModifiers inputWithModifiers) {

        this.onPressAction.run();

    }

    @Override
    protected void extractContents(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i1, float v) {

        if (Minecraft.getInstance().screen instanceof AbstractContainerScreen<?> screen) {

            if (this.xEnum == TabPositional.RIGHTX) {

                this.setX(screen.getLeftPos() + screen.getImageWidth() + 2);

            }

            if (this.yEnum == TabPositional.TOPY) {

                int yOffset = (screen instanceof CreativeModeInventoryScreen) ? 2 : 2;
                this.setY(screen.getTopPos() + yOffset);

            }

        } else {

            this.setX(0);
            this.setY(0);

        }

        guiGraphicsExtractor.blit(
                RenderPipelines.GUI_TEXTURED,
                this.isHovered ? HOVER_TEXTURE : TEXTURE,
                this.getX(), this.getY(),
                0.0F, 0.0F,
                20, 20,
                20, 20

        );

        if (!this.iconStack.isEmpty()) {

            guiGraphicsExtractor.item(this.iconStack, this.getX() + 2, this.getY() + 2);

        }

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

}
