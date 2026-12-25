package net.kay.expedition.event;

import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.attachments.ModDataAttachments;
import net.kay.expedition.data.ModDataComponents;
import net.kay.expedition.item.custom.blades.Blade;
import net.kay.expedition.item.custom.odmg.BladeHandle;
import net.kay.expedition.payload.ModPayloadHandler;
import net.kay.expedition.payload.payloads.InventoryPayload;
import net.kay.expedition.payload.payloads.ReloadPayload;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handlers.ServerPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = AttackOnTitanExpedition.MOD_ID)
public class ModEvents {

    private static final Identifier LOADED_BLADE_DAMAGE_ID =
            Identifier.withDefaultNamespace("base_attack_damage");

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {

        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                InventoryPayload.TYPE,
                InventoryPayload.STREAM_CODEC,
                ModPayloadHandler::openInventoryScreen
        );

        final PayloadRegistrar reloadRegistrar = event.registrar("1");
        registrar.playToServer(
                ReloadPayload.TYPE,
                ReloadPayload.STREAM_CODEC,
                ModPayloadHandler::reloadBlades
        );

    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {

        Player player = event.getEntity();

        int bloodline = player.getData(ModDataAttachments.BLOODLINE);

    }

    @SubscribeEvent
    public static void onItemAttributes(ItemAttributeModifierEvent event) {

        ItemStack handle = event.getItemStack();

        if (!(handle.getItem() instanceof BladeHandle)) {

            return;

        }

        ItemStack blade = BladeHandle.getLoadedBladeStack(handle);

        if (blade.isEmpty()) {

            return;

        }

        double bonusDamage = readAttackDamage(blade);
        if (bonusDamage == 0.0) {

            return;

        }

        event.replaceModifier(
                Attributes.ATTACK_DAMAGE,
                new AttributeModifier(
                        Item.BASE_ATTACK_DAMAGE_ID,
                        bonusDamage,
                        AttributeModifier.Operation.ADD_VALUE
                ),
                EquipmentSlotGroup.MAINHAND
        );

    }

    private static double readAttackDamage(ItemStack blade) {

        double total = 0.0;
        if (blade.getItem() instanceof Blade blade1) {

            total = blade1.getAttackDamage();

        }

        return total;

    }

}
