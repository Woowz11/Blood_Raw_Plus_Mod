
package bloodrawplus.item;

import net.minecraft.network.chat.Component;

public class PpgsongItem extends RecordItem {

	public PpgsongItem() {
		super(0, () -> ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("blood_raw_plus:ppgsong")), new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 100);
	}

}
