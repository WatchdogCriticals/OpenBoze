/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.LightmapRenderStateExtractor
 *  net.minecraft.world.entity.LivingEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LightmapRenderStateExtractor.class})
public class LightmapRenderStateExtractorMixin {
    private static final long a = 69566885646789L;

    @Inject(method={"calculateDarknessScale"}, at={@At(value="HEAD")}, cancellable=true)
    private void getDarkness$HEAD(LivingEntity livingEntity, float f, float f2, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x182C3E2D6F73L;
        long l2 = l ^ 0x538454935447L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-5186538946466597895L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(0.0f));
        }
    
    }
}

