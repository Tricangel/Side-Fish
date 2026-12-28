package bee.sidefish.mixin.client;

import bee.sidefish.client.render.ItemScaleRenderState;
import bee.sidefish.item.FishSizeComponent;
import bee.sidefish.registry.ComponentsForTheFish;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItems.class)
public class FirstPersonHandsAndItemsMixin {

	@Inject(at = @At("HEAD"), method = "extractRenderState")
	private void extractTheFish(LocalPlayer player, float partialTicks, FirstPersonHandsAndItemsRenderState state, CallbackInfo ci) {
		ItemScaleRenderState scaleRenderState =  new ItemScaleRenderState();
		scaleRenderState.mainHandScale = player.getMainHandItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f);
		scaleRenderState.offHandScale = player.getOffhandItem().getOrDefault(ComponentsForTheFish.ITEM_SCALE, 1f);
		state.setData(ItemScaleRenderState.KEY, scaleRenderState);	}




}