/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.StagedVertexBuffer
 *  net.minecraft.client.renderer.StagedVertexBuffer$Draw
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.instances.impl.VertexConsumerImpl;
import dev.boze.client.utils.RenderHelper2;
import net.minecraft.client.renderer.StagedVertexBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={StagedVertexBuffer.class})
public class StagedVertexBufferMixin {
    @Inject(method={"getVertexBuilder"}, at={@At(value="RETURN")}, cancellable=true)
    private void getVertexBuilder$captureCuboid(StagedVertexBuffer.Draw draw, CallbackInfoReturnable callbackInfoReturnable) {
        if (RenderHelper2.b) {
            callbackInfoReturnable.setReturnValue((Object)VertexConsumerImpl.a);
        }
    }
}

