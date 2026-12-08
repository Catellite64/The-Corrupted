package dev.catellite.thecorrupted.corruption

object WorldCorruptionTest {

    fun testLevelProgression() {
        val data = WorldCorruptionData()

        WorldCorruptionManager.addPoints(
            WorldCorruptionSavedData().apply {
                corruption.points = 999
            },
            1
        )

        check(data.level == 1)
    }
}