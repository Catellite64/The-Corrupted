package dev.catellite.thecorrupted.datagen

import dev.catellite.thecorrupted.registry.TheCorruptedReg
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.data.loot.LootTableProvider
import net.minecraft.data.loot.BlockLootSubProvider
import net.minecraft.world.flag.FeatureFlags
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets
import java.util.concurrent.CompletableFuture

class TheCorruptedLootTableProvider(
    output: PackOutput,
    registries: CompletableFuture<HolderLookup.Provider>
) : LootTableProvider(
    output,
    emptySet(),
    listOf(
        SubProviderEntry(
            ::TheCorruptedBlockLootSubProvider,
            LootContextParamSets.BLOCK
        )
    ),
    registries
)

class TheCorruptedBlockLootSubProvider(
    lookupProvider: HolderLookup.Provider
) : BlockLootSubProvider(
    emptySet(),
    FeatureFlags.DEFAULT_FLAGS,
    lookupProvider
) {

    override fun generate() {
        for (block in TheCorruptedReg.DATA_BLOCKS) {
            dropSelf(block.get())
        }
    }

    override fun getKnownBlocks(): Iterable<Block> {
        return TheCorruptedReg.DATA_BLOCKS.map { it.get() }
    }
}
