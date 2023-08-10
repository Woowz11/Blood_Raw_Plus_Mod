
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package bloodrawplus.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import bloodrawplus.item.PpgsongItem;

import bloodrawplus.BloodRawPlusMod;

public class BloodRawPlusModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, BloodRawPlusMod.MODID);
	public static final RegistryObject<Item> KIRPICHIIZMARIKHUANY = block(BloodRawPlusModBlocks.KIRPICHIIZMARIKHUANY);
	public static final RegistryObject<Item> ASPHALT = block(BloodRawPlusModBlocks.ASPHALT);
	public static final RegistryObject<Item> PPGSONG = REGISTRY.register("ppgsong", () -> new PpgsongItem());

	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
