/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.entity.ItemFrameRenderer
 *  net.minecraft.client.renderer.entity.state.ItemFrameRenderState
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.RenderHelper2;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ItemFrameRenderer.class})
public class ItemFrameEntityRendererMixin {
    private static final long a = 391578594024L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(ItemFrameRenderState itemFrameRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        block20: {
            long l;
            long l2;
            block19: {
                long l3 = l2 = a ^ 0x6577F54643DFL;
                long l4 = l3 ^ 0x559C96A3A62AL;
                l = l3 ^ 0x5E8FA36970ECL;
                
                if (((IEntityRenderState)itemFrameRenderState).boze$getEntity() == null) {
                    callbackInfo.cancel();
                    return;
                }
            
                
                if (RenderHelper2.b) break block19;
            
                {
                    if (ModuleHelper4.m) break block19;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l4;
                    objectArray[0] = ((IEntityRenderState)itemFrameRenderState).boze$getEntity();
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)7792940024871295726L, (long)l2) == false) break block19;
                }
                callbackInfo.cancel();
                return;
            }
            
            if (RenderHelper2.b) break block20;
        
            {
                if (ModuleHelper4.m) break block20;
                Object[] objectArray = new Object[2];
                objectArray[1] = ((IEntityRenderState)itemFrameRenderState).boze$getEntity();
                objectArray[0] = l;
                if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)7839999334143056264L, (long)l2) == false) break block20;
            }
            callbackInfo.cancel();
            return;
        }
    }
}

