/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.CommandEncoder
 *  com.mojang.blaze3d.systems.RenderPass
 *  com.mojang.blaze3d.systems.RenderPass$RenderArea
 *  com.mojang.blaze3d.systems.RenderPassDescriptor
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderPassDescriptor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent78;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CommandEncoder.class})
public abstract class CommandEncoderMixin {
    private static final long a = 126930562443179L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"createRenderPass(Lcom/mojang/blaze3d/systems/RenderPassDescriptor;)Lcom/mojang/blaze3d/systems/RenderPass;"}, at={@At(value="RETURN")})
    private void createRenderPass$RETURN(RenderPassDescriptor renderPassDescriptor, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x6C44F9F5FB61L;
        long l3 = l2 ^ 0x7CBF33E54D8BL;
        long l4 = l2 ^ 0x650A7B45006AL;
        RenderPass.RenderArea renderArea = renderPassDescriptor.renderArea;
        Object[] objectArray = new Object[2];
        objectArray[1] = renderArea;
        objectArray[0] = l3;
        int[] nArray = ClientComponent78.a(objectArray);
        
        if (nArray == null) {
            return;
        }
    
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = nArray;
        if (ClientComponent78.a(objectArray2)) {
            int n;
            block9: {
                n = Math.min(renderArea.y(), renderArea.height() - 1);
                
                if (renderArea.width() <= 0) return;
            
                if (n >= 0) break block9;
                return;
            }
            ((RenderPass)callbackInfoReturnable.getReturnValue()).enableScissor(renderArea.x(), n, 1, 1);
            return;
        }
        ((RenderPass)callbackInfoReturnable.getReturnValue()).enableScissor(nArray[0], nArray[1], nArray[2], nArray[3]);
    }
}

