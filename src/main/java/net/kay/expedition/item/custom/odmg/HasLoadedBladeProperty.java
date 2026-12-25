package net.kay.expedition.item.custom.odmg;

import com.mojang.serialization.MapCodec;
import net.kay.expedition.data.LoadedBladeData;
import net.kay.expedition.data.ModDataComponents;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public record HasLoadedBladeProperty() implements ConditionalItemModelProperty {

    public static final MapCodec<HasLoadedBladeProperty> MAP_CODEC = MapCodec.unit(new HasLoadedBladeProperty());

    @Override
    public boolean get(ItemStack stack, ClientLevel level, LivingEntity entity, int seed, ItemDisplayContext context) {

        LoadedBladeData data = stack.getOrDefault(ModDataComponents.LOADED_BLADE.get(), LoadedBladeData.EMPTY);
        return !data.isEmpty();

    }

    @Override
    public MapCodec<HasLoadedBladeProperty> type() {
        return MAP_CODEC;
    }
}
