package dev.catellite.thecorrupted.datagen

import dev.catellite.thecorrupted.TheCorrupted
import dev.catellite.thecorrupted.registry.TheCorruptedReg
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.client.model.generators.BlockStateProvider
import net.neoforged.neoforge.common.data.ExistingFileHelper

class TheCorruptedBlockStateProvider(
    output: PackOutput,
    existingFileHelper: ExistingFileHelper
) : BlockStateProvider(
    output,
    TheCorrupted.MODID,
    existingFileHelper
) {

    override fun registerStatesAndModels() {
        for (block in TheCorruptedReg.DATA_BLOCKS) {
            val registeredBlock = block.get()

            simpleBlockWithItem(
                registeredBlock,
                cubeAll(registeredBlock)
            )
        }
    }
}