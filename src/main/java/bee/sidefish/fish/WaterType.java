package bee.sidefish.fish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

public enum WaterType implements StringRepresentable {
    FRESH("fresh"),
    SALT("salt"),
    CAVE("cave");

    private final String name;

    WaterType(String name) {
        this.name = name;
    }


    @Override
    public String getSerializedName() {
        return name;
    }

    public static WaterType getWaterType(Level level, BlockPos pos) {
        Holder<Biome> biome = level.getBiome(pos);

        if (biome.is(BiomeTags.IS_OCEAN)) return SALT;
        if (biome.is(BiomeTags.IS_CAVE)) return CAVE;
        return FRESH;
    }

}
