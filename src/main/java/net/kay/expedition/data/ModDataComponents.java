package net.kay.expedition.data;

import net.kay.expedition.AttackOnTitanExpedition;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class ModDataComponents {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, AttackOnTitanExpedition.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<net.kay.expedition.data.LoadedBladeData>> LOADED_BLADE =
            register("loaded_blade", builder ->
                    builder.persistent(net.kay.expedition.data.LoadedBladeData.CODEC)
                            .networkSynchronized(net.kay.expedition.data.LoadedBladeData.STREAM_CODEC));

    private static <T>DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name,
                                                                                          UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus eventBus) {

        DATA_COMPONENT_TYPES.register(eventBus);

    }

}
