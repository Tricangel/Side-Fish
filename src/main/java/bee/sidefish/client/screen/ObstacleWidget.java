package bee.sidefish.client.screen;

import bee.sidefish.SideFish;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;

public class ObstacleWidget extends AbstractWidget  {
    private final int startingHealth;
    private int health;
    private int colour = CommonColors.BLUE;
    public ObstacleWidget(int x, int y, int width, int height, int health) {
        super(x, y, width, height, Component.literal(String.valueOf(health)));
        this.health = health;
        this.startingHealth = health;
    }

    public int getHealth() {
        return health;
    }

    public boolean damage(int amount) {
        health -= amount;

        if (startingHealth / 3 >= health) {
            colour = CommonColors.SOFT_RED;
        } else if (startingHealth / 2 >= health) {
            colour = CommonColors.YELLOW;
        } else {
            colour = CommonColors.BLUE;
        }

        return health <= 0;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {

        int size = (int) (height / 7);
        int offset = (int) (height / 5.7145);
        int textOffset = (int) (height / 4.25);

        graphics.blitSprite(GuiPipeline.TEXTURED, SideFish.id("obstacle"), getX() + offset, getY() - 4, size, size);

        String[] health = String.valueOf(this.health).split("");

        for (int i = 0; i < health.length; i++) {
            int s = Integer.parseInt(health[i]);

            graphics.blitSprite(GuiPipeline.TEXTURED, SideFish.id("font/" + s), getX() + textOffset + ((size / 8) * i), getY() -2 , size / 4, size / 4);
        }

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}
