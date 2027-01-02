package bee.sidefish.registry;

import bee.sidefish.SideFish;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ItemsForTheSide {

    public static final Item BASS = register("bass", Item::new, new Item.Properties().food(Foods.COD));
    public static final Item DUNE_FISH = register("dune_fish", Item::new, new Item.Properties().food(Foods.COD));
    public static final Item MAW_MOUTH = register("maw_mouth", Item::new, new Item.Properties().food(Foods.COD));
    public static final Item TROUT = register("trout", Item::new, new Item.Properties().food(Foods.COD));

    public static Item register(String name, Function<Item.Properties, Item> function, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SideFish.id(name));
        Item item = function.apply(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void makeTheFishReal() {}

}
