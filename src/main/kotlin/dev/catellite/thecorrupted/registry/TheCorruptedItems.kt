package dev.catellite.thecorrupted.registry

import dev.catellite.thecorrupted.item.CorruptedShard
import dev.catellite.thecorrupted.item.TestItem
import net.neoforged.bus.api.IEventBus

object TheCorruptedItems {

    val TEST_ITEM = TheCorruptedReg.item("test_item") {
        TestItem()
    }

    @JvmStatic
    fun register(eventBus: IEventBus) {
        TheCorruptedReg.ITEMS.register(eventBus)
    }

}
