package bee.sidefish.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;

public class ItemScaleRenderState {
    public static final RenderStateDataKey<ItemScaleRenderState> KEY = RenderStateDataKey.create(() -> "item_scale_key");

    public float scale = 1;
    public float mainHandScale = 1;
    public float offHandScale = 1;

    public ItemScaleRenderState(float scale) {
        this.scale = scale;
    }

    public ItemScaleRenderState() {

    }
}
