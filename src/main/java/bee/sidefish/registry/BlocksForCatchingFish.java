package bee.sidefish.registry;

import bee.sidefish.block.TackleBoxBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class BlocksForCatchingFish {

    public static final ColorCollection<Block> TACKLE_BOX = ColorCollection.registerBlocks(FishBlockIds.TACKLE_BOX, BlocksForCatchingFish::register, TackleBoxBlock::new, dyeColor -> BlockBehaviour.Properties.of().strength(1.25f, 2).sound(BlockSoundSets.METAL).noOcclusion().mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(dyeColor)));


    public static Block register(BlockItemId name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {

        Block block = factory.apply(settings.setId(name.block()));
        Item item = new BlockItem(block, new Item.Properties().setId(name.item()));

        Registry.register(BuiltInRegistries.ITEM, name.item(), item);
        return Registry.register(BuiltInRegistries.BLOCK, name.block(), block);
    }

    public static void gatekeepTheBlocksFromTheFish() {}
}
