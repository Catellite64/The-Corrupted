package dev.catellite.thecorrupted;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(TheCorrupted.MODID)
public class TheCorrupted {

    public static final String MODID = "thecorrupted";
    public static final Logger LOGGER = LogUtils.getLogger();

    public TheCorrupted(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("The Corrupted");
    }
}
