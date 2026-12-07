package dev.catellite.thecorrupted.location

import net.minecraft.core.BlockPos
import net.minecraft.core.HolderLookup
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.Tag
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.saveddata.SavedData
import java.util.UUID

class PlayerLocationSavedData : SavedData() {

    val players = mutableMapOf<UUID, PlayerLocationData>()

    fun getOrCreate(playerId: UUID): PlayerLocationData {
        return players.getOrPut(playerId) {
            PlayerLocationData(playerId = playerId)
        }
    }

    fun markChanged() {
        setDirty()
    }

    override fun save(
        tag: CompoundTag,
        registries: HolderLookup.Provider
    ): CompoundTag {

        val playerList = ListTag()

        for ((playerId, data) in players) {
            val playerTag = CompoundTag()

            playerTag.putUUID("playerId", playerId)

            data.currentLocation?.let {
                playerTag.put("currentLocation", saveLocation(it))
            }

            data.lastSleptLocation?.let {
                playerTag.put("lastSleptLocation", saveLocation(it))
            }

            val homeList = ListTag()

            for (home in data.homeLocations) {
                val homeTag = CompoundTag()

                homeTag.put("location", saveLocation(home.location))
                homeTag.putLong("lastUsed", home.lastUsed)

                homeList.add(homeTag)
            }

            playerTag.put("homeLocations", homeList)

            val locations = ListTag()

            for (location in data.frequentLocations) {
                val locationTag = CompoundTag()

                locationTag.put("location", saveLocation(location.location))
                locationTag.putInt("visitCount", location.visitCount)
                locationTag.putLong("timeSpentTicks", location.timeSpentTicks)
                locationTag.putLong("lastVisited", location.lastVisited)

                locations.add(locationTag)
            }

            playerTag.put("frequentLocations", locations)

            data.lastInteractedBlock?.let {
                val blockTag = CompoundTag()

                blockTag.putLong("position", it.position.asLong())
                blockTag.putString("dimension", it.dimension.toString())
                blockTag.putString("blockType", it.blockType.toString())
                blockTag.putLong("lastInteraction", it.lastInteraction)

                playerTag.put("lastInteractedBlock", blockTag)
            }

            val workstationList = ListTag()

            for ((workstationType, interactions) in data.usedWorkstations) {
                val workstationTag = CompoundTag()

                workstationTag.putString(
                    "workstationType",
                    workstationType.toString()
                )

                val interactionList = ListTag()

                for (interaction in interactions.takeLast(5)) {
                    val interactionTag = CompoundTag()

                    interactionTag.putLong("position", interaction.position.asLong())
                    interactionTag.putString("dimension", interaction.dimension.toString())
                    interactionTag.putLong("lastInteraction", interaction.lastInteraction)

                    interactionList.add(interactionTag)
                }

                workstationTag.put("interactions", interactionList)
                workstationList.add(workstationTag)
            }

            playerTag.put("usedWorkstations", workstationList)

            val placedBlocksList = ListTag()

            for ((blockType, locations) in data.playerPlacedBlocks) {
                val blockTag = CompoundTag()

                blockTag.putString("blockType", blockType.toString())

                val locationList = ListTag()

                for (location in locations) {
                    locationList.add(saveLocation(location))
                }

                blockTag.put("locations", locationList)
                placedBlocksList.add(blockTag)
            }

            playerTag.put("playerPlacedBlocks", placedBlocksList)

            playerList.add(playerTag)
        }

        tag.put("players", playerList)

        return tag
    }

    private fun saveLocation(location: SavedLocation): CompoundTag {
        val tag = CompoundTag()

        tag.putLong("position", location.position.asLong())
        tag.putString("dimension", location.dimension.toString())

        return tag
    }

