package dev.catellite.thecorrupted.events.registry

import net.minecraft.resources.ResourceLocation

data class EventDimensionConfig(
    val allowedDimensions: Set<ResourceLocation> = emptySet()
)