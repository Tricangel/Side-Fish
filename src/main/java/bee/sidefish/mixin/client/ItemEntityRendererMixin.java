package bee.sidefish.mixin.client;

import bee.sidefish.client.render.ItemScaleRenderState;
import bee.sidefish.item.FishSizeComponent;
import bee.sidefish.registry.ComponentsForTheFish;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public class ItemEntityRendererMixin {

	@Inject(at = @At("HEAD"), method = "extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V")
	private void extractTheFish(ItemEntity entity, ItemEntityRenderState state, float partialTicks, CallbackInfo ci) {
		state.setData(ItemScaleRenderState.KEY, new ItemScaleRenderState(entity.getItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f)));
	}

	@Inject(at = @At(value = "INVOKE", shift = At.Shift.AFTER, target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"), method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V")
	private void submitToTheFish(ItemEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
		float scale = state.getDataOrDefault(ItemScaleRenderState.KEY, new ItemScaleRenderState()).scale;
		scale = Math.clamp(scale, 0, 100);
		poseStack.scale(scale, scale, scale);
	}


}