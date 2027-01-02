package bee.sidefish.registry;

import bee.sidefish.SideFish;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.ColorCollection;

public class FishBlockIds {

    public static final ColorCollection<BlockItemId> TACKLE_BOX = ColorCollection.prefixWithColor(
            ColorCollection.create("tackle_box"))
            .map(string -> new BlockItemId(
                    ResourceKey.create(Registries.BLOCK, SideFish.id(string)),
                    ResourceKey.create(Registries.ITEM, SideFish.id(string))
            ));

}
