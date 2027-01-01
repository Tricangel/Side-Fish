package bee.sidefish.mixin;

import bee.sidefish.SideFish;
import bee.sidefish.fish.FishInfo;
import bee.sidefish.fish.WaterType;
import bee.sidefish.fish.Weather;
import bee.sidefish.item.FishSizeComponent;
import bee.sidefish.packet.StartFishingS2CPacket;
import bee.sidefish.registry.AttachmentsToHelpFindTheFish;
import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.registry.LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut;
import bee.sidefish.registry.RegistriesForTheFish;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Mixin(FishingRodItem.class)
public abstract class FishingRodItemMixin {

    @WrapMethod(method = "use")
    private InteractionResult use(Level level, Player player, InteractionHand hand, Operation<InteractionResult> original) {
        if (player.fishing != null) {
            //if (player.fishing.nibble == 0) return original.call(level, player, hand);

            if (!(level instanceof ServerLevel serverLevel)) return InteractionResult.PASS;

            Random random = new Random();

            LootParams params = new LootParams.Builder(serverLevel)
                    .withParameter(LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut.WATER_TYPE, WaterType.getWaterType(level, player.fishing.getOnPos()))
                    .withParameter(LootContextParams.TOOL, player.getItemInHand(hand))
                    .withParameter(LootContextParams.THIS_ENTITY, player.fishing)
                    .withParameter(LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut.WEATHER, Weather.getWeather(level))
                    .withLuck(player.getLuck()).create(LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut.FISHING);

            LootTable lootTable = serverLevel.getServer().reloadableRegistries().getLootTable(BuiltInLootTables.FISHING);
            List<ItemStack> items = lootTable.getRandomItems(params);
            ItemStack fish = items.getFirst();


            //screw youuuuuu multiple itemsssss

            String namespace = fish.getItem().getDescriptionId().replace("item.", "").replace("block.", "").split("\\.")[0];
            String path = fish.getItem().getDescriptionId().replace("item.", "").replace("block.", "").split("\\.")[1];

            ResourceKey<FishInfo> fishKey = ResourceKey.create(RegistriesForTheFish.FISH_INFO_KEY, Identifier.fromNamespaceAndPath(namespace, path));
            Optional<Holder.Reference<FishInfo>> info = serverLevel.registryAccess().get(fishKey);

            FishInfo fishInfo;
            fishInfo = info.map(Holder.Reference::value).orElseGet(() -> new FishInfo(1, 6, "fish.flavour_text.unknown"));


            double size = 3;
            boolean isSmall = random.nextBoolean();

            if (isSmall) {
                while (size > 0.9 || size < 0.5) {
                    size = Math.max(
                            random.nextGaussian(1, 0.5),
                            random.nextGaussian(1, 0.5)
                    );
                    size = Math.max(
                            size,
                            random.nextGaussian(1, 0.5)
                    );

                }
            } else {
                while (size < 1.1 || size > 2.25) {
                    size = Math.min(
                            random.nextGaussian(1.25, 0.55),
                            random.nextGaussian(1.25, 0.55)
                    );
                    size = Math.min(
                            size,
                            random.nextGaussian(1.25, 0.55)
                    );
                }
            }

            size = Math.floor(size * 1000) / 1000;

            double difficultyMult = size > 1 ?
                    Math.pow(size, 3) / (fishInfo.averageLength() / 6)
                    :
                    Math.pow(size, -2) / (fishInfo.averageLength() / 6);

            double difficulty = Math.clamp((fishInfo.averageDifficulty() * difficultyMult * 1.5), 1, 300);
            difficulty = Math.ceil(difficulty);

            SideFish.LOGGER.debug("Size {}", size);
            SideFish.LOGGER.debug("Difficulty {}", difficulty);


            fish.set(ComponentsForTheFish.ITEM_SCALE, (float) size);
            player.setAttached(AttachmentsToHelpFindTheFish.FISH, fish);
            ServerPlayNetworking.send((ServerPlayer) player, new StartFishingS2CPacket(difficulty));
            return InteractionResult.FAIL;
        }

        return original.call(level, player, hand);
    }


}
