package bee.sidefish;

import bee.sidefish.client.screen.FishingScreen;
import bee.sidefish.fish.FishInfo;
import bee.sidefish.packet.StartFishingS2CPacket;
import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.registry.RegistriesForTheFish;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Optional;

public class SideClientFish implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        ClientPlayNetworking.registerGlobalReceiver(StartFishingS2CPacket.TYPE, (payload, context) -> context.client().setScreenAndShow(new FishingScreen((int) payload.difficulty())));

        ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipFlag, lines) -> {
            if (!stack.has(ComponentsForTheFish.ITEM_SCALE)) return;
            float scale = stack.get(ComponentsForTheFish.ITEM_SCALE);

            if (!stack.has(ComponentsForTheFish.FLAVOR_TEXT)) return;
            int flavor_text_int = stack.get(ComponentsForTheFish.FLAVOR_TEXT);

            // fish scale currently is between 0.5 and 2.25
            // fish bigger than this aren't really accounted for (and smaller, those will get weird tbh)
            // 6px is default fish size according to me (pixel count of the length of the fish relative to a block)
            DecimalFormat format = new DecimalFormat("##.##");
            String namespace = stack.getItem().getDescriptionId().replace("item.", "").replace("block.", "").split("\\.")[0];
            String path = stack.getItem().getDescriptionId().replace("item.", "").replace("block.", "").split("\\.")[1];
            Optional<Holder.Reference<FishInfo>> registry = tooltipContext.registries().lookupOrThrow(RegistriesForTheFish.FISH_INFO_KEY).get(ResourceKey.create(RegistriesForTheFish.FISH_INFO_KEY, Identifier.fromNamespaceAndPath(namespace, path)));
            float length = Math.clamp(scale, 0, 1000) * (registry.isPresent() ? registry.get().value().averageLength() : 6);
            float star = Math.clamp((scale - 0.25f), 0, 1000) * 2.5f;

            // may switch the stars out for a line of text
            // eg: it's just a  baby :eyeballs:


            StringBuilder stars = new StringBuilder();
            stars.repeat('*', Mth.floor(star));
            if (star - Mth.floor(star) >= 0.5) { stars.append('h'); }
            StringBuilder emptyStars = new StringBuilder();
            while (stars.length() + emptyStars.length() < 5) {
                emptyStars.append('e');
            }
            String st = stars.toString().replace("*", "★").replace("h", "⯪");
            String es = emptyStars.toString().replace("e", "☆");
            List<String> flavorTextList = registry.isPresent() ? registry.get().value().flavourText() : List.of("fish.flavour_text.unknown");

            String text = flavorTextList.get(flavor_text_int % flavorTextList.size()); //[neb here: this whole random flavor text is held together with hopes and dreams]

            lines.add(Component.translatableWithFallback(text, text).withColor(TextColor.GRAY).withStyle(ChatFormatting.ITALIC));
            lines.add(Component.literal(format.format(length) + "px").withColor(TextColor.GRAY));
            //  lines.add(Component.literal(st).withColor(TextColor.GOLD).append(Component.literal(es).withColor(TextColor.GRAY)));
        });
    }
}
