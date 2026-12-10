/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.entity.layers.CustomHeadLayer
 *  net.minecraft.client.renderer.entity.state.LivingEntityRenderState
 *  net.minecraft.world.entity.EquipmentSlot
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={CustomHeadLayer.class})
public abstract class HeadFeatureRendererMixin {
    private static final long a = 5046423487566L;

    @Inject(method={"submit"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRender(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, LivingEntityRenderState livingEntityRenderState, float f, float f2, CallbackInfo callbackInfo) {
        long l = a ^ 0x3B789549D9B2L;
        long l2 = l ^ 0x26B6BE5C0CA0L;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = EquipmentSlot.HEAD;
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)6577525275981012384L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }
}

