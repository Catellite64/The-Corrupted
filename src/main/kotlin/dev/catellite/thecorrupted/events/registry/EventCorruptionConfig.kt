package dev.catellite.thecorrupted.events.registry

data class EventCorruptionConfig(
    val minimumLevel: Int? = null,
    val maximumLevel: Int? = null
) {
    init {
        require(minimumLevel == null || minimumLevel in 1..10) {
            "Minimum corruption level must be between 1 and 10"
        }

        require(maximumLevel == null || maximumLevel in 1..10) {
            "Maximum corruption level must be between 1 and 10"
        }

        require(
            minimumLevel == null ||
                    maximumLevel == null ||
                    minimumLevel <= maximumLevel
        ) {
            "Minimum corruption level cannot exceed maximum level"
        }
    }
}