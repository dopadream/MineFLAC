package com.dopadream.registry;

import com.dopadream.MineFLAC;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.attribute.BackgroundMusic;

public class SoundRegistry {

    public static final Holder.Reference<SoundEvent> MUSIC_OVERWORLD_SNOWY = registerSoundForHolder("music.overworld.snowy");
    public static final Holder.Reference<SoundEvent> MUSIC_OVERWORLD_CAVES = registerSoundForHolder("music.overworld.caves");
    public static final Holder.Reference<SoundEvent> MUSIC_OVERWORLD_NIGHT = registerSoundForHolder("music.overworld.night");
    public static final Holder.Reference<SoundEvent> MUSIC_OVERWORLD_RAINY = registerSoundForHolder("music.overworld.rainy");
    public static final Holder.Reference<SoundEvent> MUSIC_OVERWORLD_RAINY_NIGHT = registerSoundForHolder("music.overworld.rainy_night");

    public static final BackgroundMusic SNOWY_MUSIC = new BackgroundMusic(MUSIC_OVERWORLD_SNOWY);
    public static final BackgroundMusic CAVES_MUSIC = new BackgroundMusic(MUSIC_OVERWORLD_CAVES);
    public static final BackgroundMusic NIGHT_MUSIC = new BackgroundMusic(MUSIC_OVERWORLD_NIGHT);
    public static final BackgroundMusic RAINY_MUSIC = new BackgroundMusic(MUSIC_OVERWORLD_RAINY);
    public static final BackgroundMusic RAINY_NIGHT_MUSIC = new BackgroundMusic(MUSIC_OVERWORLD_RAINY_NIGHT);

    private static Holder.Reference<SoundEvent> registerSoundForHolder(String id) {
        Identifier identifier = Identifier.fromNamespaceAndPath(MineFLAC.MOD_ID, id);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static void init() {
        MineFLAC.LOGGER.info("Registering " + MineFLAC.MOD_ID + " Sounds");
        // Technically this method can stay empty, but some developers like to notify
        // the console, that certain parts of the mod have been successfully initialized
    }
}
