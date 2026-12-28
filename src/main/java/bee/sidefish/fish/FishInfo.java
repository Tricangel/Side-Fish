package bee.sidefish.fish;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public record FishInfo(float averageDifficulty, float averageLength, String flavourText) {
    public static final Codec<FishInfo> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.FLOAT.fieldOf("average_difficulty").forGetter(FishInfo::averageDifficulty), // difficulty multiplier
            Codec.FLOAT.fieldOf("average_length").forGetter(FishInfo::averageLength), // length in pixels
            Codec.STRING.fieldOf("flavour_text").forGetter(FishInfo::flavourText) // flavour text, can be a translation key
    ).apply(i, FishInfo::new));
}
