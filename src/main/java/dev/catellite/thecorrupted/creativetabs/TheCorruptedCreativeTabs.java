package dev.catellite.thecorrupted.creativetabs;

import dev.catellite.thecorrupted.TheCorrupted;
import dev.catellite.thecorrupted.block.TheCorruptedBlocks;
import dev.catellite.thecorrupted.item.TheCorruptedItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TheCorruptedCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TheCorrupted.MODID);

    public static final Supplier<CreativeModeTab> DEV_TAB =
            CREATIVE_MODE_TAB.register("dev_tab",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(TheCorruptedItems.TESTITEM.get()))
                            .title(Component.literal("Developer Tab"))
                            .displayItems((parameters, output) -> {
                                output.accept(TheCorruptedItems.TESTITEM.get());
                                output.accept(TheCorruptedBlocks.TEST_BLOCK.get());
                            })
                            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
