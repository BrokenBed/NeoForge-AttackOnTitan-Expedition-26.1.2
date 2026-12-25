package net.kay.expedition;

import net.kay.expedition.attachments.ModDataAttachments;
import net.kay.expedition.creativemodetab.ModCreativeModeTabs;
import net.kay.expedition.data.ModDataComponents;
import net.kay.expedition.item.ModItems;
import net.kay.expedition.screen.ModMenus;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(AttackOnTitanExpedition.MOD_ID)
public class AttackOnTitanExpedition {

    public static final String MOD_ID = "expedition";

    public static final Logger LOGGER = LogUtils.getLogger();

    public AttackOnTitanExpedition(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::commonSetup);

        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);

        ModDataAttachments.register(modEventBus);

        ModMenus.register(modEventBus);

        ModDataComponents.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

    }

    private void commonSetup(FMLCommonSetupEvent event) {



    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {



    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {



    }
}
