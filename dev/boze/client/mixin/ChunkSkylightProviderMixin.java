/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.lighting.SkyLightEngine
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.world.level.lighting.SkyLightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SkyLightEngine.class})
public class ChunkSkylightProviderMixin {
    private static final long a = 14643609007017L;

    @Inject(at={@At(value="HEAD")}, method={"propagateIncrease"}, cancellable=true)
    private void recalculateLevel(long l, long l2, int n, CallbackInfo callbackInfo) {
        long l3 = a ^ 0x1D69C9122503L;
        long l4 = l3 ^ 0x5EE397A099D0L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-3336128682470998804L, (long)l3) != false) {
            callbackInfo.cancel();
        }
    
    }
}

