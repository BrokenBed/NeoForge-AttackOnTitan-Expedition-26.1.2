package net.kay.expedition.creativemodetab;

import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public  static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AttackOnTitanExpedition.MOD_ID);

    public static final Supplier<CreativeModeTab> EXPEDITION_GENERAL_TAB = CREATIVE_MODE_TABS.register("expedition_general_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TAB_ICON.get())).hideTitle().withScrollBarSpriteLocation(Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "container/creative_inventory/scroller"))
                    .withTabsImage(Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "container/creative_inventory/tabs")).title(Component.translatable("creativemodetab.expedition.items")).backgroundTexture(Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "textures/gui/container/creative_inventory/general_items.png"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItems.BLADE_HANDLE.get());
                        output.accept(ModItems.DEFAULT_BLADE.get());

                    }).build());

    public static void register(IEventBus eventBus) {

        CREATIVE_MODE_TABS.register(eventBus);

    }

}
