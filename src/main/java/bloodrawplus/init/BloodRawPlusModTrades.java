
/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package bloodrawplus.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.common.BasicItemListing;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class BloodRawPlusModTrades {
	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == BloodRawPlusModVillagerProfessions.PAWNBROKER.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.GOLD_INGOT, 60), new ItemStack(Items.GOLDEN_CHESTPLATE), new ItemStack(Blocks.OAK_SAPLING), 10000, 5, 0f));
		}
	}
}
