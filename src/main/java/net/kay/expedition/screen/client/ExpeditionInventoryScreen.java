package net.kay.expedition.screen.client;

import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.attachments.ModDataAttachments;
import net.kay.expedition.event.client.ModClientEvents;
import net.kay.expedition.item.ModItems;
import net.kay.expedition.payload.payloads.InventoryPayload;
import net.kay.expedition.screen.ExpeditionInventoryMenu;
import net.kay.expedition.screen.client.classes.AbstractTab;
import net.kay.expedition.screen.client.classes.TabPositional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.lwjgl.glfw.GLFW;

public class ExpeditionInventoryScreen extends AbstractContainerScreen<ExpeditionInventoryMenu> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/container/expedition_inventory.png");

    public ExpeditionInventoryScreen(ExpeditionInventoryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {

        super.init();

        int x = this.getLeftPos() + this.getImageWidth() + 2;
        int y = this.getTopPos() + 2;

        this.addRenderableWidget(

        new AbstractTab(TabPositional.RIGHTX, TabPositional.TOPY, Component.empty(), new ItemStack(Items.CHEST), new Runnable() {

            @Override
            public void run() {

                double mouseX = Minecraft.getInstance().mouseHandler.xpos();
                double mouseY = Minecraft.getInstance().mouseHandler.ypos();

                ModClientEvents.lastScreen = Minecraft.getInstance().screen;

                Minecraft.getInstance().player.closeContainer();

                if (Minecraft.getInstance().player.isCreative()) {

                    Minecraft.getInstance().setScreen(new CreativeModeInventoryScreen(

                            Minecraft.getInstance().player,
                            Minecraft.getInstance().player.connection.enabledFeatures(),
                            Minecraft.getInstance().options.operatorItemsTab().get()

                    ));

                    ModClientEvents.lastScreen = Minecraft.getInstance().screen;

                } else {

                    Minecraft.getInstance().setScreen(new InventoryScreen(Minecraft.getInstance().player));

                }

            }

        }, Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/sprites/container/inventory_screen_tabs.png"),
                Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/sprites/container/inventory_screen_tabs_2.png")));

    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                TEXTURE,
                this.leftPos,
                this.topPos,
                0.0F,
                0.0F,
                this.imageWidth,
                this.imageHeight,
                256,
                256
        );

        if (Minecraft.getInstance() != null && Minecraft.getInstance().player != null) {

            InventoryScreen.extractEntityInInventoryFollowsMouse(
                    graphics,
                    this.leftPos + 28,
                    this.topPos + 8,
                    this.leftPos + 75,
                    this.topPos + 77,
                    30,
                    0F,
                    mouseX, mouseY,
                    Minecraft.getInstance().player
            );

        }

    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int xm, int ym) {

        if (!Minecraft.getInstance().player.hasData(ModDataAttachments.BLOODLINE)) {

            return;

        }

        String bloodline = switch (Minecraft.getInstance().player.getData(ModDataAttachments.BLOODLINE)) {

            case 1:
                yield "Ackerman";

            case 2:
                yield "Fritz";

            default:
                yield "Idfk";
        };

        int relX = 107;
        int relY = 21;
        float scale = 0.75F;

        graphics.pose().pushMatrix();
        graphics.pose().translate(relX, relY);
        graphics.pose().scale(scale, scale);

        graphics.text(this.font, Component.literal("Bloodline : "), 0, 0, 0xFF6e7376, true);

        graphics.pose().popMatrix();

        graphics.pose().pushMatrix();
        graphics.pose().translate(relX, relY);
        graphics.pose().scale(0.7F, 0.7F);

        graphics.text(this.font, Component.literal(bloodline), 20, 10, 0xFF777b81, true);

        graphics.pose().popMatrix();

    }
}
