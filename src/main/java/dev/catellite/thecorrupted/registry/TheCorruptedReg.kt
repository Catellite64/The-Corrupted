package dev.catellite.thecorrupted.registry

import dev.catellite.thecorrupted.TheCorrupted
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredItem
import net.neoforged.neoforge.registries.DeferredRegister
import java.util.function.Supplier

object TheCorruptedReg {

    val BLOCKS = DeferredRegister.createBlocks(TheCorrupted.MODID)
    val ITEMS = DeferredRegister.createItems(TheCorrupted.MODID)

    fun <T : Block> block(
        name: String,
        block: () -> T
    ): DeferredBlock<T> {

        val registeredBlock = BLOCKS.register(
            name,
            Supplier { block() }
        )

        ITEMS.register(
            name,
            Supplier {
                BlockItem(registeredBlock.get(), Item.Properties())
            }
        )

        return registeredBlock
    }

    fun item(
        name: String,
        item: () -> Item
    ): DeferredItem<Item> {
        return ITEMS.register(
            name,
            Supplier {
                item()
            }
        )
    }
}
