package bee.sidefish.datagen;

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


    }
}
