package bee.sidefish.registry;

import bee.sidefish.SideFish;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.world.item.ItemStack;

public class AttachmentsToHelpFindTheFish {

    public static final AttachmentType<ItemStack> FISH = AttachmentRegistry.create(SideFish.id("fish"));

}
