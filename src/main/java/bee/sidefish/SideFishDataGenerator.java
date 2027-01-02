package bee.sidefish;

import bee.sidefish.datagen.FishLanguageProvider;
import bee.sidefish.datagen.FishModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SideFishDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(FishLanguageProvider::new);
		pack.addProvider(FishModelProvider::new);
    }
}
