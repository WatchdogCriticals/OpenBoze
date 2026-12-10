/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  net.minecraft.client.renderer.rendertype.OutputTarget
 *  net.minecraft.client.renderer.rendertype.PreparedRenderType
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import dev.boze.client.gui.components.TextComponent3;
import dev.boze.client.gui.components.TextComponent4;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={PreparedRenderType.class})
public class RenderLayerMixin {
    @WrapOperation(method={"drawFromBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;III)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/rendertype/OutputTarget;getRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;")})
    private RenderTarget draw$get(OutputTarget outputTarget, Operation operation) {
        if (TextComponent4.d) {
            return TextComponent4.c;
        }
        if (TextComponent4.f) {
            if (TextComponent3.a(new Object[0])) {
                return TextComponent3.a(new Object[0]);
            }
            return TextComponent4.e;
        }
        return (RenderTarget)operation.call(new Object[]{outputTarget});
    }
}

