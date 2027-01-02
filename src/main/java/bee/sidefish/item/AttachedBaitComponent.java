package bee.sidefish.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public record AttachedBaitComponent(ItemStack bait) implements TooltipComponent {
    public static final Codec<AttachedBaitComponent> CODEC = RecordCodecBuilder.create(i -> i.group(
            ItemStack.CODEC.fieldOf("bait").forGetter(AttachedBaitComponent::bait)
    ).apply(i, AttachedBaitComponent::new));
}
