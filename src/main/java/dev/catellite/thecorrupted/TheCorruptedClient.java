
package dev.catellite.thecorrupted;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = TheCorrupted.MODID, dist = Dist.CLIENT)
public class TheCorruptedClient {

    public TheCorruptedClient() {
        TheCorrupted.LOGGER.info("The Corrupted Client Is Working");
    }
}
