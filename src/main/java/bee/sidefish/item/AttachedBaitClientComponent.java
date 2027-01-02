package bee.sidefish.item;

import bee.sidefish.registry.ComponentsForTheFish;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.CommonColors;
import net.minecraft.world.item.ItemStack;

public class AttachedBaitClientComponent implements ClientTooltipComponent {
    private static final Identifier SLOT_HIGHLIGHT_BACK_SPRITE = Identifier.withDefaultNamespace("container/bundle/slot_background");
    private final AttachedBaitComponent bait;

    public AttachedBaitClientComponent(AttachedBaitComponent bait) {
        this.bait = bait;
    }

    @Override
    public void extractImage(Font font, int x, int y, int w, int h, GuiGraphicsExtractor graphics) {
        graphics.blitSprite(GuiPipeline.TEXTURED, SLOT_HIGHLIGHT_BACK_SPRITE, x - 4, y - 4, 24, 24);
        graphics.item(bait.bait(), x, y);
        graphics.itemDecorations(Minecraft.getInstance().font, bait.bait(), x, y);
        //graphics.text(Minecraft.getInstance().font, "Bait Power: " + bait.bait().getOrDefault(ComponentsForTheFish.BAIT, 0), x, y + 20, CommonColors.WHITE);
    }

    @Override
    public int getHeight(Font font) {
        return 18;
    }

    @Override
    public int getWidth(Font font) {
        return 18;
    }

    @Override
    public boolean showTooltipWithItemInHand() {
        return true;
    }
}
