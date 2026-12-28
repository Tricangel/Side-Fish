package bee.sidefish.mixin;

import bee.sidefish.item.FishSizeComponent;
import bee.sidefish.registry.ComponentsForTheFish;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Shadow
    public int tickCount;

    @Shadow
    public abstract void refreshDimensions();

    @ModifyReturnValue(method = "getDimensions", at = @At("RETURN"))
    private EntityDimensions getDimensionsOfTheFish(EntityDimensions original) {
        if ((Entity) (Object) this instanceof ItemEntity itemEntity) {
            float scale = itemEntity.getItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f);
            scale = Math.clamp(scale, 0, 10);
            return original.scale(scale);
        }

        return original;
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void verySmartSolution(CallbackInfo ci) {
        if ((Entity) (Object) this instanceof ItemEntity entity && entity.getItem().has(ComponentsForTheFish.ITEM_SCALE)) {
            if (this.tickCount < 2) {
                this.refreshDimensions();
            }
        }
    }


}
