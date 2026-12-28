package bee.sidefish.client.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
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

        graphics.fill(getX(), getY() + 1, getX() -20, getY() + 5, colour);
        graphics.fill(getX(), getY() - 2, getX() + 13, getY() + 9, CommonColors.BLACK);
        graphics.text(Minecraft.getInstance().font, String.valueOf(health), getX() + 2, getY(), CommonColors.WHITE);

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}
