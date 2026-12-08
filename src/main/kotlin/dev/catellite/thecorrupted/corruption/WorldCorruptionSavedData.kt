package dev.catellite.thecorrupted.corruption

import net.minecraft.core.HolderLookup
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.Tag
import net.minecraft.server.MinecraftServer
import net.minecraft.world.level.saveddata.SavedData

class WorldCorruptionSavedData : SavedData() {

    val corruption = WorldCorruptionData()

    fun markChanged() {
        setDirty()
    }

    override fun save(
        tag: CompoundTag,
        registries: HolderLookup.Provider
    ): CompoundTag {

        tag.putInt("level", corruption.level)
        tag.putInt("points", corruption.points)

        return tag
    }

    companion object {

        const val DATA_NAME = "thecorrupted_world_corruption"

        val FACTORY = SavedData.Factory(
            ::WorldCorruptionSavedData,
            ::load,
            null
        )

        fun load(
            tag: CompoundTag,
            registries: HolderLookup.Provider
        ): WorldCorruptionSavedData {

            val savedData = WorldCorruptionSavedData()

            val level = if (tag.contains("level", Tag.TAG_INT.toInt())) {
                tag.getInt("level").coerceIn(1, 50)
            } else {
                1
            }

            val points = if (tag.contains("points", Tag.TAG_INT.toInt())) {
                tag.getInt("points").coerceIn(0, 999)
            } else {
                0
            }

            savedData.corruption.level = level
            savedData.corruption.points =
                if (level == 50) 0 else points

            return savedData
        }

        fun getSavedData(server: MinecraftServer): WorldCorruptionSavedData {
            return server.overworld().dataStorage.computeIfAbsent(
                FACTORY,
                DATA_NAME
            )
        }

    }
}