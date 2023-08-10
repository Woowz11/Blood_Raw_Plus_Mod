
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package bloodrawplus.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import bloodrawplus.block.KirpichiizmarikhuanyBlock;
import bloodrawplus.block.AsphaltBlock;

import bloodrawplus.BloodRawPlusMod;

public class BloodRawPlusModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, BloodRawPlusMod.MODID);
	public static final RegistryObject<Block> KIRPICHIIZMARIKHUANY = REGISTRY.register("kirpichiizmarikhuany", () -> new KirpichiizmarikhuanyBlock());
	public static final RegistryObject<Block> ASPHALT = REGISTRY.register("asphalt", () -> new AsphaltBlock());
}
