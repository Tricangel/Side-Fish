package bee.sidefish.datagen;

import bee.sidefish.block.TackleBoxBlock;
import bee.sidefish.registry.BlocksForCatchingFish;
import bee.sidefish.registry.ItemsForTheSide;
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

        translationBuilder.add(ItemsForTheSide.BASS, "Bass");
        translationBuilder.add(ItemsForTheSide.DUNE_FISH, "Dune Fish");
        translationBuilder.add(ItemsForTheSide.MAW_MOUTH, "Maw Mouth");
        translationBuilder.add(ItemsForTheSide.TROUT, "Trout");

        // welcome to bee sucking at making fish puns [neb here: don't worry my jokes are fishy enough]
        translationBuilder.add("fish.flavour_text.unknown", "This doesn't seem to be a fish, but you aren't certain");

        translationBuilder.add("fish.flavour_text.salmon1", "Sal you like to know");
        translationBuilder.add("fish.flavour_text.salmon2", "Bears would love this catch");
        translationBuilder.add("fish.flavour_text.salmon3", "Don't be SALty about MONdays");

        translationBuilder.add("fish.flavour_text.cod1", "Cod is a cod which is a cod which is a cod");
        translationBuilder.add("fish.flavour_text.cod2", "Finally, I cod one");
        translationBuilder.add("fish.flavour_text.cod3", "Have you ever played cod? Like the fish, not the shooter");

        translationBuilder.add("fish.flavour_text.trout1", "How will this affect the trout population");

        translationBuilder.add("fish.flavour_text.bass1", "He said NO PICKLES!!!!!");

        translationBuilder.add("fish.flavour_text.maw_mouth1", "They're just hungry");

        translationBuilder.add("fish.flavour_text.dune_fish1", "Tastes like rocks");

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
