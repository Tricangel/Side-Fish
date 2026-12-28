package bee.sidefish.registry;

import bee.sidefish.SideFish;
import bee.sidefish.item.FishSizeComponent;
import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ComponentsForTheFish {

    public static final DataComponentType<Float> ITEM_SCALE = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            SideFish.id("item_scale"),
            DataComponentType.<Float>builder().persistent(Codec.FLOAT).build()
    );

    public static void tellTheFishAboutComponents() {}


}
