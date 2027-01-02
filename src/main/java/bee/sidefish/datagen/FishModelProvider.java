package bee.sidefish.datagen;

import bee.sidefish.registry.BlocksForCatchingFish;
import bee.sidefish.registry.FishModelTemplates;
import bee.sidefish.registry.ItemsForTheSide;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class FishModelProvider extends FabricModelProvider {
    public FishModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        BlocksForCatchingFish.TACKLE_BOX.forEach(block -> generateTackleBox(block, blockModelGenerators));
    }

    public void generateTackleBox(Block block, BlockModelGenerators generators) {
        MultiVariant closed = plainVariant(FishModelTemplates.CLOSED_TACKLE_BOX.create(block, TextureMapping.cube(block), generators.modelOutput));
        MultiVariant open = plainVariant(FishModelTemplates.OPEN_TACKLE_BOX.createWithSuffix(block, "_open", TextureMapping.cube(block), generators.modelOutput));

        generators.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(createBooleanModelDispatch(BlockStateProperties.OPEN, open, closed)).with(ROTATION_HORIZONTAL_FACING));

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ItemsForTheSide.BASS, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ItemsForTheSide.DUNE_FISH, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ItemsForTheSide.MAW_MOUTH, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ItemsForTheSide.TROUT, ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
