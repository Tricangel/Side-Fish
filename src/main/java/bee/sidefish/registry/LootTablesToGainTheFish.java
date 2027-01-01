package bee.sidefish.registry;

import bee.sidefish.SideFish;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class LootTablesToGainTheFish {

    public static final ResourceKey<LootTable> SALTWATER_CLEAR_MIDNIGHT = key("saltwater_clear_midnight");


    public static ResourceKey<LootTable> key(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, SideFish.id(name));
    }

}
