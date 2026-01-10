package com.dopadream.registry;

import com.dopadream.MineFLAC;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.NotNull;

public class BiomeTagsRegistry {
    public static final TagKey<Biome> HAS_SNOWY_MUSIC = bind("music_pool/has_snowy_music");
    public static final TagKey<Biome> HAS_CAVES_MUSIC = bind("music_pool/has_caves_music");

    private BiomeTagsRegistry() {
        throw new UnsupportedOperationException("MineFLAC BiomeTags contains only static declarations.");
    }

    @NotNull
    private static TagKey<Biome> bind(@NotNull String path) {
        return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MineFLAC.MOD_ID, path));
    }
}
