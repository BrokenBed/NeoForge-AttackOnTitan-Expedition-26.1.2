package net.kay.expedition.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Optional;

public record LoadedBladeData(ResourceKey<Item> itemKey, int damage) {

    public static final LoadedBladeData EMPTY = new LoadedBladeData(null, 0);

    public static final Codec<LoadedBladeData> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ResourceKey.codec(Registries.ITEM).optionalFieldOf("item")
                            .forGetter(data -> Optional.ofNullable(data.itemKey)),
                    Codec.INT.optionalFieldOf("damage", 0)
                            .forGetter(LoadedBladeData::damage)
            ).apply(instance, (keyOpt, damage) ->
                    keyOpt.map(key -> new LoadedBladeData(key, damage)).orElse(EMPTY))
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, LoadedBladeData> STREAM_CODEC = StreamCodec.composite(
            ResourceKey.streamCodec(Registries.ITEM).apply(ByteBufCodecs::optional),
            data -> Optional.ofNullable(data.itemKey),
            ByteBufCodecs.VAR_INT,
            LoadedBladeData::damage,
            (keyOpt, damage) -> keyOpt.map(key -> new LoadedBladeData(key, damage)).orElse(EMPTY)
    );

    public static LoadedBladeData fromStack(ItemStack stack) {
        if (stack.isEmpty()) {
            return EMPTY;
        }
        ResourceKey<Item> key = BuiltInRegistries.ITEM.getResourceKey(stack.getItem()).orElse(null);
        if (key == null) {
            return EMPTY;
        }
        return new LoadedBladeData(key, stack.getDamageValue());
    }

    public boolean isEmpty() {
        return itemKey == null;
    }

    public Item item() {
        if (isEmpty()) {
            return Items.AIR;
        }
        return BuiltInRegistries.ITEM.getOptional(itemKey).orElse(Items.AIR);
    }

    public ItemStack toStack() {
        Item item = item();
        if (item == Items.AIR) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = new ItemStack(item, 1);
        if (stack.isDamageableItem()) {
            stack.setDamageValue(damage);
        }
        return stack;
    }
}