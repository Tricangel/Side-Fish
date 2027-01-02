package bee.sidefish.registry;

import bee.sidefish.SideFish;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;

import java.util.List;

public class CreativeTabsForTheFish {
    public static final List<DyeColor> gameplayColorOrder = List.of(DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK, DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW, DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE, DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK);

    public static final ResourceKey<CreativeModeTab> SIDE_FISH_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), SideFish.id("creative_tab")
    );

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, SideFish.id("chromerite_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ItemsForTheSide.DUNE_FISH))
            .title(Component.translatable("creativeTab.side-fish"))
            .displayItems((params, output) -> {
                output.accept(ItemsForTheSide.BASS);
                output.accept(ItemsForTheSide.DUNE_FISH);
                output.accept(ItemsForTheSide.MAW_MOUTH);
                output.accept(ItemsForTheSide.TROUT);

                // The tab builder also accepts Blocks
                registerColoredBlocks(output, gameplayColorOrder, BlocksForCatchingFish.TACKLE_BOX);

            })
            .build());

    public static void showFishWhereToHideInInventory() {
        SideFish.LOGGER.info("Registering Creative Mode Tabs for " + SideFish.MOD_ID);
    }

    private static void registerColoredBlocks(final CreativeModeTab.Output coloredBlocks, final List<DyeColor> gameplayColorOrder, final ColorCollection<Block> items) {
        gameplayColorOrder.forEach((color) -> coloredBlocks.accept(items.pick(color)));
    }
}
