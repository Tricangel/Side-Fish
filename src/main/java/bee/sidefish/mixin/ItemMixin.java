package bee.sidefish.mixin;

import bee.sidefish.registry.ComponentsForTheFish;
import bee.sidefish.util.FishNameGetter;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public abstract class ItemMixin {

    @ModifyReturnValue(method = "getName", at = @At("RETURN"))
    private Component getName(Component original, ItemStack stack) {
        if (stack.has(ComponentsForTheFish.ITEM_SCALE)) {
            return FishNameGetter.getFishName(stack.get(ComponentsForTheFish.ITEM_SCALE)).copy().append(original);
        }
        return original;
    }

}
