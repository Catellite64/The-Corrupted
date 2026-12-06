package dev.catellite.thecorrupted.datagen

import dev.catellite.thecorrupted.TheCorrupted
import dev.catellite.thecorrupted.registry.TheCorruptedReg
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.client.model.generators.ItemModelProvider
import net.neoforged.neoforge.common.data.ExistingFileHelper

class TheCorruptedItemModelProvider(
    output: PackOutput,
    existingFileHelper: ExistingFileHelper
) : ItemModelProvider(
    output,
    TheCorrupted.MODID,
    existingFileHelper
) {

    override fun registerModels() {
        for (item in TheCorruptedReg.DATA_ITEMS) {
            basicItem(item.get())
        }
    }
}