package com.dopadream.mixin.client;

import com.dopadream.registry.BiomeTagsRegistry;
import com.dopadream.registry.SoundRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.Music;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin {

    @Shadow
    @Nullable
    public LocalPlayer player;

    @Shadow
    @Nullable
    public ClientLevel level;

    @Inject(method = "getSituationalMusic", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isUnderWater()Z", shift = At.Shift.AFTER), cancellable = true)
    private void getSituationalMusic(CallbackInfoReturnable<Music> cir) {
        BlockPos playerPos = this.player.blockPosition();
        Holder<Biome> biome = level.getBiome(playerPos);
        Biome.Precipitation precipitation = biome.value().getPrecipitationAt(playerPos, playerPos.getY());

        boolean isInCave = (!level.canSeeSky(player.blockPosition()) && player.getY() < level.getSeaLevel()) || biome.is(BiomeTagsRegistry.HAS_CAVES_MUSIC);
        boolean creativeMode = this.player.getAbilities().instabuild && this.player.getAbilities().mayfly;
        boolean underWater = this.player.isUnderWater();

        // Cave music check
        if (isInCave
                && !biome.is(Biomes.LUSH_CAVES)
                && !biome.is(Biomes.DEEP_DARK)) {
            cir.setReturnValue(SoundRegistry.CAVES_MUSIC.select(creativeMode, underWater).orElse(null));
        }

        // Nighttime music check
        if (level.getSkyDarken() >= 5 && !isInCave) {
            if (precipitation == Biome.Precipitation.RAIN) {
                if (level.isRaining()) {
                    cir.setReturnValue(SoundRegistry.RAINY_NIGHT_MUSIC.select(creativeMode, underWater).orElse(null));
                }
            } else {
                cir.setReturnValue(SoundRegistry.NIGHT_MUSIC.select(creativeMode, underWater).orElse(null));
            }
        }

        // Rain music check
        if (level.isRaining() && precipitation == Biome.Precipitation.RAIN && !isInCave) {
            cir.setReturnValue(SoundRegistry.RAINY_MUSIC.select(creativeMode, underWater).orElse(null));
        }

    }
}
