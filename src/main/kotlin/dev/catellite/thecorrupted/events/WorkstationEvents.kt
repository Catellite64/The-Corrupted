package dev.catellite.thecorrupted.events

import dev.catellite.thecorrupted.location.HomeDetector
import dev.catellite.thecorrupted.location.InteractedBlock
import dev.catellite.thecorrupted.location.PlayerLocationManager
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.inventory.BlastFurnaceMenu
import net.minecraft.world.inventory.CraftingMenu
import net.minecraft.world.inventory.FurnaceMenu
import net.minecraft.world.inventory.SmokerMenu
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent
import java.util.UUID

object WorkstationEvents {

    private data class PendingUse(
        val position: BlockPos,
        val blockType: ResourceLocation,
        val gameTime: Long
    )

    private val pendingUses = mutableMapOf<UUID, PendingUse>()

    fun onRightClickBlock(event: PlayerInteractEvent.RightClickBlock) {
        val player = event.entity as? ServerPlayer ?: return

        val blockState = player.level().getBlockState(event.pos)
        val blockType = BuiltInRegistries.BLOCK.getKey(blockState.block)

        if (blockType !in WORKSTATIONS) {
            pendingUses.remove(player.uuid)
            return
        }

        pendingUses[player.uuid] = PendingUse(
            position = event.pos.immutable(),
            blockType = blockType,
            gameTime = player.level().gameTime
        )
    }

    fun onContainerOpen(event: PlayerContainerEvent.Open) {
        val player = event.entity as? ServerPlayer ?: return
        val pending = pendingUses.remove(player.uuid) ?: return

        val gameTime = player.level().gameTime

        if (gameTime - pending.gameTime > 1L) return

        val menu = event.container

        val validMenu = when (pending.blockType) {
            CRAFTING_TABLE -> menu is CraftingMenu
            FURNACE -> menu is FurnaceMenu
            BLAST_FURNACE -> menu is BlastFurnaceMenu
            SMOKER -> menu is SmokerMenu
            else -> false
        }

        if (!validMenu) return

        val savedData = PlayerLocationManager.getSavedData(player.server)
        val data = savedData.getOrCreate(player.uuid)

        val interactions = data.usedWorkstations.getOrPut(
            pending.blockType
        ) {
            mutableListOf()
        }

        interactions.removeAll {
            it.position == pending.position &&
                    it.dimension == player.level().dimension().location()
        }

        interactions.add(
            InteractedBlock(
                position = pending.position,
                dimension = player.level().dimension().location(),
                blockType = pending.blockType,
                lastInteraction = gameTime
            )
        )

        while (interactions.size > 5) {
            interactions.removeAt(0)
        }

        HomeDetector.updateHome(
            data = data,
            gameTime = gameTime
        )
        savedData.markChanged()

    }

    private val CRAFTING_TABLE = ResourceLocation.withDefaultNamespace("crafting_table")
    private val FURNACE = ResourceLocation.withDefaultNamespace("furnace")
    private val BLAST_FURNACE = ResourceLocation.withDefaultNamespace("blast_furnace")
    private val SMOKER = ResourceLocation.withDefaultNamespace("smoker")

    private val WORKSTATIONS = setOf(
        CRAFTING_TABLE,
        FURNACE,
        BLAST_FURNACE,
        SMOKER
    )
}