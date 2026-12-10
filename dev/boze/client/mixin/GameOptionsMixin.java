/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.CameraType
 *  net.minecraft.client.Options
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Freecam;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Options.class})
public class GameOptionsMixin {
    private static final long a = 132547529832071L;

    @Inject(method={"setCameraType"}, at={@At(value="HEAD")}, cancellable=true)
    private void setPerspective(CameraType cameraType, CallbackInfo callbackInfo) {
        long l = a ^ 0x792E27A840E0L;
        
        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)3528821573457418597L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }
}

