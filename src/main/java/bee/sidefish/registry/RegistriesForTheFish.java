package bee.sidefish.registry;

import bee.sidefish.SideFish;
import bee.sidefish.fish.FishInfo;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class RegistriesForTheFish {

    public static final ResourceKey<Registry<FishInfo>> FISH_INFO_KEY = ResourceKey.createRegistryKey(SideFish.id("fish_info"));

    public static void informTheFishAboutThemselves() {
        DynamicRegistries.registerSynced(FISH_INFO_KEY, FishInfo.CODEC, DynamicRegistries.SyncOption.SKIP_WHEN_EMPTY);
    }

}
