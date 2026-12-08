package dev.catellite.thecorrupted.events

import dev.catellite.thecorrupted.events.registry.CorruptedEvent

class TestCorruptedEvent : CorruptedEvent(
    id = "test_event",
    baseWeight = 10.0
)