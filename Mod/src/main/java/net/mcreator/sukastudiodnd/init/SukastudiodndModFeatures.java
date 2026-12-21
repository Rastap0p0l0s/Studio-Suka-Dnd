package net.mcreator.sukastudiodnd.init;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.sukastudiodnd.SukastudiodndMod;

import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;

import java.util.function.Predicate;

public class SukastudiodndModFeatures {
	public static void load() {
		BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "deeplsate_draconium_ore")));
		BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "deepslate_frost_ore")));
		BiomeModifications.addFeature(context -> {
			if (context.getBiomeKey().equals(ResourceKey.create(Registries.BIOME, ResourceLocation.parse("plains"))))
				return true;
			return false;
		}, GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "divine_gold_ore")));
		BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "frost_ore")));
		BiomeModifications.addFeature(context -> {
			if (context.hasTag(TagKey.create(Registries.BIOME, ResourceLocation.parse("minecraft:is_end"))))
				return true;
			return false;
		}, GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "voidlite_ore")));
		BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "deepslate_divine_gold_ore")));
		BiomeModifications.addFeature(context -> {
			if (context.hasTag(TagKey.create(Registries.BIOME, ResourceLocation.parse("minecraft:is_nether"))))
				return true;
			return false;
		}, GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "flamesteel_ore")));
		BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "deepslate_ghost_iron_ore")));
		BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "ghost_iron_ore")));
	}

	private static void register(String registryname, Feature feature, Predicate<BiomeSelectionContext> biomes, GenerationStep.Decoration stage) {
		register(registryname, feature);
		BiomeModifications.addFeature(biomes, stage, ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, registryname)));
	}

	private static void register(String registryname, Feature feature) {
		Registry.register(BuiltInRegistries.FEATURE, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, registryname), feature);
	}
}