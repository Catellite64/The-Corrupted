package dev.catellite.thecorrupted.events.registry

abstract class CorruptedEvent(
    val id: String,
    val baseWeight: Double,
    val locationConfig: EventLocationConfig = EventLocationConfig(),
    val blockConfig: EventBlockConfig = EventBlockConfig(),
    val dimensionConfig: EventDimensionConfig = EventDimensionConfig(),
    val corruptionConfig: EventCorruptionConfig = EventCorruptionConfig(),
    val eligibilityConfig: EventEligibilityConfig = EventEligibilityConfig(),
    val requirements: Set<EventRequirement> = emptySet()
) {
    init {
        require(id.isNotBlank()) {
            "Corrupted event ID cannot be blank"
        }

        require(baseWeight.isFinite() && baseWeight >= 0.0) {
            "Corrupted event weight must be finite and non-negative"
        }
    }
}