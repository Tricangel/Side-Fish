package bee.sidefish.client.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

public class ColourWidget extends AbstractWidget {
    private final int colour;
    public ColourWidget(int x, int y, int width, int height, Component message, int colour) {
        super(x, y, width, height, message);
        this.colour = colour;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
        int heist = height;
        if (heist < 0) heist = 0;
        graphics.fill(getX(), getY(), getX() + width, getY() + heist, colour);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}
