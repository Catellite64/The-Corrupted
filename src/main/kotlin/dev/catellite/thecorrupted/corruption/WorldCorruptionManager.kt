package dev.catellite.thecorrupted.corruption

object WorldCorruptionManager {

    const val POINTS_PER_LEVEL = 1000
    const val MAX_LEVEL = 50

    fun addPoints(savedData: WorldCorruptionSavedData, amount: Int) {
        require(amount >= 0) {
            "Corruption points cannot be negative"
        }

        val data = savedData.corruption

        if (data.level >= MAX_LEVEL) return

        data.points += amount

        while (data.points >= POINTS_PER_LEVEL && data.level < MAX_LEVEL) {
            data.points -= POINTS_PER_LEVEL
            data.level++
        }

        if (data.level == MAX_LEVEL) {
            data.points = 0
        }

        savedData.markChanged()
    }

    fun removePoints(savedData: WorldCorruptionSavedData, amount: Int) {
        require(amount >= 0) {
            "Corruption points cannot be negative"
        }

        val data = savedData.corruption
        var remaining = amount

        while (remaining > 0 && (data.level > 1 || data.points > 0)) {
            if (data.points >= remaining) {
                data.points -= remaining
                remaining = 0
            } else {
                remaining -= data.points
                data.level--
                data.points = POINTS_PER_LEVEL
            }
        }

        savedData.markChanged()
    }
}