package bee.sidefish.mixin.client;

import bee.sidefish.client.render.ItemScaleRenderState;
import bee.sidefish.item.FishSizeComponent;
import bee.sidefish.registry.ComponentsForTheFish;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.decoration.ItemFrame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFrameRenderer.class)
public abstract class ItemFrameEntityRendererMixin<T extends ItemFrame> extends EntityRenderer<T, ItemFrameRenderState> {

	protected ItemFrameEntityRendererMixin(EntityRendererProvider.Context context) {
		super(context);
	}

	@Inject(at = @At("HEAD"), method = "extractRenderState(Lnet/minecraft/world/entity/decoration/ItemFrame;Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;F)V")
	private void extractTheFish(T entity, ItemFrameRenderState state, float partialTicks, CallbackInfo ci) {
		state.setData(ItemScaleRenderState.KEY, new ItemScaleRenderState(entity.getItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f)));
	}

	@Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"), method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V")
	private void submitToTheFish(ItemFrameRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
		float scale = state.getDataOrDefault(ItemScaleRenderState.KEY, new ItemScaleRenderState()).scale;
		scale = Math.clamp(scale, 0, 100);
		poseStack.scale(scale, scale, scale);
	}


}