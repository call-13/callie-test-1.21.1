package com.call13.spice;

import com.call13.spice.core.registry.CItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(Spice.MODID)
public class Spice {

    public static final String MODID = "spice";

    public static final Logger LOGGER = LogUtils.getLogger();

    public Spice(IEventBus modEventBus, ModContainer modContainer) {

        CItems.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
    }
    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
