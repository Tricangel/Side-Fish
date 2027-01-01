package bee.sidefish.fish;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;

public enum Weather implements StringRepresentable {
    CLEAR("clear"),
    RAINING("raining"),
    THUNDERSTORM("thunderstorm");

    private final String name;

    Weather(String name) {
        this.name = name;
    }


    @Override
    public String getSerializedName() {
        return name;
    }

    public static Weather getWeather(Level level) {
        if (level.isRaining()) return RAINING;
        if (level.isThundering()) return THUNDERSTORM;
        return CLEAR;
    }
}
