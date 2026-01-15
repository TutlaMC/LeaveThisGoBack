package net.tutla.leavethisgoback.client.mixin;

import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyBinding.class)
public interface KeyBindingAccessor {
    @Accessor("timesPressed")
    void setTimesPressed(int value);

    @Accessor("timesPressed")
    int getTimesPressed();
}

