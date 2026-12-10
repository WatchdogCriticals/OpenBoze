/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderPass
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.systems.RenderSystem$AutoStorageIndexBuffer
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  net.minecraft.client.renderer.RenderPipelines
 *  net.minecraft.client.renderer.SkyRenderer
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent68;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.gui.components.TextComponent7;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.SkyUniformHelper;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SkyRenderer;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SkyRenderer.class})
public abstract class SkyRenderingMixin {
    @Shadow
    @Final
    private GpuBuffer starBuffer;
    @Shadow
    private int starIndexCount;
    @Shadow
    @Final
    private RenderSystem.AutoStorageIndexBuffer quadIndices;
    private static final long a = 133598498202866L;

    @Inject(method={"renderSkyDisc"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$renderTopSky(int n, CallbackInfo callbackInfo) {
        if (SkyRenderingMixin.boze$renderCustomSky(WorldTweaks.x.Q.a(new Object[0]))) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"renderEndSky"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$renderEndSky(CallbackInfo callbackInfo) {
        if (SkyRenderingMixin.boze$renderCustomSky(WorldTweaks.x.R.a(new Object[0]))) {
            callbackInfo.cancel();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean boze$renderCustomSky(StringState9 stringState9) {
        float f;
        float f2;
        Minecraft minecraft;
        float f3;
        IntState5 intState5;
        long l;
        long l2;
        block8: {
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            block7: {
                long l8 = l7 = a ^ 0x13F6C3E67B51L;
                l2 = l8 ^ 0x5103FAAA49C6L;
                l6 = l8 ^ 0x54AF97FAE388L;
                l5 = l8 ^ 0x644CA32046C9L;
                l4 = l8 ^ 0xE9D7707491EL;
                l = l8 ^ 0x26882E9DBB12L;
                l3 = l8 ^ 0x39067EBA4858L;
                
                if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)6430171951914643617L, (long)l7) == false) return false;
            
                if (WorldTweaks.x.P.a().booleanValue()) break block7;
                return false;
            }
            ClientComponent79 clientComponent79 = stringState9.b;
            Object[] objectArray = new Object[1];
            objectArray[0] = l6;
            intState5 = clientComponent79.a(objectArray);
            f3 = stringState9.c;
            minecraft = Minecraft.getInstance();
            f2 = minecraft.getWindow().getWidth();
            f = minecraft.getWindow().getHeight();
            
            if (!(clientComponent79 instanceof LYr4ZbCryptoHelper)) break block8;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l;
            objectArray2[2] = ClientHelper5.a;
            objectArray2[1] = EspPipelineHelper.v;
            objectArray2[0] = minecraft.gameRenderer.mainRenderTarget();
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(f2, f));
            objectArray3[0] = "SizeUBO";
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = Float.valueOf(f3);
            objectArray4[2] = Float.valueOf(intState5.c(new Object[0]));
            objectArray4[1] = Float.valueOf(intState5.b(new Object[0]));
            objectArray4[0] = Float.valueOf(intState5.a(new Object[0]));
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = SkyUniformHelper.a(objectArray4);
            objectArray5[0] = "SkyUBO";
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l5;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l4;
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = ClientComponent70.a(objectArray7);
            objectArray8[2] = l3;
            objectArray8[1] = ClientComponent70.a(objectArray6);
            objectArray8[0] = "u_Gradient";
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l2;
            ClientComponent77.d(objectArray2).e(objectArray3).e(objectArray5).f(objectArray8).a(objectArray9);
            return true;
        
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = ClientHelper5.a;
        objectArray[1] = EspPipelineHelper.u;
        objectArray[0] = minecraft.gameRenderer.mainRenderTarget();
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(f2, f));
        objectArray10[0] = "SizeUBO";
        Object[] objectArray11 = new Object[4];
        objectArray11[3] = Float.valueOf(f3);
        objectArray11[2] = Float.valueOf((float)intState5.f / 255.0f);
        objectArray11[1] = Float.valueOf((float)intState5.e / 255.0f);
        objectArray11[0] = Float.valueOf((float)intState5.d / 255.0f);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = SkyUniformHelper.a(objectArray11);
        objectArray12[0] = "SkyUBO";
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l2;
        ClientComponent77.d(objectArray).e(objectArray10).e(objectArray12).a(objectArray13);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"renderStars"}, at={@At(value="HEAD")}, cancellable=true)
    private void boze$renderStars(float f, PoseStack poseStack, CallbackInfo callbackInfo) {
        WorldTweaks worldTweaks;
        long l;
        long l2;
        long l3;
        long l4;
        block9: {
            long l5 = l4 = a ^ 0x77703FF146F3L;
            l3 = l5 ^ 0x356B9C3942E7L;
            l2 = l5 ^ 0x1E4B9F7696B8L;
            l = l5 ^ 0x30296BEDDE2AL;
            worldTweaks = WorldTweaks.x;
            
            if (ZkmStringPool.a("\u00fd", (Object)worldTweaks, (Object)new Object[0], (long)7250491748606692611L, (long)l4) == false) return;
        
            if (worldTweaks.S.a().booleanValue()) break block9;
            return;
        }
        StringState9 stringState9 = worldTweaks.V.a(new Object[0]);
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        IntState5 intState5 = stringState9.b.a(objectArray);
        Vector4f vector4f = new Vector4f(f * ((float)intState5.d / 255.0f), f * ((float)intState5.e / 255.0f), f * ((float)intState5.f / 255.0f), f * stringState9.c);
        Minecraft minecraft = Minecraft.getInstance();
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        matrix4fStack.pushMatrix();
        matrix4fStack.mul((Matrix4fc)poseStack.last().pose());
        this.boze$drawStars(minecraft.gameRenderer.mainRenderTarget().getColorTextureView(), minecraft.gameRenderer.mainRenderTarget().getDepthTextureView(), vector4f);
        int n = worldTweaks.U.a(new Object[0]);
        if (n > 0) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = n;
            RenderTarget renderTarget = TextComponent7.a.a(objectArray2);
            
            if (renderTarget != null) {
                this.boze$drawStars(renderTarget.getColorTextureView(), renderTarget.getDepthTextureView(), vector4f);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                TextComponent7.a.a(objectArray3);
            }
        
        }
        matrix4fStack.popMatrix();
        callbackInfo.cancel();
    }

    @Unique
    private void boze$drawStars(GpuTextureView gpuTextureView, GpuTextureView gpuTextureView2, Vector4f vector4f) {
        int n;
        GpuBuffer gpuBuffer;
        long l = a ^ 0x97A6E0AECDEL;
        long l2 = l ^ 0x4E66599E2166L;
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        float f = WorldTweaks.x.T.a(new Object[0]).floatValue();
        if (Math.abs(f - 1.0f) < 1.0E-4f) {
            gpuBuffer = this.starBuffer;
            n = this.starIndexCount;
        } else {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Float.valueOf(f);
            gpuBuffer = ClientComponent68.a.a(objectArray);
            n = ClientComponent68.a.a(new Object[0]);
        }
        GpuBuffer gpuBuffer2 = this.quadIndices.getBuffer(n);
        GpuBufferSlice gpuBufferSlice = RenderSystem.getDynamicUniforms().writeTransform((Matrix4f)matrix4fStack, vector4f, new Vector3f(), new Matrix4f());
        try (RenderPass renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Stars", gpuTextureView, Optional.empty(), gpuTextureView2, OptionalDouble.empty());){
            renderPass.setPipeline(RenderPipelines.STARS);
            RenderSystem.bindDefaultUniforms((RenderPass)renderPass);
            renderPass.setUniform("DynamicTransforms", gpuBufferSlice);
            renderPass.setVertexBuffer(0, gpuBuffer.slice());
            renderPass.setIndexBuffer(gpuBuffer2, this.quadIndices.type());
            renderPass.drawIndexed(n, 1, 0, 0, 0);
        }
    }
}

