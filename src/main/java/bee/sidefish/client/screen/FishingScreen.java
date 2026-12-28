package bee.sidefish.client.screen;

import bee.sidefish.SideFish;
import bee.sidefish.packet.StopFishingC2SPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class FishingScreen extends Screen {
    private final List<Obstacle> obstacles = new ArrayList<>();
    private final List<ObstacleWidget> widgets = new ArrayList<>();
    private float chase = -100;
    private int run = 0;
    private ColourWidget chaseWidget;
    private ColourWidget runWidget;
    private boolean mouseDown = false;

    private int difficulty;
    private int minimumHeight;
    private int maximumHeight;

    private float fishingSpeed;


    public FishingScreen(int difficulty) {
        super(Component.literal("fish"));
        this.difficulty = difficulty;

    }

    @Override
    protected void init() {
        Random random = new Random();
        int windowHeight = height;

        fishingSpeed = 1.5f * ((float) windowHeight / 240);


        minimumHeight = windowHeight / 8;
        maximumHeight = (windowHeight / 8) * 6;

        SideFish.LOGGER.debug("Window Height {}", windowHeight);
        SideFish.LOGGER.debug("Minimum Height {}", minimumHeight);
        SideFish.LOGGER.debug("Maximum Height {}", maximumHeight);

        this.addRenderableWidget(new ColourWidget(80, minimumHeight, 20, maximumHeight, Component.empty(), CommonColors.COSMOS_PINK));
        runWidget = this.addRenderableWidget(new ColourWidget(80, minimumHeight, 20, run, Component.empty(), CommonColors.GREEN));
        chaseWidget = this.addRenderableWidget(new ColourWidget(80, minimumHeight, 20, Mth.floor(chase), Component.empty(), CommonColors.RED));

        int amount = (int) Math.clamp(Math.floor(difficulty / 2.2) + 1, 2, 5);
        amount = Math.clamp(random.nextInt(1, amount), 1, 6);

        int minimumGap = 20;
        int previousHeight = minimumHeight;
        for (int i = 0; i < amount; i++) {
            if (difficulty == 0) break;
            int health = difficulty == 1 ? 1 : i == amount - 1 ? difficulty : random.nextInt(1, difficulty);
            difficulty -= health;

            previousHeight = previousHeight + Math.max(random.nextInt(maximumHeight), minimumGap);
            if (previousHeight > maximumHeight) {
                previousHeight = maximumHeight - 10;
                health = difficulty;
                difficulty = 0;
            }

            if (health == 0) continue;

            ObstacleWidget widget = new ObstacleWidget(100, previousHeight, 30, 0, health);
            this.addRenderableWidget(widget);

            this.widgets.add(widget);
            this.obstacles.add(new Obstacle(previousHeight));

        }
    }



    @Override
    public void tick() {
        if (canMove() && mouseDown) {
            run = (int) (run + Math.floor(fishingSpeed));
            runWidget.setHeight(run);
        }

        chase += .75f * fishingSpeed;
        chaseWidget.setHeight(Mth.floor(chase));

        if (run >= maximumHeight) {
            ClientPlayNetworking.send(new StopFishingC2SPacket(minecraft.player.getUUID()));
            this.onClose();
        }

        if (chase >= run) this.onClose();

    }

    public boolean canMove() {
        if (obstacles.isEmpty()) return true;
        return obstacles.getFirst().height >= run + minimumHeight;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.isLeftMouse()) {

            if (canMove()) {
                mouseDown = true;
            } else {
                if (widgets.getFirst().damage(1)) {
                    this.removeWidget(widgets.getFirst());
                    widgets.removeFirst();
                    obstacles.removeFirst();
                    mouseDown = true;
                }
            }
        }
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.isLeftMouse()) mouseDown = false;
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }


    public record Obstacle(int height) {

    }

}
