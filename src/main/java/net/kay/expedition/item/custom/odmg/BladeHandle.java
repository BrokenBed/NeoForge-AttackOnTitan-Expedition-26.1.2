package net.kay.expedition.item.custom.odmg;

import net.kay.expedition.data.LoadedBladeData;
import net.kay.expedition.data.ModDataComponents;
import net.kay.expedition.item.custom.blades.Blade;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.Stack;
import java.util.function.Consumer;

public class BladeHandle extends Item {

    private boolean hasDurability;

    public BladeHandle(Properties properties) {
        super(properties);
    }

    public static LoadedBladeData getLoadedBlade(ItemStack handle) {
        return handle.getOrDefault(ModDataComponents.LOADED_BLADE.get(), LoadedBladeData.EMPTY);
    }

    public static ItemStack getLoadedBladeStack(ItemStack handle) {
        return getLoadedBlade(handle).toStack();
    }

    public static boolean setLoadedBlade(ItemStack handle, ItemStack blade) {
        if (blade.isEmpty()) return false;
        if (!getLoadedBlade(handle).isEmpty()) {


        }

        handle.set(ModDataComponents.LOADED_BLADE.get(), LoadedBladeData.fromStack(blade.copyWithCount(1)));
        blade.shrink(1);
        return true;
    }

    public static ItemStack removeLoadedBlade(ItemStack handle, ServerPlayer player) {
        LoadedBladeData data = getLoadedBlade(handle);
        if (data.isEmpty()) {
            return ItemStack.EMPTY;
        }

        ItemStack ejected = data.toStack();
        player.drop(ejected.copy(), false);
        handle.remove(ModDataComponents.LOADED_BLADE.get());
        return ejected;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {

        if (getLoadedBlade(stack).isEmpty() || !getLoadedBladeStack(stack).isDamaged()) {

            this.hasDurability = false;

            return false;

        }

        this.hasDurability = true;

        return true;
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if (attacker.level().isClientSide()) {
            return;
        }

        LoadedBladeData data = getLoadedBlade(itemStack);
        if (data.isEmpty()) {
            return;
        }

        ItemStack bladeStack = data.toStack();
        if (!bladeStack.isDamageableItem()) {
            return;
        }

        int nextDamage = bladeStack.getDamageValue() + 1;
        if (nextDamage >= bladeStack.getMaxDamage()) {
            itemStack.remove(ModDataComponents.LOADED_BLADE.get());
        } else {
            itemStack.set(
                    ModDataComponents.LOADED_BLADE.get(),
                    new LoadedBladeData(data.itemKey(), nextDamage)
            );
        }
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack handle = player.getItemInHand(hand);
        LoadedBladeData loaded = getLoadedBlade(handle);
        ItemStack offhand = player.getOffhandItem();
        boolean hasBladeInOffhand = offhand.getItem() instanceof Blade;

        if (loaded.isEmpty() && !hasBladeInOffhand) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            if (loaded.isEmpty()) {
                setLoadedBlade(handle, offhand);

                player.level().playSound(
                        null,
                        player.blockPosition(),
                        SoundEvents.ARMOR_EQUIP_IRON.value(),
                        SoundSource.PLAYERS,
                        0.96F,
                        1.05F
                );

            } else if (player instanceof ServerPlayer serverPlayer) {
                removeLoadedBlade(handle, serverPlayer);

                player.level().playSound(
                        null,
                        player.blockPosition(),
                        SoundEvents.ARMOR_EQUIP_CHAIN.value(),
                        SoundSource.PLAYERS,
                        0.6F,
                        1.15F
                );

                if (hasBladeInOffhand) {
                    setLoadedBlade(handle, offhand);

                    Minecraft.getInstance().getSoundManager().playDelayed(new SimpleSoundInstance(
                            SoundEvents.ARMOR_EQUIP_IRON.value(),
                            SoundSource.PLAYERS,
                            0.96F,
                            1.05F,
                            player.getRandom(),
                            player.blockPosition()

                    ), 3);

                }
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        ItemStack blade = getLoadedBladeStack(stack);
        if (blade.isEmpty() || !blade.isDamageableItem()) {
            return 0;
        }

        int max = blade.getMaxDamage();
        int remaining = Math.max(0, max - blade.getDamageValue());
        return Math.round((remaining * 13.0F) / max);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        ItemStack blade = getLoadedBladeStack(stack);
        if (blade.isEmpty() || !blade.isDamageableItem()) {
            return super.getBarColor(stack);
        }

        float ratio = Math.max(0.0F, (blade.getMaxDamage() - blade.getDamageValue()) / (float) blade.getMaxDamage());
        return Mth.hsvToRgb(ratio / 3.0F, 1.0F, 1.0F);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {

        if (getLoadedBladeStack(itemStack) == ItemStack.EMPTY || this.hasDurability == false) {

            return;

        }

        int maxDurability = getLoadedBladeStack(itemStack).getMaxDamage();
        int currentDurability = maxDurability - getLoadedBladeStack(itemStack).getDamageValue();

        int color = 0x8ff7ab;
        float calculation = (maxDurability > 0) ? (float)currentDurability / maxDurability : 0f;

        if (calculation >= 0.7) {

            color = 0x8ff7ab;

        } else if (calculation > 0.3 && calculation < 0.7) {

            color = 0xffdf5e;

        } else if (calculation <= 0.3) {

            color = 0xf74a4a;

        }

        Component current = Component.literal(" " + currentDurability).withColor(color);
        Component slash = Component.literal("/").withColor(color);
        Component max = Component.literal( "" + maxDurability).withColor(color);

        builder.accept(Component.translatable("tooltip.expedition.durability", current, slash, max).withColor(0x6364db));

    }

    @Override
    public Component getName(ItemStack itemStack) {

        boolean isEmpty = getLoadedBlade(itemStack).isEmpty();

        if (isEmpty) {

            return Component.translatable("item.expedition.blade_handle.empty");

        }

        return super.getName(itemStack);
    }
}