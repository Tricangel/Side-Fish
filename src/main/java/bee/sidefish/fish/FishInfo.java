package bee.sidefish.fish;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

public record FishInfo(float averageDifficulty, float averageLength, List<String> flavourText) {
    public static final Codec<FishInfo> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.FLOAT.fieldOf("average_difficulty").forGetter(FishInfo::averageDifficulty), // difficulty multiplier
            Codec.FLOAT.fieldOf("average_length").forGetter(FishInfo::averageLength), // length in pixels
            Codec.STRING.listOf().fieldOf("flavour_texts").forGetter(FishInfo::flavourText) // flavour text, can be a translation key [neb here: made it a list so multiple flavor text can be made for each fish :>]
    ).apply(i, FishInfo::new));
}
