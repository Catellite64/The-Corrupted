package dev.catellite.thecorrupted.registry

import dev.catellite.thecorrupted.TheCorrupted
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredRegister
import java.util.function.Supplier

object TheCorruptedCreativeTabs {

    val CREATIVE_MODE_TAB =
        DeferredRegister.create<CreativeModeTab>(
            Registries.CREATIVE_MODE_TAB,
            TheCorrupted.MODID
        )

    val DEV_TAB = CREATIVE_MODE_TAB.register(
        "dev_tab",
        Supplier {
            CreativeModeTab.builder()
                .icon { ItemStack(Items.OBSIDIAN) }
                .title(Component.translatable("itemGroup.thecorrupted.dev_tab"))
                .displayItems { parameters, output ->
                    output.accept(TheCorruptedItems.TEST_ITEM.get())
                    output.accept(TheCorruptedBlocks.TEST_BLOCK.get())
                }
                .build()
        }
    )

    @JvmStatic
    fun register(eventBus: IEventBus) {
        CREATIVE_MODE_TAB.register(eventBus)
    }
}
