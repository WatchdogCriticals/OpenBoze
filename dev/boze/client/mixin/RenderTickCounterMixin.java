/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.DeltaTracker$Timer
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.ModuleHelper5;
import net.minecraft.client.DeltaTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={DeltaTracker.Timer.class})
public class RenderTickCounterMixin {
    @Shadow
    private float deltaTicks;
    private static final long a = 19540027405264L;

    @Inject(method={"advanceGameTime(J)I"}, at={@At(value="FIELD", target="Lnet/minecraft/client/DeltaTracker$Timer;lastMs:J", opcode=181)})
    private void beginRenderTick$lastTimeMillis(long l, CallbackInfoReturnable callbackInfoReturnable) {
        block3: {
            block2: {
                long l2;
                long l3 = l2 = a ^ 0x3186F359AAF0L;
                long l4 = l3 ^ 0x7C0E77B31538L;
                long l5 = l3 ^ 0x19A077874D6L;
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (!ClientComponent80.a(objectArray)) break block2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                this.deltaTicks *= (float)ModuleHelper5.a(objectArray2);
                break block3;
            
            }
            ModuleHelper5.c(new Object[0]);
        }
    }
}

