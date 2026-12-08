package dev.catellite.thecorrupted.events.registry

data class EventEligibilityConfig(
    val minimumRequirementsMet: Int = 1
) {
    init {
        require(minimumRequirementsMet >= 0) {
            "Minimum requirements met cannot be negative"
        }
    }
}