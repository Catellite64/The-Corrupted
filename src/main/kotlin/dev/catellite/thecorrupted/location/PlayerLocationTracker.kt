package dev.catellite.thecorrupted.location

import net.minecraft.core.BlockPos
import net.minecraft.resources.ResourceLocation

class PlayerLocationTracker {

    companion object {
        const val TRACKING_INTERVAL = 600L // 30 seconds
        const val LOCATION_RADIUS = 32
        const val MAX_LOCATIONS = 50
    }

    fun recordPosition(
        data: PlayerLocationData,
        position: BlockPos,
        dimension: ResourceLocation,
        gameTime: Long
    ) {
        val savedPosition = SavedLocation(
            position = position.immutable(),
            dimension = dimension
        )

        val nearbyLocation = data.frequentLocations.firstOrNull {
            it.location.dimension == dimension &&
                    isWithinRadius(it.location.position, position)
        }

        if (nearbyLocation != null) {
            val previousLocation = data.currentLocation

            nearbyLocation.timeSpentTicks += TRACKING_INTERVAL
            nearbyLocation.lastVisited = gameTime

            if (previousLocation == null ||
                previousLocation.dimension != dimension ||
                !isWithinRadius(nearbyLocation.location.position, previousLocation.position)
            ) {
                nearbyLocation.visitCount++
            }

        } else {
            if (data.frequentLocations.size >= MAX_LOCATIONS) {
                val leastVisited = data.frequentLocations.minByOrNull {
                    it.lastVisited
                }

                if (leastVisited != null) {
                    data.frequentLocations.remove(leastVisited)
                }
            }

            data.frequentLocations.add(
                FrequentLocation(
                    location = savedPosition,
                    visitCount = 1,
                    timeSpentTicks = 0,
                    lastVisited = gameTime
                )
            )
        }

        data.currentLocation = savedPosition

    }

    private fun isWithinRadius(
        first: BlockPos,
        second: BlockPos
    ): Boolean {
        val dx = first.x.toLong() - second.x
        val dy = first.y.toLong() - second.y
        val dz = first.z.toLong() - second.z

        return dx * dx + dy * dy + dz * dz <=
                LOCATION_RADIUS.toLong() * LOCATION_RADIUS
    }

}
