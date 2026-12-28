package bee.sidefish.mixin.client;

import bee.sidefish.client.render.ItemScaleRenderState;
import bee.sidefish.item.FishSizeComponent;
import bee.sidefish.registry.ComponentsForTheFish;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin<AvatarlikeEntity extends Avatar & ClientAvatarEntity> extends LivingEntityRenderer<AvatarlikeEntity, AvatarRenderState, PlayerModel> {
	private AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadow) {
		super(context, model, shadow);
	}

	@Inject(at = @At("HEAD"), method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V")
	private void extractTheFish(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
		ItemScaleRenderState scaleRenderState =  new ItemScaleRenderState();
		scaleRenderState.mainHandScale = entity.getMainHandItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f);
		scaleRenderState.offHandScale = entity.getOffhandItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f);
		state.setData(ItemScaleRenderState.KEY, scaleRenderState);
	}



}