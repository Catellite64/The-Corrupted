package dev.catellite.thecorrupted.registry

import dev.catellite.thecorrupted.block.CorruptedStone
import dev.catellite.thecorrupted.block.TestBlock
import net.neoforged.bus.api.IEventBus

object TheCorruptedBlocks {

    val TEST_BLOCK = TheCorruptedReg.block("test_block") {
        TestBlock()
    }

    @JvmStatic
    fun register(eventBus: IEventBus) {
        TheCorruptedReg.BLOCKS.register(eventBus)
    }
}