    companion object {

        const val DATA_NAME = "thecorrupted_player_locations"

        val FACTORY = SavedData.Factory(
            ::PlayerLocationSavedData,
            ::load,
            null
        )

        fun load(
            tag: CompoundTag,
            registries: HolderLookup.Provider
        ): PlayerLocationSavedData {

            val savedData = PlayerLocationSavedData()

            val playerList = tag.getList(
                "players",
                Tag.TAG_COMPOUND.toInt()
            )

            for (i in 0 until playerList.size) {
                val playerTag = playerList.getCompound(i)

                val playerId = playerTag.getUUID("playerId")

                val data = PlayerLocationData(playerId = playerId)

                if (playerTag.contains("currentLocation", Tag.TAG_COMPOUND.toInt())) {
                    data.currentLocation = loadLocation(
                        playerTag.getCompound("currentLocation")
                    )
                }

                if (playerTag.contains("lastSleptLocation", Tag.TAG_COMPOUND.toInt())) {
                    data.lastSleptLocation = loadLocation(
                        playerTag.getCompound("lastSleptLocation")
                    )
                }

                // Load homes.
                val homeList = playerTag.getList(
                    "homeLocations",
                    Tag.TAG_COMPOUND.toInt()
                )

                for (j in 0 until homeList.size) {
                    val homeTag = homeList.getCompound(j)

                    data.homeLocations.add(
                        HomeLocation(
                            location = loadLocation(homeTag.getCompound("location")),
                            lastUsed = homeTag.getLong("lastUsed")
                        )
                    )
                }

                // Enforce the maximum of five homes.
                while (data.homeLocations.size > HomeDetector.MAX_HOMES) {
                    val oldestHome = data.homeLocations.minByOrNull {
                        it.lastUsed
                    } ?: break

                    data.homeLocations.remove(oldestHome)
                }

                // Load frequent locations.
                val locations = playerTag.getList(
                    "frequentLocations",
                    Tag.TAG_COMPOUND.toInt()
                )

                for (j in 0 until locations.size) {
                    val locationTag = locations.getCompound(j)

                    data.frequentLocations.add(
                        FrequentLocation(
                            location = loadLocation(
                                locationTag.getCompound("location")
                            ),
                            visitCount = locationTag.getInt("visitCount"),
                            timeSpentTicks = locationTag.getLong("timeSpentTicks"),
                            lastVisited = locationTag.getLong("lastVisited")
                        )
                    )
                }

                // Enforce the maximum of fifty frequent locations.
                while (data.frequentLocations.size > PlayerLocationTracker.MAX_LOCATIONS) {
                    val oldestLocation = data.frequentLocations.minByOrNull {
                        it.lastVisited
                    } ?: break

                    data.frequentLocations.remove(oldestLocation)
                }

                if (playerTag.contains("lastInteractedBlock", Tag.TAG_COMPOUND.toInt())) {
                    val blockTag = playerTag.getCompound("lastInteractedBlock")

                    data.lastInteractedBlock = InteractedBlock(
                        position = BlockPos.of(blockTag.getLong("position")),
                        dimension = ResourceLocation.parse(
                            blockTag.getString("dimension")
                        ),
                        blockType = ResourceLocation.parse(
                            blockTag.getString("blockType")
                        ),
                        lastInteraction = blockTag.getLong("lastInteraction")
                    )
                }

                // Load used workstations.
                val workstationList = playerTag.getList(
                    "usedWorkstations",
                    Tag.TAG_COMPOUND.toInt()
                )

                for (j in 0 until workstationList.size) {
                    val workstationTag = workstationList.getCompound(j)

                    val workstationType = ResourceLocation.parse(
                        workstationTag.getString("workstationType")
                    )

                    val interactionList = workstationTag.getList(
                        "interactions",
                        Tag.TAG_COMPOUND.toInt()
                    )

                    val interactions = mutableListOf<InteractedBlock>()

                    for (k in 0 until interactionList.size) {
                        val interactionTag = interactionList.getCompound(k)

                        interactions.add(
                            InteractedBlock(
                                position = BlockPos.of(interactionTag.getLong("position")),
                                dimension = ResourceLocation.parse(
                                    interactionTag.getString("dimension")
                                ),
                                blockType = workstationType,
                                lastInteraction = interactionTag.getLong("lastInteraction")
                            )
                        )
                    }

                    data.usedWorkstations[workstationType] =
                        interactions.takeLast(5).toMutableList()
                }

                // Load player-placed blocks.
                val placedBlocksList = playerTag.getList(
                    "playerPlacedBlocks",
                    Tag.TAG_COMPOUND.toInt()
                )

                for (j in 0 until placedBlocksList.size) {
                    val blockTag = placedBlocksList.getCompound(j)

                    val blockType = ResourceLocation.parse(
                        blockTag.getString("blockType")
                    )

                    val locationList = blockTag.getList(
                        "locations",
                        Tag.TAG_COMPOUND.toInt()
                    )

                    val placedLocations = mutableSetOf<SavedLocation>()

                    for (k in 0 until locationList.size) {
                        placedLocations.add(
                            loadLocation(locationList.getCompound(k))
                        )
                    }

                    data.playerPlacedBlocks[blockType] = placedLocations
                }

                savedData.players[playerId] = data
            }

            return savedData
        }

        private fun loadLocation(tag: CompoundTag): SavedLocation {
            return SavedLocation(
                position = BlockPos.of(tag.getLong("position")),
                dimension = ResourceLocation.parse(
                    tag.getString("dimension")
                )
            )
        }
    }
}
