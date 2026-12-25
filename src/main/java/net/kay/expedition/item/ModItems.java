package net.kay.expedition.item;

import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.item.custom.blades.Blade;
import net.kay.expedition.item.custom.odmg.BladeHandle;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AttackOnTitanExpedition.MOD_ID);

    public static final DeferredItem<Item> TAB_ICON = ITEMS.registerSimpleItem("tab_icon");

    public static final DeferredItem<BladeHandle> BLADE_HANDLE = ITEMS.registerItem("blade_handle",
            BladeHandle::new, properties -> properties.stacksTo(1).component(DataComponents.ITEM_NAME, Component.translatable(""))
    );

    public static final DeferredHolder<Item, Blade> DEFAULT_BLADE = ITEMS.registerItem(
            "default_blade",
            properties -> new Blade(properties, 999),
            properties -> Blade.withBladeStats(
                    properties,
                    15,
                    1,
                    Identifier.fromNamespaceAndPath(
                            AttackOnTitanExpedition.MOD_ID,
                            "default_blade_damage"
                    )
            )
    );

    public static void register(IEventBus eventBus) {

        ITEMS.register(eventBus);

    }

}
