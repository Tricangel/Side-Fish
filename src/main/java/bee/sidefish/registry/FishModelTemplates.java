package bee.sidefish.registry;

import bee.sidefish.SideFish;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;

import java.util.Optional;

public class FishModelTemplates {

    public static final ModelTemplate CLOSED_TACKLE_BOX = new ModelTemplate(Optional.of(SideFish.id("block/template_closed_tackle_box")), Optional.empty(), TextureSlot.ALL);
    public static final ModelTemplate OPEN_TACKLE_BOX = new ModelTemplate(Optional.of(SideFish.id("block/template_open_tackle_box")), Optional.empty(), TextureSlot.ALL);

}
