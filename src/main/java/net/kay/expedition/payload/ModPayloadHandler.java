package net.kay.expedition.payload;

import net.kay.expedition.attachments.ModDataAttachments;
import net.kay.expedition.data.LoadedBladeData;
import net.kay.expedition.item.custom.blades.Blade;
import net.kay.expedition.item.custom.odmg.BladeHandle;
import net.kay.expedition.payload.payloads.InventoryPayload;
import net.kay.expedition.payload.payloads.ReloadPayload;
import net.kay.expedition.screen.ExpeditionInventoryMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class ModPayloadHandler {

    public static void openInventoryScreen(final InventoryPayload payload, final IPayloadContext context) {

        Player player = context.player();
                if (player != null) {

                    if (player instanceof ServerPlayer player1) {

                        ItemStacksResourceHandler gear = player1.getData(ModDataAttachments.EXPEDITION_GEAR.get());

                        player1.openMenu(new SimpleMenuProvider(
                                (containerId, playerInventory, p) -> new ExpeditionInventoryMenu(containerId, playerInventory, gear),
                                Component.empty()
                        ));

                    }

                }

    }

    public static void reloadBlades(final ReloadPayload payload, final IPayloadContext context) {

        Player player = context.player();
        if (player != null && player instanceof ServerPlayer serverPlayer) {

            ItemStacksResourceHandler gear = serverPlayer.getData(ModDataAttachments.EXPEDITION_GEAR.get());

            boolean anyEjected = false;
            boolean anyLoaded = false;

            if (serverPlayer.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof BladeHandle handle) {

                if (gear.getResource(0).toStack().getItem() instanceof Blade) {

                    if (BladeHandle.getLoadedBlade(serverPlayer.getItemInHand(InteractionHand.MAIN_HAND)) != LoadedBladeData.EMPTY) {

                        BladeHandle.removeLoadedBlade(serverPlayer.getItemInHand(InteractionHand.MAIN_HAND), serverPlayer);

                        anyEjected = true;

                    }

                    boolean set = BladeHandle.setLoadedBlade(serverPlayer.getItemInHand(InteractionHand.MAIN_HAND), gear.getResource(0).toStack().copyWithCount(1));
                    if (set) gear.set(0, ItemResource.EMPTY, 0);

                    anyLoaded = true;

                } else if (gear.getResource(1).toStack().getItem() instanceof Blade) {

                    if (BladeHandle.getLoadedBlade(serverPlayer.getItemInHand(InteractionHand.MAIN_HAND)) != LoadedBladeData.EMPTY) {

                        BladeHandle.removeLoadedBlade(serverPlayer.getItemInHand(InteractionHand.MAIN_HAND), serverPlayer);

                        anyEjected = true;

                    }

                    boolean set = BladeHandle.setLoadedBlade(serverPlayer.getItemInHand(InteractionHand.MAIN_HAND), gear.getResource(1).toStack().copyWithCount(1));
                    if (set) gear.set(1, ItemResource.EMPTY, 0);

                    anyLoaded = false;

                }

            }

            if (serverPlayer.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof BladeHandle handle) {

                if (gear.getResource(0).toStack().getItem() instanceof Blade) {

                    if (BladeHandle.getLoadedBlade(serverPlayer.getItemInHand(InteractionHand.OFF_HAND)) != LoadedBladeData.EMPTY) {

                        BladeHandle.removeLoadedBlade(serverPlayer.getItemInHand(InteractionHand.OFF_HAND), serverPlayer);

                        anyEjected = true;

                    }

                    boolean set = BladeHandle.setLoadedBlade(serverPlayer.getItemInHand(InteractionHand.OFF_HAND), gear.getResource(0).toStack().copyWithCount(1));
                    if (set) gear.set(0, ItemResource.EMPTY, 0);

                    anyLoaded = true;

                } else if (gear.getResource(1).toStack().getItem() instanceof Blade) {

                    if (BladeHandle.getLoadedBlade(serverPlayer.getItemInHand(InteractionHand.OFF_HAND)) != LoadedBladeData.EMPTY) {

                        BladeHandle.removeLoadedBlade(serverPlayer.getItemInHand(InteractionHand.OFF_HAND), serverPlayer);

                        anyEjected = true;

                    }

                    boolean set = BladeHandle.setLoadedBlade(serverPlayer.getItemInHand(InteractionHand.OFF_HAND), gear.getResource(1).toStack().copyWithCount(1));
                    if (set) gear.set(1, ItemResource.EMPTY, 0);

                    anyLoaded = true;

                }

                if (anyEjected && anyLoaded) {

                    player.level().playSound(
                            null,
                            player.blockPosition(),
                            SoundEvents.ARMOR_EQUIP_CHAIN.value(),
                            SoundSource.PLAYERS,
                            0.6F,
                            1.15F
                    );

                    Minecraft.getInstance().getSoundManager().playDelayed(new SimpleSoundInstance(
                            SoundEvents.ARMOR_EQUIP_IRON.value(),
                            SoundSource.PLAYERS,
                            0.96F,
                            1.05F,
                            player.getRandom(),
                            player.blockPosition()

                    ), 3);

                } else if (anyLoaded) {

                    player.level().playSound(
                            null,
                            player.blockPosition(),
                            SoundEvents.ARMOR_EQUIP_IRON.value(),
                            SoundSource.PLAYERS,
                            0.96F,
                            1.05F
                    );

                } else if (anyEjected) {

                    player.level().playSound(
                            null,
                            player.blockPosition(),
                            SoundEvents.ARMOR_EQUIP_CHAIN.value(),
                            SoundSource.PLAYERS,
                            0.6F,
                            1.15F
                    );

                } else if (!anyLoaded && !anyEjected) {

                    player.level().playSound(
                            null,
                            player.blockPosition(),
                            SoundEvents.ARMOR_EQUIP_CHAIN.value(),
                            SoundSource.PLAYERS,
                            0.5F,
                            0.98F
                    );

                }

            }

        }

    }

}
