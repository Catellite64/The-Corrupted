package dev.catellite.thecorrupted.client

import dev.catellite.thecorrupted.TheCorrupted
import net.neoforged.api.distmarker.Dist
import net.neoforged.fml.common.Mod

@Mod(value = TheCorrupted.MODID, dist = [Dist.CLIENT])
class TheCorruptedClient {

    init {
        TheCorrupted.LOGGER.info("The Corrupted Client Is Working")
    }
}
