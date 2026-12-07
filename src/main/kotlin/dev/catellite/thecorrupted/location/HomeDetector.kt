package dev.catellite.thecorrupted.location

object HomeDetector {

    const val MAX_HOMES = 5
    const val HOME_RADIUS = 30

    fun updateHome(data: PlayerLocationData, gameTime: Long) {
        val bed = data.lastSleptLocation ?: return

        val playerPlacedBed = data.playerPlacedBlocks.any { (blockType, locations) ->
            blockType.path.endsWith("_bed") &&
                    locations.any { placed ->
                        placed.dimension == bed.dimension &&
                                placed.position.distSqr(bed.position) <= 1.0
                    }
        }

        if (!playerPlacedBed) return

        val workstationTypes = setOf(
            "crafting_table",
            "furnace",
            "blast_furnace",
            "smoker"
        )

        val hasNearbyWorkstation = workstationTypes.any { name ->
            val blockType = net.minecraft.resources.ResourceLocation
                .withDefaultNamespace(name)

            val placedLocations = data.playerPlacedBlocks[blockType] ?: return@any false
            val usedLocations = data.usedWorkstations[blockType] ?: return@any false

            placedLocations.any { placed ->
                placed.dimension == bed.dimension &&
                        bed.position.distSqr(placed.position) <=
                        HOME_RADIUS.toDouble() * HOME_RADIUS &&
                        usedLocations.any {
                            it.position == placed.position &&
                                    it.dimension == placed.dimension
                        }
            }
        }

        if (!hasNearbyWorkstation) return

        val existingHome = data.homeLocations.firstOrNull {
            it.location.position == bed.position &&
                    it.location.dimension == bed.dimension
        }

        if (existingHome != null) {
            existingHome.lastUsed = gameTime
        } else {
            data.homeLocations.add(
                HomeLocation(
                    location = bed,
                    lastUsed = gameTime
                )
            )
        }

        while (data.homeLocations.size > MAX_HOMES) {
            val oldestHome = data.homeLocations.minByOrNull {
                it.lastUsed
            } ?: break

            data.homeLocations.remove(oldestHome)
        }
    }
}