package dev.catellite.thecorrupted.client

import dev.catellite.thecorrupted.TheCorrupted
import net.minecraft.network.chat.Component
import net.neoforged.api.distmarker.Dist
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber

@Mod(value = TheCorrupted.MODID, dist = [Dist.CLIENT])
@EventBusSubscriber(
    modid = TheCorrupted.MODID,
    value = [Dist.CLIENT]
)
class TheCorruptedClient {

    init {
        TheCorrupted.LOGGER.info("The Corrupted Client Is Working")
    }

    companion object {

        @JvmStatic
        @SubscribeEvent
        fun onItemTooltip(event: ItemTooltipEvent) {
            val item = event.itemStack.item

            when (item) {
                dev.catellite.thecorrupted.registry.TheCorruptedItems.TEST_ITEM.get() -> {
                    event.toolTip.add(
                        Component.translatable("item.thecorrupted.test_item.desc")
                    )
                }

                dev.catellite.thecorrupted.registry.TheCorruptedBlocks.TEST_BLOCK.get().asItem() -> {
                    event.toolTip.add(
                        Component.translatable("block.thecorrupted.test_block.desc")
                    )
                }
            }
        }
    }
}
