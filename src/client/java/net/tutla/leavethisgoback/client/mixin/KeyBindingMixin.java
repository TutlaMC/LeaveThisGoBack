package net.tutla.leavethisgoback.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(KeyBinding.class)
public class KeyBindingMixin {


    @Unique
    private static int lastSlot = -1;

    @Unique
    private static boolean doingshi = false; // so that it doesnt go recursing spam my ass somehow bsod

    @Inject(method = "onKeyPressed", at = @At("HEAD"), cancellable = true)
    private static void intercept(InputUtil.Key key, CallbackInfo ci) {
        if (doingshi) return; // if doingshi then itll ACTUALLY run the normal vanilla shi

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        ///////////////////
        int touchedSlot = -1;

        KeyBinding[] hotbar = client.options.hotbarKeys;

        for (int i = 0; i < hotbar.length; i++) {
            if (Objects.equals(hotbar[i].getBoundKeyTranslationKey(), key.getTranslationKey())) { // ts slot is current key or no
                touchedSlot = i;
                break;
            }
        }

        if (touchedSlot == -1) return;

        int currentSlot = client.player.getInventory().getSelectedSlot();
        if (touchedSlot == currentSlot && lastSlot != -1) {
            ci.cancel();

            doingshi = true;
            selectSlot(lastSlot);
            doingshi = false;

        } else {
            lastSlot = currentSlot;
        }
    }

    @Unique
    private static void selectSlot(int slot) {

        MinecraftClient client = MinecraftClient.getInstance();
        KeyBinding kb = client.options.hotbarKeys[slot];

        KeyBindingAccessor acc = (KeyBindingAccessor) kb;
        acc.setTimesPressed(acc.getTimesPressed() + 1); // magic
    }

}


