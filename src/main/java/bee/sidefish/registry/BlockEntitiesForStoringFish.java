package bee.sidefish.registry;

import bee.sidefish.SideFish;
import bee.sidefish.block.entity.TackleBoxBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class BlockEntitiesForStoringFish {

    public static final BlockEntityType<TackleBoxBlockEntity> TACKLE_BOX = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            SideFish.id("tackle_box"),
            new BlockEntityType<>(TackleBoxBlockEntity::new, Set.copyOf(BlocksForCatchingFish.TACKLE_BOX.asList()))
    );

    public static void hideTheFishingRodsFromTheFish() {}

}
