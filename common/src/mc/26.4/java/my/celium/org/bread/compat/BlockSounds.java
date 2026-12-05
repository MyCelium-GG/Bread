package my.celium.org.bread.compat;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** A block's sounds, which became data-driven sets in 26.4 (this copy: 26.4). */
public final class BlockSounds {
    private BlockSounds() {
    }

    /** Placing sound, or {@code null} for none. */
    public static SoundEvent place(Level level, BlockState state) {
        return state.getSounds(level).placeSound().map(Holder::value).orElse(null);
    }

    /** Breaking sound, or {@code null} for none. */
    public static SoundEvent breaking(Level level, BlockState state) {
        return state.getSounds(level).breakSound().map(Holder::value).orElse(null);
    }

    public static float volume(Level level, BlockState state) {
        return state.getSounds(level).volume();
    }

    public static float pitch(Level level, BlockState state) {
        return state.getSounds(level).pitch();
    }
}
