package dev.catellite.thecorrupted.events.registry

import net.minecraft.resources.ResourceLocation

data class EventBlockConfig(
    val allowedBlocks: Set<ResourceLocation> = emptySet(),
    val excludedBlocks: Set<ResourceLocation> = emptySet()
)