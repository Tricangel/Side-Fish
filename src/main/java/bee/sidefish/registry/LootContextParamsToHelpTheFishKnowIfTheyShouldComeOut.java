package bee.sidefish.registry;

import bee.sidefish.SideFish;
import bee.sidefish.fish.WaterType;
import bee.sidefish.fish.Weather;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.context.ContextKey;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.function.Consumer;

public class LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut {

    public static final ContextKey<Weather> WEATHER = new ContextKey<>(SideFish.id("weather"));
    public static final ContextKey<WaterType> WATER_TYPE = new ContextKey<>(SideFish.id("water_type"));

    public static final ContextKeySet FISHING = register("fishing", builder -> builder.required(WEATHER).required(LootContextParams.TOOL).required(WATER_TYPE).required(LootContextParams.THIS_ENTITY));

    private static ContextKeySet register(String name, Consumer<ContextKeySet.Builder> consumer) {
        ResourceKey<ContextKeySet> key = ResourceKey.create(Registries.CONTEXT_KEY_SET, SideFish.id(name));

        ContextKeySet.Builder builder = new ContextKeySet.Builder();
        consumer.accept(builder);
        return Registry.register(BuiltInRegistries.CONTEXT_KEY_SET, key, builder.build());
    }


    public static void teachFishAboutTheWeather() {}
}
