package dev.catellite.thecorrupted.events.registry

import net.minecraft.server.level.ServerPlayer

object EventEligibilityChecker {

    fun checkDimension(
        event: CorruptedEvent,
        player: ServerPlayer
    ): Boolean {

        val allowedDimensions = event.dimensionConfig.allowedDimensions

        // Empty means all dimensions are allowed.
        if (allowedDimensions.isEmpty()) {
            return true
        }

        val currentDimension = player.level().dimension().location()

        return currentDimension in allowedDimensions
    }
}