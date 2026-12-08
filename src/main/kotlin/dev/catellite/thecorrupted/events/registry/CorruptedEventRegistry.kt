package dev.catellite.thecorrupted.events.registry

object CorruptedEventRegistry {

    private val events = mutableMapOf<String, CorruptedEvent>()

    fun register(event: CorruptedEvent) {
        require(event.id !in events) {
            "Duplicate Corrupted event ID: ${event.id}"
        }

        events[event.id] = event
    }

    fun get(id: String): CorruptedEvent? {
        return events[id]
    }

    fun getAll(): Collection<CorruptedEvent> {
        return events.values
    }
}
