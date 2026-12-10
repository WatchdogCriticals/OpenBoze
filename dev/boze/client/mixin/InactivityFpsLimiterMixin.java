/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.FramerateLimitTracker
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.platform.FramerateLimitTracker;
import dev.boze.client.core.ZkmStringPool;
import java.util.HashMap;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FramerateLimitTracker.class})
public class InactivityFpsLimiterMixin {
    private static final long a = 134751294029621L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getFramerateLimit"}, at={@At(value="TAIL")}, cancellable=true)
    private void update$TAIL(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4C818708C18L;
        long l2 = l ^ 0x1A81AE4C51ACL;
        
        if ((Integer)callbackInfoReturnable.getReturnValue() == 10) return;
    
        {
            if ((Integer)callbackInfoReturnable.getReturnValue() == 30) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)-835821831327584204L, (long)l) == -1) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        callbackInfoReturnable.setReturnValue((Object)((int)ZkmStringPool.a("r", (Object)objectArray, (long)-835821831327584204L, (long)l)));
    }
}

