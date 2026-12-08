package dev.catellite.thecorrupted.events.registry

data class EventLocationConfig(
    val modes: Set<EventLocationMode> = setOf(EventLocationMode.ANYWHERE),
    val targets: Set<EventLocationTarget> = emptySet(),
    val excludedTargets: Set<EventLocationTarget> = emptySet(),
    val radius: Int = 32
) {
    init {
        require(radius >= 0) {
            "Event location radius cannot be negative"
        }
    }
}