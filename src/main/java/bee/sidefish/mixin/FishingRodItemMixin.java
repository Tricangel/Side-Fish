package bee.sidefish.mixin;

import bee.sidefish.SideFish;
import bee.sidefish.fish.FishInfo;
import bee.sidefish.fish.WaterType;
import bee.sidefish.fish.Weather;
import bee.sidefish.item.AttachedBaitComponent;
import bee.sidefish.packet.StartFishingS2CPacket;
import bee.sidefish.registry.AttachmentsToHelpFindTheFish;
import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.registry.LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut;
import bee.sidefish.registry.RegistriesForTheFish;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.apache.commons.lang3.RandomUtils;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Mixin(FishingRodItem.class)
public abstract class FishingRodItemMixin {

    @WrapMethod(method = "use")
    private InteractionResult use(Level level, Player player, InteractionHand hand, Operation<InteractionResult> original) {
        if (player.fishing != null) {
            if (player.fishing.nibble == 0) return original.call(level, player, hand);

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

            String namespace = fish.getItem().getDescriptionId().split("\\.")[1];
            String path = fish.getItem().getDescriptionId().split("\\.")[2];

            ResourceKey<FishInfo> fishKey = ResourceKey.create(RegistriesForTheFish.FISH_INFO_KEY, Identifier.fromNamespaceAndPath(namespace, path));
            Optional<Holder.Reference<FishInfo>> info = serverLevel.registryAccess().get(fishKey);

            FishInfo fishInfo;
            fishInfo = info.map(Holder.Reference::value).orElseGet(() -> new FishInfo(1, 6, List.of("fish.flavour_text.unknown")));


            float dev = 0;

            if (player.getItemInHand(hand).has(ComponentsForTheFish.ATTACHED_BAIT)) {
                dev = player.getItemInHand(hand).get(ComponentsForTheFish.ATTACHED_BAIT).bait().getOrDefault(ComponentsForTheFish.BAIT, 0f);
                ItemStack bait = player.getItemInHand(hand).get(ComponentsForTheFish.ATTACHED_BAIT).bait().copy();
                bait.shrink(1);
                player.getItemInHand(hand).set(ComponentsForTheFish.ATTACHED_BAIT, new AttachedBaitComponent(bait));
            }

            double size = 3;

            while (size < 0 || size > 2.25) {
                size = random.nextGaussian(1.1, 0.45 + dev);
            }

            if (size < 1) {
                size = size + (1 - size) / 2;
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
            fish.set(ComponentsForTheFish.FLAVOR_TEXT, level.getRandom().nextInt(0, 99));
            player.setAttached(AttachmentsToHelpFindTheFish.FISH, fish);
            ServerPlayNetworking.send((ServerPlayer) player, new StartFishingS2CPacket(difficulty));
            return InteractionResult.FAIL;
        }

        return original.call(level, player, hand);
    }


}
