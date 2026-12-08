package dev.catellite.thecorrupted

import com.mojang.logging.LogUtils
import dev.catellite.thecorrupted.config.Config
import dev.catellite.thecorrupted.datagen.TheCorruptedDataGenerators
import dev.catellite.thecorrupted.events.BlockPlacementEvents
import dev.catellite.thecorrupted.registry.TheCorruptedCreativeTabs
import dev.catellite.thecorrupted.registry.TheCorruptedBlocks
import dev.catellite.thecorrupted.registry.TheCorruptedItems
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.fml.config.ModConfig
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent
import dev.catellite.thecorrupted.events.PlayerLocationEvents
import dev.catellite.thecorrupted.events.TestCorruptedEvent
import dev.catellite.thecorrupted.events.WorkstationEvents
import dev.catellite.thecorrupted.events.registry.CorruptedEventRegistry
import net.neoforged.neoforge.common.NeoForge
import org.slf4j.Logger

@Mod(TheCorrupted.MODID)
class TheCorrupted(
    modEventBus: IEventBus,
    modContainer: ModContainer
) {

    init {
        TheCorruptedCreativeTabs.register(modEventBus)
        TheCorruptedItems.register(modEventBus)
        TheCorruptedBlocks.register(modEventBus)

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC)

        modEventBus.addListener(TheCorruptedDataGenerators::gatherData)

        modEventBus.addListener(this::commonSetup)

        NeoForge.EVENT_BUS.addListener(PlayerLocationEvents::onPlayerTick)
        NeoForge.EVENT_BUS.addListener(PlayerLocationEvents::onPlayerSleep)
        NeoForge.EVENT_BUS.addListener(WorkstationEvents::onRightClickBlock)
        NeoForge.EVENT_BUS.addListener(WorkstationEvents::onContainerOpen)
        NeoForge.EVENT_BUS.addListener(BlockPlacementEvents::onBlockPlace)
        NeoForge.EVENT_BUS.addListener(BlockPlacementEvents::onBlockBreak)

        CorruptedEventRegistry.register(TestCorruptedEvent())
    }

    private fun commonSetup(event: FMLCommonSetupEvent) {
        LOGGER.info("The Corrupted")
    }

    companion object {
        const val MODID = "thecorrupted"
        val LOGGER: Logger = LogUtils.getLogger()
    }
}
