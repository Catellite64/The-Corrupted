package dev.catellite.thecorrupted.block

import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour

class TestBlock : Block(
    BlockBehaviour.Properties.of()
        .strength(4.0f)
)
