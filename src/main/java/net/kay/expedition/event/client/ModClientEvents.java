package net.kay.expedition.event.client;

import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.attachments.ModDataAttachments;
import net.kay.expedition.item.ModItems;
import net.kay.expedition.item.custom.odmg.HasLoadedBladeProperty;
import net.kay.expedition.keymapping.ModKeyMappings;
import net.kay.expedition.payload.ModPayloadHandler;
import net.kay.expedition.payload.payloads.InventoryPayload;
import net.kay.expedition.payload.payloads.ReloadPayload;
import net.kay.expedition.screen.ModMenus;
import net.kay.expedition.screen.client.ExpeditionInventoryScreen;
import net.kay.expedition.screen.client.classes.AbstractTab;
import net.kay.expedition.screen.client.classes.TabPositional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import org.apache.logging.log4j.core.jmx.Server;

import javax.swing.text.html.parser.Entity;
import java.awt.*;
import java.util.Collection;

@EventBusSubscriber(value = Dist.CLIENT, modid = AttackOnTitanExpedition.MOD_ID)
public class ModClientEvents {

    public static Screen lastScreen;

    @SubscribeEvent
    public static void onInventoryOpen(ScreenEvent.Init.Post event) {

        if (event.getScreen() instanceof InventoryScreen screen) {

            AbstractTab tab = new AbstractTab(TabPositional.RIGHTX, TabPositional.TOPY, Component.empty(), new ItemStack(ModItems.TAB_ICON.get()), new Runnable() {

                @Override
                public void run() {

                    ClientPacketDistributor.sendToServer(new InventoryPayload());

                }

            }, Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/sprites/container/inventory_screen_tabs.png"),
                    Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/sprites/container/inventory_screen_tabs_2.png"));



            event.addListener(tab);

        } else if (event.getScreen() instanceof CreativeModeInventoryScreen screen) {

            int x = screen.getLeftPos() + screen.getImageWidth() + 2;
            int y = screen.getTopPos();

            AbstractTab tab = new AbstractTab(TabPositional.RIGHTX, TabPositional.TOPY, Component.empty(), new ItemStack(ModItems.TAB_ICON.get()), new Runnable() {

                @Override
                public void run() {

                    ClientPacketDistributor.sendToServer(new InventoryPayload());

                }

            }, Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/sprites/container/inventory_screen_tabs.png"),
                    Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/sprites/container/inventory_screen_tabs_2.png"));

            event.addListener(tab);

        };

    }

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {

        if (event.getCurrentScreen() == null || event.getCurrentScreen() instanceof ExpeditionInventoryScreen ) {

            return;

        }

        lastScreen = event.getCurrentScreen();

    }

    @SubscribeEvent
    public static void registerSelectProperties(RegisterConditionalItemModelPropertyEvent event) {

        event.register(

                Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "loaded_blade_item"),
                HasLoadedBladeProperty.MAP_CODEC

        );

    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {

        event.register(ModMenus.EXPEDITION_INVENTORY.get(), ExpeditionInventoryScreen::new);

    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {

        if (!event.isWasDeath()) return;

        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();

        if (newPlayer.level() instanceof ServerLevel serverLevel && serverLevel.getGameRules().get(GameRules.KEEP_INVENTORY)) {

            if (oldPlayer.hasData(ModDataAttachments.EXPEDITION_GEAR.get())) {

                newPlayer.setData(
                        ModDataAttachments.EXPEDITION_GEAR.get(),
                        oldPlayer.getData(ModDataAttachments.EXPEDITION_GEAR.get())
                );

            }

        }

    }

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (level.getGameRules().get(GameRules.KEEP_INVENTORY)) return;
        if (!player.hasData(ModDataAttachments.EXPEDITION_GEAR.get())) return;

        Collection<ItemEntity> drops = event.getDrops();
        if (drops == null) return;

        ItemStacksResourceHandler gear = player.getData(ModDataAttachments.EXPEDITION_GEAR.get());
        for (int i = 0; i < gear.size(); i++) {

            ItemStack stack = gear.getResource(i).toStack();
            if (stack.isEmpty()) continue;

            ItemEntity entity = new ItemEntity(level, player.getX(), player.getY(), player.getZ(), stack);
            entity.setDefaultPickUpDelay();
            drops.add(entity);

        }

    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {

        event.register(ModKeyMappings.PRESS_RELOAD.get());

    }

    @SubscribeEvent
    public static void clientTickEvent(ClientTickEvent.Post event) {

        while (ModKeyMappings.PRESS_RELOAD.get().consumeClick()) {

            if (Minecraft.getInstance().player == null) return;
            if (!(Minecraft.getInstance().getCurrentServer() == null)) return;

            ClientPacketDistributor.sendToServer(new ReloadPayload());

        }

    }

}
