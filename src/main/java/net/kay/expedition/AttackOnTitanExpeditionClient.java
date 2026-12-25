package net.kay.expedition;

import net.kay.expedition.keymapping.ModKeyMappings;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = AttackOnTitanExpedition.MOD_ID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = AttackOnTitanExpedition.MOD_ID, value = Dist.CLIENT)
public class AttackOnTitanExpeditionClient {
    public AttackOnTitanExpeditionClient(ModContainer container) {

        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        ModKeyMappings.register();

    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

        AttackOnTitanExpedition.LOGGER.info("HELLO FROM CLIENT SETUP");
        AttackOnTitanExpedition.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());

    }
}
