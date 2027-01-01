package bee.sidefish.client.screen;

import bee.sidefish.SideFish;
import bee.sidefish.packet.StopFishingC2SPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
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
        int difficultyCopy = difficulty;
        Random random = new Random();
        int windowHeight = height;

        fishingSpeed = (float) windowHeight /100;
        chase = fishingSpeed * -20;


        minimumHeight = windowHeight / 8;
        maximumHeight = (windowHeight / 8) * 6;



        int amount = (int) Math.clamp(Math.floor(difficulty / 2.2) + 1, 2, 5);
        amount = Math.clamp(random.nextInt(1, amount), 1, 6);

        int minimumGap = (int) (maximumHeight / (amount * 1.5));
        int previousHeight = minimumHeight;
        for (int i = 0; i < amount - 1; i++) {
            if (difficulty == 0) break;

            int health = Mth.ceil(random.nextDouble(0.5, 1.2) * ((double) difficultyCopy / amount));
            difficulty -= health;

            previousHeight = previousHeight + Math.max(40, random.nextInt(minimumGap));

            addObstacle(previousHeight, health);

        }

        previousHeight = previousHeight + Math.max(40, random.nextInt(minimumGap));

        addObstacle(previousHeight, difficulty);

        double total = 0;
        for (ObstacleWidget widget1 : widgets) {

            total += widget1.getHealth();
        }

        SideFish.LOGGER.debug("Difficulty {}", total == difficultyCopy ? "Correct" : "False");
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {

        int size = (int) (height * 1.25);
        int offset = this.minecraft.gui.screen().height / 8;


        graphics.blit(GuiPipeline.TEXTURED, SideFish.id("textures/gui/sprites/progress.png"), offset, offset, 0, 0, size, run, size, size);
        graphics.blit(GuiPipeline.TEXTURED, SideFish.id("textures/gui/sprites/chase.png"), offset, offset, 0, 0, size, Mth.floor(chase), size, size);
        graphics.blitSprite(GuiPipeline.TEXTURED, SideFish.id(mouseDown && canMove() ? "border_moving" : "border"), offset, offset, size, size);



    }

    public void addObstacle(int height, int health) {
        ObstacleWidget widget = new ObstacleWidget(0, height, 30, this.height, health);
        this.addRenderableWidget(widget);

        this.widgets.add(widget);
        this.obstacles.add(new Obstacle(height));
    }



    @Override
    public void tick() {
        if (canMove() && mouseDown) {
            run = (int) (run + Math.floor(fishingSpeed));
        }

        chase += .6f * fishingSpeed;

        if (run >= height / 1.51) {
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
