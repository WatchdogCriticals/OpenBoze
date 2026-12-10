/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.entity.LightningBoltRenderer
 *  org.joml.Matrix4fc
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.utils.state.IntState5;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.LightningBoltRenderer;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={LightningBoltRenderer.class})
public class LightningEntityRendererMixin {
    private static final long a = 8287178728320L;
    private static final Map d = new HashMap(13);

    @Inject(method={"quad"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onDrawBranch(Matrix4fc matrix4fc, VertexConsumer vertexConsumer, float f, float f2, int n, float f3, float f4, float f5, float f6, float f7, float f8, float f9, boolean bl, boolean bl2, boolean bl3, boolean bl4, CallbackInfo callbackInfo) {
        block18: {
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            Matrix4fc matrix4fc2;
            VertexConsumer vertexConsumer2;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            Matrix4fc matrix4fc3;
            VertexConsumer vertexConsumer3;
            float f22;
            float f23;
            float f24;
            float f25;
            float f26;
            float f27;
            Matrix4fc matrix4fc4;
            VertexConsumer vertexConsumer4;
            float f28;
            float f29;
            float f30;
            float f31;
            float f32;
            float f33;
            Matrix4fc matrix4fc5;
            VertexConsumer vertexConsumer5;
            long l = a ^ 0x60430C0A0D1EL;
            long l2 = l ^ 0x5912094992B5L;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)2882729202727911836L, (long)l) == false || !WorldTweaks.x.W.a().booleanValue()) break block18;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            IntState5 intState5 = WorldTweaks.x.X.a((Object[])new Object[0]).b.a(objectArray);
            
            vertexConsumer5 = vertexConsumer;
            matrix4fc5 = matrix4fc;
            f33 = f;
            f32 = bl ? f9 : -f9;
        
            
            f31 = f33 + f32;
            f30 = n * 16;
            f29 = f2;
            f28 = bl2 ? f9 : -f9;
        
            
            vertexConsumer5.addVertex(matrix4fc5, f31, f30, f29 + f28).setColor((float)intState5.d / 255.0f, (float)intState5.e / 255.0f, (float)intState5.f / 255.0f, WorldTweaks.x.X.a((Object[])new Object[0]).c / 255.0f);
            vertexConsumer4 = vertexConsumer;
            matrix4fc4 = matrix4fc;
            f27 = f3;
            f26 = bl ? f8 : -f8;
        
            
            f25 = f27 + f26;
            f24 = (n + 1) * 16;
            f23 = f4;
            f22 = bl2 ? f8 : -f8;
        
            
            vertexConsumer4.addVertex(matrix4fc4, f25, f24, f23 + f22).setColor((float)intState5.d / 255.0f, (float)intState5.e / 255.0f, (float)intState5.f / 255.0f, WorldTweaks.x.X.a((Object[])new Object[0]).c / 255.0f);
            vertexConsumer3 = vertexConsumer;
            matrix4fc3 = matrix4fc;
            f21 = f3;
            f20 = bl3 ? f8 : -f8;
        
            
            f19 = f21 + f20;
            f18 = (n + 1) * 16;
            f17 = f4;
            f16 = bl4 ? f8 : -f8;
        
            
            vertexConsumer3.addVertex(matrix4fc3, f19, f18, f17 + f16).setColor((float)intState5.d / 255.0f, (float)intState5.e / 255.0f, (float)intState5.f / 255.0f, WorldTweaks.x.X.a((Object[])new Object[0]).c / 255.0f);
            vertexConsumer2 = vertexConsumer;
            matrix4fc2 = matrix4fc;
            f15 = f;
            f14 = bl3 ? f9 : -f9;
        
            
            f13 = f15 + f14;
            f12 = n * 16;
            f11 = f2;
            f10 = bl4 ? f9 : -f9;
        
            vertexConsumer2.addVertex(matrix4fc2, f13, f12, f11 + f10).setColor((float)intState5.d / 255.0f, (float)intState5.e / 255.0f, (float)intState5.f / 255.0f, WorldTweaks.x.X.a((Object[])new Object[0]).c / 255.0f);
            callbackInfo.cancel();
        }
    }
}

