package bee.sidefish.mixin;

import bee.sidefish.item.AttachedBaitComponent;
import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.util.FishNameGetter;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(Item.class)
public abstract class ItemMixin {

    @ModifyReturnValue(method = "getName", at = @At("RETURN"))
    private Component getName(Component original, ItemStack stack) {
        if (stack.has(ComponentsForTheFish.ITEM_SCALE)) {
            return FishNameGetter.getFishName(stack.get(ComponentsForTheFish.ITEM_SCALE)).copy().append(original);
        }
        return original;
    }

    @WrapMethod(method = "overrideOtherStackedOnMe")
    private boolean overrideOtherStackedOnMe(ItemStack self, ItemStack other, Slot slot, ClickAction clickAction, Player player, SlotAccess carriedItem, Operation<Boolean> original) {
        if ((Item) (Object) this instanceof FishingRodItem) {

            if (clickAction.equals(ClickAction.SECONDARY)) {
                if (other.has(ComponentsForTheFish.BAIT)) {
                    self.set(ComponentsForTheFish.ATTACHED_BAIT, new AttachedBaitComponent(other.copyAndClear()));
                    slot.set(self);
                    player.playSound(SoundEvents.BUNDLE_INSERT);
                    return true;
                } else if (other.isEmpty()) {
                    if (self.get(ComponentsForTheFish.ATTACHED_BAIT).bait().isEmpty()) return original.call(self, other, slot, clickAction, player, carriedItem);
                    other = self.get(ComponentsForTheFish.ATTACHED_BAIT).bait().copyAndClear();
                    carriedItem.set(other);
                    slot.set(self);
                    player.playSound(SoundEvents.BUNDLE_REMOVE_ONE);
                    return true;
                }
            }


        }
        return original.call(self, other, slot, clickAction, player, carriedItem);
    }

    @WrapMethod(method = "getTooltipImage")
    private Optional<TooltipComponent> getTooltipImage(ItemStack itemStack, Operation<Optional<TooltipComponent>> original) {

        if (itemStack.has(ComponentsForTheFish.ATTACHED_BAIT)) return Optional.of(itemStack.get(ComponentsForTheFish.ATTACHED_BAIT));

        return original.call(itemStack);
    }

}
