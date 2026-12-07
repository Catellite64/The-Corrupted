package dev.catellite.thecorrupted.events

import dev.catellite.thecorrupted.location.PlayerLocationManager
import dev.catellite.thecorrupted.location.SavedLocation
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.server.level.ServerPlayer
import net.neoforged.neoforge.event.level.BlockEvent

object BlockPlacementEvents {

    fun onBlockPlace(event: BlockEvent.EntityPlaceEvent) {
        val player = event.entity as? ServerPlayer ?: return

        val blockType = BuiltInRegistries.BLOCK
            .getKey(event.placedBlock.block)

        val location = SavedLocation(
            position = event.pos.immutable(),
            dimension = player.level().dimension().location()
        )

        val savedData = PlayerLocationManager
            .getSavedData(player.server)

        val data = savedData.getOrCreate(player.uuid)

        data.playerPlacedBlocks
            .getOrPut(blockType) { mutableSetOf() }
            .add(location)

        savedData.markChanged()
    }

    fun onBlockBreak(event: BlockEvent.BreakEvent) {
        val player = event.player as? ServerPlayer ?: return

        val blockType = BuiltInRegistries.BLOCK
            .getKey(event.state.block)

        val savedData = PlayerLocationManager
            .getSavedData(player.server)

        val data = savedData.getOrCreate(player.uuid)

        val dimension = player.level().dimension().location()
        val brokenPosition = event.pos

        // Remove player-placed block records.
        if (blockType.path.endsWith("_bed")) {
            val bedTypes = data.playerPlacedBlocks.keys
                .filter { it.path.endsWith("_bed") }

            for (bedType in bedTypes) {
                data.playerPlacedBlocks[bedType]?.removeIf {
                    it.dimension == dimension &&
                            it.position.distSqr(brokenPosition) <= 1.0
                }

                if (data.playerPlacedBlocks[bedType]?.isEmpty() == true) {
                    data.playerPlacedBlocks.remove(bedType)
                }
            }

            // Remove the associated home.
            data.homeLocations.removeIf { home ->
                home.location.dimension == dimension &&
                        home.location.position.distSqr(brokenPosition) <= 1.0
            }
        } else {
            data.playerPlacedBlocks[blockType]?.removeIf {
                it.dimension == dimension &&
                        it.position == brokenPosition
            }

            if (data.playerPlacedBlocks[blockType]?.isEmpty() == true) {
                data.playerPlacedBlocks.remove(blockType)
            }
        }

        savedData.markChanged()
    }
}
