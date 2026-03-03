package com.tabcopy.tabcapture;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("tabcapture")
public class TabCaptureMod {

    public static final String MOD_ID = "tabcapture";
    public static final Logger LOGGER = LogManager.getLogger();

    public TabCaptureMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("TabCaptureMod client setup complete");
    }
}
