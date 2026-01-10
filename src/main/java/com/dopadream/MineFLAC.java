package com.dopadream;

import com.dopadream.registry.BiomeTagsRegistry;
import com.dopadream.registry.SoundRegistry;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.data.worldgen.Structures;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.levelgen.structure.StructureType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MineFLAC implements ModInitializer {
	public static final String MOD_ID = "mineflac";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		SoundRegistry.init();

		BiomeModifications.create(Identifier.fromNamespaceAndPath(MOD_ID, "snowy_music"))
				.add(ModificationPhase.ADDITIONS,
						context -> context.hasTag(BiomeTagsRegistry.HAS_SNOWY_MUSIC),
						modification -> modification.getAttributes().set(EnvironmentAttributes.BACKGROUND_MUSIC, SoundRegistry.SNOWY_MUSIC));

		BiomeModifications.create(Identifier.fromNamespaceAndPath(MOD_ID, "caves_music"))
				.add(ModificationPhase.ADDITIONS,
						context -> context.hasTag(BiomeTagsRegistry.HAS_CAVES_MUSIC),
						modification -> modification.getAttributes().set(EnvironmentAttributes.BACKGROUND_MUSIC, SoundRegistry.CAVES_MUSIC));


		LOGGER.info("MineFLAC initialized!");
	}
}