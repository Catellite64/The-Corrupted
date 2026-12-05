package dev.catellite.thecorrupted.item;

import dev.catellite.thecorrupted.TheCorrupted;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TheCorruptedItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TheCorrupted.MODID);

    public static final DeferredItem<Item> TESTITEM = ITEMS.register("test_item",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
