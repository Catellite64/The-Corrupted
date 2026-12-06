package dev.catellite.thecorrupted.datagen

import net.neoforged.neoforge.data.event.GatherDataEvent

object TheCorruptedDataGenerators {

    fun gatherData(event: GatherDataEvent) {
        val generator = event.generator
        val output = generator.packOutput
        val existingFileHelper = event.existingFileHelper

        // Client-side resources
        generator.addProvider(
            event.includeClient(),
            TheCorruptedBlockStateProvider(output, existingFileHelper)
        )

        generator.addProvider(
            event.includeClient(),
            TheCorruptedItemModelProvider(output, existingFileHelper)
        )

        generator.addProvider(
            event.includeClient(),
            TheCorruptedLanguageProvider(output)
        )

        // Server-side data
        generator.addProvider(
            event.includeServer()
        ) {
            TheCorruptedLootTableProvider(output, event.lookupProvider)
        }

        generator.addProvider(
            event.includeServer(),
            TheCorruptedRecipeProvider(output, event.lookupProvider)
        )

    }
}