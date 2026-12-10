/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MapRenderer
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.state.MapRenderState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.MapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={MapRenderer.class})
public class MapRendererMixin {
    private static final long a = 58958926810577L;

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    public void draw(MapRenderState mapRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, boolean bl, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x19FE6D429ECAL;
        long l2 = l ^ 0x75A652EB0AE8L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)1580788946224851723L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }
}

