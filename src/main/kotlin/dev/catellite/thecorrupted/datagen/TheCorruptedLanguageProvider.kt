package dev.catellite.thecorrupted.datagen

import dev.catellite.thecorrupted.TheCorrupted
import dev.catellite.thecorrupted.registry.TheCorruptedReg
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.LanguageProvider

class TheCorruptedLanguageProvider(
    output: PackOutput
) : LanguageProvider(output, TheCorrupted.MODID, "en_us") {

    private val blockDescriptions = mapOf(
        "test_block" to "Dev Test Block"
    )

    private val itemDescriptions = mapOf(
        "test_item" to "Dev Test Item"
    )

    override fun addTranslations() {

        // Blocks
        for (block in TheCorruptedReg.DATA_BLOCKS) {
            val path = block.id.path
            val name = formatName(path)

            addBlock(block, name)

            blockDescriptions[path]?.let {
                add("block.${TheCorrupted.MODID}.$path.desc", it)
            }
        }

        // Items
        for (item in TheCorruptedReg.DATA_ITEMS) {
            val path = item.id.path
            val name = formatName(path)

            addItem(item, name)

            itemDescriptions[path]?.let {
                add("item.${TheCorrupted.MODID}.$path.desc", it)
            }
        }

        add(
            "itemGroup.${TheCorrupted.MODID}.dev_tab",
            "The Corrupted Developer Tab"
        )
    }

    private fun formatName(path: String): String {
        return path.split("_").joinToString(" ") {
            it.replaceFirstChar { char -> char.uppercase() }
        }
    }
}