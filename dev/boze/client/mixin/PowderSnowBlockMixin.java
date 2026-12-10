/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.PowderSnowBlock
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.movement.Jesus;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={PowderSnowBlock.class})
public class PowderSnowBlockMixin {
    private static final long a = 100441669987935L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"canEntityWalkOnPowderSnow"}, at={@At(value="RETURN")}, cancellable=true)
    private static void onCanWalkOnPowderSnow(Entity entity, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x7ED18FB7CF6L;
        
        if (ZkmStringPool.a("\u00fd", (Object)Jesus.x, (Object)new Object[0], (long)1456555564885097899L, (long)l) == false) return;
    
        {
            if (Jesus.x.G.a() == false) return;
        }
        callbackInfoReturnable.setReturnValue((Object)true);
    }
}

