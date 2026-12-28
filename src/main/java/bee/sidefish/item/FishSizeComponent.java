package bee.sidefish.item;

import bee.sidefish.SideFish;
import bee.sidefish.fish.FishInfo;
import bee.sidefish.registry.RegistriesForTheFish;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.text.DecimalFormat;
import java.util.Optional;
import java.util.function.Consumer;

public record FishSizeComponent(float scale) implements TooltipProvider {
    public static final Codec<FishSizeComponent> CODEC = RecordCodecBuilder.create(i -> i.group(Codec.FLOAT.fieldOf("scale").forGetter(FishSizeComponent::scale)).apply(i, FishSizeComponent::new));

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {

    }
}
