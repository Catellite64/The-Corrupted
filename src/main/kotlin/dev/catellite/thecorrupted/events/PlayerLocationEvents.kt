package dev.catellite.thecorrupted.events

import dev.catellite.thecorrupted.location.HomeDetector
import dev.catellite.thecorrupted.location.PlayerLocationManager
import dev.catellite.thecorrupted.location.PlayerLocationTracker
import dev.catellite.thecorrupted.location.SavedLocation
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerPlayer
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent
import net.neoforged.neoforge.event.tick.PlayerTickEvent

object PlayerLocationEvents {

    private val tracker = PlayerLocationTracker()

    fun onPlayerTick(event: PlayerTickEvent.Post) {
        val player = event.entity as? ServerPlayer ?: return
        val gameTime = player.level().gameTime

        if (gameTime % PlayerLocationTracker.TRACKING_INTERVAL != 0L) {
            return
        }

        val savedData = PlayerLocationManager.getSavedData(player.server)
        val data = savedData.getOrCreate(player.uuid)

        tracker.recordPosition(
            data = data,
            position = BlockPos.containing(player.position()),
            dimension = player.level().dimension().location(),
            gameTime = gameTime
        )

        savedData.markChanged()
    }

    fun onPlayerSleep(event: CanPlayerSleepEvent) {
        if (event.problem != null) return

        val player = event.entity

        val savedData = PlayerLocationManager.getSavedData(player.server)
        val data = savedData.getOrCreate(player.uuid)

        data.lastSleptLocation = SavedLocation(
            position = event.pos.immutable(),
            dimension = event.level.dimension().location()
        )

        HomeDetector.updateHome(
            data = data,
            gameTime = player.level().gameTime
        )

        savedData.markChanged()
    }
}
