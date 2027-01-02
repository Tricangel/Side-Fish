package bee.sidefish.registry;

import bee.sidefish.SideFish;
import bee.sidefish.item.AttachedBaitComponent;
import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;

public class ComponentsForTheFish {

    public static final DataComponentType<Float> ITEM_SCALE = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            SideFish.id("item_scale"),
            DataComponentType.<Float>builder().persistent(Codec.FLOAT).build()
    );

    public static final DataComponentType<Float> BAIT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            SideFish.id("bait"),
            DataComponentType.<Float>builder().persistent(Codec.FLOAT).build()
    );

    public static final DataComponentType<AttachedBaitComponent> ATTACHED_BAIT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            SideFish.id("attached_bait"),
            DataComponentType.<AttachedBaitComponent>builder().persistent(AttachedBaitComponent.CODEC).build()
    );
    public static final DataComponentType<Integer> FLAVOR_TEXT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            SideFish.id("flavor_text"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
    public static void tellTheFishAboutComponents() {}


}
