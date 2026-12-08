package dev.catellite.thecorrupted.corruption

data class WorldCorruptionData(
    var level: Int = 1,
    var points: Int = 0
) {
    val stage: Int
        get() = ((level - 1) / 10) + 1

    init {
        require(level in 1..50) {
            "Corruption level must be between 1 and 50"
        }

        require(points in 0..999) {
            "Corruption points must be between 0 and 999"
        }
    }
}