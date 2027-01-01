package bee.sidefish;

import bee.sidefish.packet.StartFishingS2CPacket;
import bee.sidefish.packet.StopFishingC2SPacket;
import bee.sidefish.registry.AttachmentsToHelpFindTheFish;
import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.registry.LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut;
import bee.sidefish.registry.RegistriesForTheFish;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.gameevent.GameEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SideFish implements ModInitializer {
	public static final String MOD_ID = "side-fish";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Side Quest this is Side Fish");

		ComponentsForTheFish.tellTheFishAboutComponents();
		RegistriesForTheFish.informTheFishAboutThemselves();
		LootContextParamsToHelpTheFishKnowIfTheyShouldComeOut.teachFishAboutTheWeather();

		PayloadTypeRegistry.clientboundPlay().register(StartFishingS2CPacket.TYPE, StartFishingS2CPacket.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(StopFishingC2SPacket.TYPE, StopFishingC2SPacket.CODEC);


		FabricLoader.getInstance().getModContainer(MOD_ID).ifPresent(container -> {
			ResourceLoader.registerBuiltinPack(id("salmon_numbers"), container, Component.literal("Salmon Numbers"), PackActivationType.NORMAL);
		});


		ServerPlayNetworking.registerGlobalReceiver(StopFishingC2SPacket.TYPE, (payload, context) -> {
			Player player = context.player();

			if (player.getUUID().equals(payload.uuid())) {
				FishingHook hook = player.fishing;
				ItemStack fish = player.getAttached(AttachmentsToHelpFindTheFish.FISH);
				if (fish == null) {
					LOGGER.error("Fish is null! This shouldn't happen!");
					return;
				}
				ItemEntity entity = new ItemEntity(player.level(), hook.getX(), hook.getY(), hook.getZ(), fish);
				double xa = player.getX() - hook.getX();
				double ya = player.getY() - hook.getY();
				double za = player.getZ() - hook.getZ();
				double speed = 0.1;
				entity.setDeltaMovement(xa * 0.1, ya * 0.1 + Math.sqrt(Math.sqrt(xa * xa + ya * ya + za * za)) * 0.08, za * 0.1);
				player.level().addFreshEntity(entity);
				player.level().addFreshEntity(new ExperienceOrb(player.level(), player.getX(), player.getY() + (double)0.5F, player.getZ() + (double)0.5F, RandomSource.create().nextInt(6) + 1));
				if (fish.is(ItemTags.FISHES)) {
					player.awardStat(Stats.FISH_CAUGHT, 1);
				}

				player.getMainHandItem().hurtAndBreak(1, player, InteractionHand.MAIN_HAND.asEquipmentSlot());

				player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FISHING_BOBBER_RETRIEVE, SoundSource.NEUTRAL, 1.0F, 0.4F / (player.level().getRandom().nextFloat() * 0.4F + 0.8F));
				player.getMainHandItem().causeUseVibration(player, GameEvent.ITEM_INTERACT_FINISH);
				hook.discard();
				player.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, true);

			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
