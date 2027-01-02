package bee.sidefish;

import bee.sidefish.client.screen.FishingScreen;
import bee.sidefish.fish.FishInfo;
import bee.sidefish.item.AttachedBaitClientComponent;
import bee.sidefish.item.AttachedBaitComponent;
import bee.sidefish.packet.StartFishingS2CPacket;
import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.registry.RegistriesForTheFish;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;

import java.text.DecimalFormat;
import java.util.Optional;

public class SideClientFish implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        ClientPlayNetworking.registerGlobalReceiver(StartFishingS2CPacket.TYPE, (payload, context) -> context.client().setScreenAndShow(new FishingScreen((int) payload.difficulty())));

        ClientTooltipComponentCallback.EVENT.register(component -> {
            if (component instanceof AttachedBaitComponent bait) {
                return new AttachedBaitClientComponent(bait);
            }
            return null;
        });


        ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipFlag, lines) -> {
            if (!stack.has(ComponentsForTheFish.ITEM_SCALE)) return;
            float scale = stack.get(ComponentsForTheFish.ITEM_SCALE);

            // fish scale currently is between 0.5 and 2.25
            // fish bigger than this aren't really accounted for (and smaller, those will get weird tbh)
            // 6px is default fish size according to me (pixel count of the length of the fish relative to a block)

            String namespace = stack.getItem().getDescriptionId().split("\\.")[1];
            String path = stack.getItem().getDescriptionId().split("\\.")[2];
            Optional<Holder.Reference<FishInfo>> registry = tooltipContext.registries().lookupOrThrow(RegistriesForTheFish.FISH_INFO_KEY).get(ResourceKey.create(RegistriesForTheFish.FISH_INFO_KEY, Identifier.fromNamespaceAndPath(namespace, path)));
            float length = Math.clamp(scale, 0, 1000) * (registry.map(fishInfoReference -> fishInfoReference.value().averageLength()).orElse(6F));


            String text = registry.isPresent() ? registry.get().value().flavourText() : "fish.flavour_text.unknown";
            lines.add(Component.translatableWithFallback(text, text).withColor(TextColor.GRAY).withStyle(ChatFormatting.ITALIC));
            lines.add(Component.literal(Math.round(length * 100) / 100 + "px").withColor(TextColor.GRAY));
        });
    }
}
