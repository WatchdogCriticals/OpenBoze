/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.WorldBorderRenderer
 *  net.minecraft.client.renderer.state.level.WorldBorderRenderState
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.renderer.WorldBorderRenderer;
import net.minecraft.client.renderer.state.level.WorldBorderRenderState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={WorldBorderRenderer.class})
public class WorldBorderRenderingMixin {
    private static final long a = 3607307896543L;

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(WorldBorderRenderState worldBorderRenderState, Vec3 vec3, double d, double d2, CallbackInfo callbackInfo) {
        long l = a ^ 0x22A0C983D6C9L;
        long l2 = l ^ 0x32842BC50F3BL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-7637241310667401618L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }
}

