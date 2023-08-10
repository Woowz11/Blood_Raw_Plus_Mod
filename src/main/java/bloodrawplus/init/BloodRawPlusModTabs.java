
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package bloodrawplus.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.CreativeModeTabEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class BloodRawPlusModTabs {
	@SubscribeEvent
	public static void buildTabContentsModded(CreativeModeTabEvent.Register event) {
		event.registerCreativeModeTab(new ResourceLocation("blood_raw_plus", "blood_raw_plus_category"),
				builder -> builder.title(Component.translatable("item_group.blood_raw_plus.blood_raw_plus_category")).icon(() -> new ItemStack(Blocks.CARVED_PUMPKIN)).displayItems((parameters, tabData) -> {
					tabData.accept(BloodRawPlusModBlocks.KIRPICHIIZMARIKHUANY.get().asItem());
					tabData.accept(BloodRawPlusModBlocks.ASPHALT.get().asItem());
					tabData.accept(BloodRawPlusModItems.PPGSONG.get());
				}).withSearchBar());
	}
}
