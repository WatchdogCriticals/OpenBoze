/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.GpuTexture
 *  net.minecraft.client.renderer.Lightmap
 *  net.minecraft.client.renderer.state.LightmapRenderState
 *  net.minecraft.util.profiling.ProfilerFiller
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.FullBright;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.state.LightmapRenderState;
import net.minecraft.util.profiling.ProfilerFiller;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Lightmap.class})
public class LightmapTextureManagerMixin {
    @Shadow
    @Final
    private GpuTexture texture;
    private static final long a = 3038086873811L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void render$push(LightmapRenderState lightmapRenderState, CallbackInfo callbackInfo, @Local ProfilerFiller profilerFiller) {
        long l = a ^ 0x60B6325ED1EL;
        
        if (ZkmStringPool.a("\u00fd", (Object)FullBright.x, (Object)new Object[0], (long)2977690713570869455L, (long)l) == false) return;
    
        {
            if (FullBright.x.y.a() == false) return;
        }
        RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.texture, (Vector4fc)new Vector4f(1.0f, 1.0f, 1.0f, 1.0f));
        profilerFiller.pop();
        callbackInfo.cancel();
    }
}

