package bee.sidefish.util;

import net.minecraft.network.chat.Component;

public class FishNameGetter {
    // 0.5 ... 2.25
    // 0.5
    // 0.75
    // 1
    // 1.25
    // 1.5
    // 1.75
    // 2
    // 2.25


    public static Component getFishName(float scale) {
        if (scale > 2.1) return Component.translatable("fish.size.colossal");
        if (scale > 1.9) return Component.translatable("fish.size.gigantic");
        if (scale > 1.7) return Component.translatable("fish.size.massive");
        if (scale > 1.4) return Component.translatable("fish.size.huge");
        if (scale > 1.2) return Component.translatable("fish.size.large");
        if (scale > 0.85) return Component.empty();
        if (scale > 0.7) return Component.translatable("fish.size.small");
        if (scale > 0.55) return Component.translatable("fish.size.tiny");
        if (scale > 0.4) return Component.translatable("fish.size.baby");
        if (scale > 0.3) return Component.translatable("fish.size.microscopic");

        return Component.empty();
    }


}
