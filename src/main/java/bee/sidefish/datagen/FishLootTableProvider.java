package bee.sidefish.datagen;

import bee.sidefish.registry.LootTablesToGainTheFish;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;


public class FishLootTableProvider implements LootTableSubProvider {
    private final Context output;

    private final HolderGetter<Enchantment> enchantments;

    public FishLootTableProvider(final Context output) {
        this.output = output;
        this.enchantments = output.lookup(Registries.ENCHANTMENT);
    }


    @Override
    public void run() {

        Holder.Reference<LootTable> saltClearMidnight = this.output.accept(
                LootTablesToGainTheFish.SALTWATER_CLEAR_MIDNIGHT,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                        .add(LootItem.lootTableItem(Items.SALMON).setWeight(1))
                                        .add(LootItem.lootTableItem(Items.COD).setWeight(1))
                                )

        );

    }
}
