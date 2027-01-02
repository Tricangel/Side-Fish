package bee.sidefish.datagen;

import bee.sidefish.block.TackleBoxBlock;
import bee.sidefish.registry.BlocksForCatchingFish;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class FishLanguageProvider extends FabricLanguageProvider {
    public FishLanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("fish.size.colossal", "Colossal ");
        translationBuilder.add("fish.size.gigantic", "Gigantic ");
        translationBuilder.add("fish.size.massive", "Massive ");
        translationBuilder.add("fish.size.huge", "Huge ");
        translationBuilder.add("fish.size.large", "Large ");
        translationBuilder.add("fish.size.small", "Small ");
        translationBuilder.add("fish.size.tiny", "Tiny ");
        translationBuilder.add("fish.size.baby", "Baby ");
        translationBuilder.add("fish.size.microscopic", "Microscopic ");

        // welcome to bee sucking at making fish puns
        translationBuilder.add("fish.flavour_text.unknown", "This doesn't seem to be a fish, but you aren't certain");
        translationBuilder.add("fish.flavour_text.salmon", "Sal you like to know");
        translationBuilder.add("fish.flavour_text.cod", "Cod is a cod which is a cod which is a cod");

        BlocksForCatchingFish.TACKLE_BOX.forEach(block -> {
            translationBuilder.add(block.asItem(), capital(((TackleBoxBlock) block).dyeColor.getName()) + " Tackle Box");
        });

    }

    public static String capital(String s) {
        s = s.substring(0, 1).toUpperCase() + s.substring(1);

        s = s.replace("_", " ");

        String[] strings =  s.split(" ");

        StringBuilder val = new StringBuilder(strings[0]);
        for (int i = 1; i < strings.length; i++) {
            String g = strings[i];
            g = g.substring(0, 1).toUpperCase() + g.substring(1);
            val.append(" ").append(g);
        }

        return val.toString();
    }
}
