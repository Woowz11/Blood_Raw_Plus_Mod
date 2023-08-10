
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package bloodrawplus.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import bloodrawplus.BloodRawPlusMod;

public class BloodRawPlusModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, BloodRawPlusMod.MODID);
	public static final RegistryObject<SoundEvent> PPGSONG = REGISTRY.register("ppgsong", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("blood_raw_plus", "ppgsong")));
}
