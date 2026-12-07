package dev.catellite.thecorrupted.location

import net.minecraft.server.MinecraftServer

object PlayerLocationManager {

    fun getSavedData(server: MinecraftServer): PlayerLocationSavedData {
        return server.overworld().dataStorage.computeIfAbsent(
            PlayerLocationSavedData.FACTORY,
            PlayerLocationSavedData.DATA_NAME
        )
    }
}
