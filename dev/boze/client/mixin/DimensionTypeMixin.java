/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.dimension.DimensionType
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.FullBright;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={DimensionType.class})
public class DimensionTypeMixin {
    @Shadow
    @Final
    private float ambientLight;
    private static final long a = 125745201064196L;

    @Inject(method={"ambientLight"}, at={@At(value="HEAD")}, cancellable=true)
    private void ambientLight(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4774B7DA6A91L;
        
        if (ZkmStringPool.a("\u00fd", (Object)FullBright.x, (Object)new Object[0], (long)-4248354545564062569L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(Math.max(this.ambientLight, FullBright.x.A.a(new Object[0]).floatValue())));
        }
    
    }
}

