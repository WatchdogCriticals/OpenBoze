/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.feature.ItemFeatureRenderer
 *  net.minecraft.client.renderer.rendertype.RenderType
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={ItemFeatureRenderer.class})
public abstract class ItemRendererMixin {
    private static final long a = 63522903089640L;

    @WrapOperation(method={"getFoilBuffer"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer;getVertexBuilder(Lnet/minecraft/client/renderer/rendertype/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;")})
    private VertexConsumer getItemGlintConsumer$noGlint(ItemFeatureRenderer itemFeatureRenderer, RenderType renderType, Operation operation, RenderType renderType2, PoseStack.Pose pose) {
        RenderType renderType3;
        Object[] objectArray;
        Operation operation2;
        long l = a ^ 0x7ADCF1724978L;
        long l2 = l ^ 0x26D2CA51AE43L;
        
        operation2 = operation;
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = itemFeatureRenderer;
        Object[] objectArray3 = objectArray2;
        objectArray = objectArray2;
        int n = 1;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        renderType3 = ZkmStringPool.a("r", (Object)objectArray4, (long)-5987748519803947364L, (long)l) != false ? renderType2 : renderType;
    
        objectArray3[n] = renderType3;
        return (VertexConsumer)operation2.call(objectArray);
    }
}

