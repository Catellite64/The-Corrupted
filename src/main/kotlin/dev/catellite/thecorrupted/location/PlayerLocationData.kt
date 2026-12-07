package dev.catellite.thecorrupted.location

import net.minecraft.core.BlockPos
import net.minecraft.resources.ResourceLocation
import java.util.UUID

data class PlayerLocationData(
    val playerId: UUID,

    var currentLocation: SavedLocation? = null,

    val frequentLocations: MutableList<FrequentLocation> = mutableListOf(),

    var lastSleptLocation: SavedLocation? = null,

    val homeLocations: MutableList<HomeLocation> = mutableListOf(),

    var lastInteractedBlock: InteractedBlock? = null,

    val usedWorkstations: MutableMap<ResourceLocation, MutableList<InteractedBlock>> = mutableMapOf(),

    val playerPlacedBlocks: MutableMap<ResourceLocation, MutableSet<SavedLocation>> = mutableMapOf(),
)

data class SavedLocation(
    val position: BlockPos,
    val dimension: ResourceLocation
)

data class FrequentLocation(
    val location: SavedLocation,
    var visitCount: Int = 0,
    var timeSpentTicks: Long = 0,
    var lastVisited: Long = 0
)

data class HomeLocation(
    val location: SavedLocation,
    var lastUsed: Long = 0
)

data class InteractedBlock(
    val position: BlockPos,
    val dimension: ResourceLocation,
    val blockType: ResourceLocation,
    var lastInteraction: Long
)
