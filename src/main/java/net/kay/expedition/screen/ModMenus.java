package net.kay.expedition.screen;

import net.kay.expedition.AttackOnTitanExpedition;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, AttackOnTitanExpedition.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<ExpeditionInventoryMenu>> EXPEDITION_INVENTORY =
            MENUS.register("expedition_inventory",
                    () -> new MenuType<>(ExpeditionInventoryMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static void register(IEventBus eventBus) {

        MENUS.register(eventBus);

    }

}
