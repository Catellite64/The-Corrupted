package dev.catellite.thecorrupted;

import dev.catellite.thecorrupted.block.TheCorruptedBlocks;
import dev.catellite.thecorrupted.creativetabs.TheCorruptedCreativeTabs;
import dev.catellite.thecorrupted.item.TheCorruptedItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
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
        TheCorruptedItems.register(modEventBus);
        TheCorruptedBlocks.register(modEventBus);
        TheCorruptedCreativeTabs.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(TheCorruptedItems.TESTITEM);
            event.accept(TheCorruptedBlocks.TEST_BLOCK);
        }
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("The Corrupted");
    }
}
