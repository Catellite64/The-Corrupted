package dev.catellite.thecorrupted.config

import net.neoforged.neoforge.common.ModConfigSpec

object Config {

    private val BUILDER = ModConfigSpec.Builder()

    val ENABLE_TEST_SETTING: ModConfigSpec.BooleanValue =
        BUILDER.define("enableTestSetting", true)

    val SPEC: ModConfigSpec = BUILDER.build()
}