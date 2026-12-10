/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.client.resources.sounds.TickableSoundInstance
 *  net.minecraft.client.sounds.SoundEngine
 *  net.minecraft.client.sounds.SoundEngine$PlayResult
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.mixininterfaces.ISoundSystem;
import dev.boze.client.utils.state.ModuleState13;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={SoundEngine.class})
public class SoundSystemMixin
implements ISoundSystem {
    @Unique
    private boolean paused;

    @Inject(method={"play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;"}, at={@At(value="HEAD")}, cancellable=true)
    public void play(SoundInstance soundInstance, CallbackInfoReturnable callbackInfoReturnable) {
        if (this.paused) {
            callbackInfoReturnable.setReturnValue((Object)SoundEngine.PlayResult.NOT_STARTED);
            return;
        }
        ModuleState13 moduleState13 = Bootstrap.d.post(ModuleState13.a(new Object[]{soundInstance}));
        if (moduleState13.a(new Object[0])) {
            callbackInfoReturnable.setReturnValue((Object)SoundEngine.PlayResult.NOT_STARTED);
        }
    }

    @Inject(method={"playDelayed(Lnet/minecraft/client/resources/sounds/SoundInstance;I)V"}, at={@At(value="HEAD")}, cancellable=true)
    public void play(SoundInstance soundInstance, int n, CallbackInfo callbackInfo) {
        if (this.paused) {
            callbackInfo.cancel();
            return;
        }
        ModuleState13 moduleState13 = Bootstrap.d.post(ModuleState13.a(new Object[]{soundInstance}));
        if (moduleState13.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"queueTickingSound"}, at={@At(value="HEAD")}, cancellable=true)
    public void playNextTick(TickableSoundInstance tickableSoundInstance, CallbackInfo callbackInfo) {
        if (this.paused) {
            callbackInfo.cancel();
            return;
        }
        ModuleState13 moduleState13 = Bootstrap.d.post(ModuleState13.a(new Object[]{tickableSoundInstance}));
        if (moduleState13.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Override
    public boolean isPaused() {
        return this.paused;
    }

    @Override
    public void setPaused(boolean bl) {
        this.paused = bl;
    }
}

