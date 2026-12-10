/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.PrimitiveTopology
 *  com.mojang.blaze3d.pipeline.BindGroupLayout
 *  com.mojang.blaze3d.pipeline.BlendFunction
 *  com.mojang.blaze3d.pipeline.ColorTargetState
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Builder
 *  com.mojang.blaze3d.shaders.ShaderType
 *  com.mojang.blaze3d.shaders.UniformType
 *  com.mojang.blaze3d.systems.GpuDevice
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.packs.resources.Resource
 *  net.minecraft.server.packs.resources.ResourceManager
 *  org.apache.commons.io.IOUtils
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BozeHelper;
import dev.boze.client.utils.ColorHelper;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.apache.commons.io.IOUtils;

public final class EspPipelineHelper {
    public static final RenderPipeline a;
    public static final RenderPipeline b;
    public static final RenderPipeline c;
    public static final RenderPipeline d;
    public static final RenderPipeline e;
    public static final RenderPipeline f;
    public static final RenderPipeline g;
    public static final RenderPipeline h;
    public static final RenderPipeline i;
    public static final RenderPipeline j;
    public static final RenderPipeline k;
    public static final RenderPipeline l;
    public static final RenderPipeline m;
    public static final RenderPipeline n;
    public static final RenderPipeline o;
    public static final RenderPipeline p;
    public static final RenderPipeline q;
    public static final RenderPipeline r;
    public static final RenderPipeline s;
    public static final RenderPipeline t;
    public static final RenderPipeline u;
    public static final RenderPipeline v;
    public static final RenderPipeline w;
    public static final RenderPipeline x;
    public static final RenderPipeline y;
    public static final RenderPipeline z;
    public static final RenderPipeline A;
    public static final RenderPipeline B;
    public static final RenderPipeline C;
    public static final RenderPipeline D;
    public static final RenderPipeline E;
    public static final RenderPipeline F;
    public static final RenderPipeline G;
    public static final RenderPipeline H;
    public static final RenderPipeline I;
    public static final RenderPipeline J;
    public static final RenderPipeline K;
    public static final RenderPipeline L;
    public static final RenderPipeline M;
    private static final long N;

    public static void a(Object[] objectArray) {
    }

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = N ^ l;
        EspPipelineHelper.a(new Object[0]);
        GpuDevice gpuDevice = RenderSystem.getDevice();
        CallSite callSite = ZkmStringPool.a("r", (long)-6956892761053634491L, (long)l);
        ResourceManager resourceManager = Minecraft.getInstance().getResourceManager();
        Field[] fieldArray = EspPipelineHelper.class.getDeclaredFields();
        int n = fieldArray.length;
        int n2 = 0;
        while (n2 < n) {
            block5: {
                block6: {
                    Field field = fieldArray[n2];
                    try {
                        if (callSite != null) break block5;
                        if (!RenderPipeline.class.isAssignableFrom(field.getType())) break block6;
                    }
                    catch (IllegalAccessException illegalAccessException) {
                        throw ZkmStringPool.a("r", (Object)illegalAccessException, (long)-6941059202919105409L, (long)l);
                    }
                    try {
                        RenderPipeline renderPipeline = (RenderPipeline)field.get(null);
                        ResourceManager resourceManager2 = resourceManager;
                        gpuDevice.precompilePipeline(renderPipeline, (arg_0, arg_1) -> EspPipelineHelper.lambda$precompile$0(resourceManager2, arg_0, arg_1));
                    }
                    catch (IllegalAccessException illegalAccessException) {
                        throw new RuntimeException(illegalAccessException);
                    }
                }
                ++n2;
            }
            if (callSite == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ String lambda$precompile$0(ResourceManager var0, Identifier var1_1, ShaderType var2_2) {
        block13: {
            block12: {
                var3_3 = EspPipelineHelper.N ^ 75872575267066L;
                var6_4 = (Resource)var0.getResource(var1_1).get();
                var5_5 = ZkmStringPool.a("r", (long)8479281227937581725L, (long)var3_3);
                var7_6 = var6_4.open();
                try {
                    var8_8 = IOUtils.toString((InputStream)var7_6, (Charset)StandardCharsets.UTF_8);
                }
                catch (Throwable var8_9) {
                    try {
                        block14: {
                            try {
                                v0 = var7_6;
                                if (var5_5 == null) {
                                    if (v0 == null) break block14;
                                }
                                ** GOTO lbl20
                            }
                            catch (Throwable v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)8463447670852032167L, (long)var3_3);
                            }
                            try {
                                v0 = var7_6;
lbl20:
                                // 2 sources

                                v0.close();
                            }
                            catch (Throwable var9_10) {
                                var8_9.addSuppressed(var9_10);
                            }
                        }
                        throw var8_9;
                    }
                    catch (IOException var7_7) {
                        throw new RuntimeException(var7_7);
                    }
                }
                try {
                    v2 = var7_6;
                    if (var5_5 != null) break block12;
                    if (v2 == null) break block13;
                }
                catch (Throwable v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)8463447670852032167L, (long)var3_3);
                }
                v2 = var7_6;
            }
            v2.close();
        }
        return var8_8;
    }

    static {
        N = 127998102720650L;
        long l = N ^ 0x37D4072E56FFL;
        long l2 = l ^ 0x5B209140CCA0L;
        Object[] objectArray = new Object[2];
        objectArray[1] = "pipeline/standard/rgba_3d";
        objectArray[0] = l2;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "shaders/standard/position_color.vert";
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "shaders/standard/position_rgba.frag";
        objectArray3[0] = l2;
        a = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray)).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray2)).withFragmentShader(BozeHelper.a(objectArray3)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = "pipeline/standard/gradient_3d";
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "shaders/standard/position_gradient.vert";
        objectArray5[0] = l2;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = "shaders/standard/position_gradient.frag";
        objectArray6[0] = l2;
        b = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray4)).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray5)).withFragmentShader(BozeHelper.a(objectArray6)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = "pipeline/standard/rgba_3d_nocull";
        objectArray7[0] = l2;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "shaders/standard/position_color.vert";
        objectArray8[0] = l2;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = "shaders/standard/position_rgba.frag";
        objectArray9[0] = l2;
        c = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray7)).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray8)).withFragmentShader(BozeHelper.a(objectArray9)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = "pipeline/standard/gradient_3d_nocull";
        objectArray10[0] = l2;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "shaders/standard/position_gradient.vert";
        objectArray11[0] = l2;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = "shaders/standard/position_gradient.frag";
        objectArray12[0] = l2;
        d = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray10)).withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray11)).withFragmentShader(BozeHelper.a(objectArray12)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = "pipeline/standard/rgba_2d";
        objectArray13[0] = l2;
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = "shaders/standard/position_color.vert";
        objectArray14[0] = l2;
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = "shaders/standard/position_rgba.frag";
        objectArray15[0] = l2;
        e = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray13)).withVertexBinding(0, ColorHelper.g).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray14)).withFragmentShader(BozeHelper.a(objectArray15)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = "pipeline/standard/rgba_2d_lines";
        objectArray16[0] = l2;
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = "shaders/standard/position_color.vert";
        objectArray17[0] = l2;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "shaders/standard/position_rgba.frag";
        objectArray18[0] = l2;
        f = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray16)).withVertexBinding(0, ColorHelper.g).withPrimitiveTopology(PrimitiveTopology.DEBUG_LINES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray17)).withFragmentShader(BozeHelper.a(objectArray18)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = "pipeline/standard/hsba_2d";
        objectArray19[0] = l2;
        Object[] objectArray20 = new Object[2];
        objectArray20[1] = "shaders/standard/position_color.vert";
        objectArray20[0] = l2;
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = "shaders/standard/position_hsba.frag";
        objectArray21[0] = l2;
        g = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray19)).withVertexBinding(0, ColorHelper.g).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray20)).withFragmentShader(BozeHelper.a(objectArray21)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = "pipeline/standard/hsba_2d_lines";
        objectArray22[0] = l2;
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = "shaders/standard/position_color.vert";
        objectArray23[0] = l2;
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = "shaders/standard/position_hsba.frag";
        objectArray24[0] = l2;
        h = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray22)).withVertexBinding(0, ColorHelper.g).withPrimitiveTopology(PrimitiveTopology.DEBUG_LINES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray23)).withFragmentShader(BozeHelper.a(objectArray24)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = "pipeline/standard/gradient_2d";
        objectArray25[0] = l2;
        Object[] objectArray26 = new Object[2];
        objectArray26[1] = "shaders/standard/position_gradient.vert";
        objectArray26[0] = l2;
        Object[] objectArray27 = new Object[2];
        objectArray27[1] = "shaders/standard/position_gradient.frag";
        objectArray27[0] = l2;
        i = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray25)).withVertexBinding(0, ColorHelper.g).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray26)).withFragmentShader(BozeHelper.a(objectArray27)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray28 = new Object[2];
        objectArray28[1] = "pipeline/standard/position_texture_2d";
        objectArray28[0] = l2;
        Object[] objectArray29 = new Object[2];
        objectArray29[1] = "shaders/standard/position_texture_color.vert";
        objectArray29[0] = l2;
        Object[] objectArray30 = new Object[2];
        objectArray30[1] = "shaders/standard/position_texture_color.frag";
        objectArray30[0] = l2;
        j = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray28)).withVertexBinding(0, ColorHelper.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray29)).withFragmentShader(BozeHelper.a(objectArray30)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray31 = new Object[2];
        objectArray31[1] = "pipeline/standard/hsba_2d_lines";
        objectArray31[0] = l2;
        Object[] objectArray32 = new Object[2];
        objectArray32[1] = "shaders/standard/position_gradient.vert";
        objectArray32[0] = l2;
        Object[] objectArray33 = new Object[2];
        objectArray33[1] = "shaders/standard/position_gradient.frag";
        objectArray33[0] = l2;
        k = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray31)).withVertexBinding(0, ColorHelper.g).withPrimitiveTopology(PrimitiveTopology.DEBUG_LINES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray32)).withFragmentShader(BozeHelper.a(objectArray33)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray34 = new Object[2];
        objectArray34[1] = "pipeline/standard/rgba_2d_circle";
        objectArray34[0] = l2;
        Object[] objectArray35 = new Object[2];
        objectArray35[1] = "shaders/standard/position_rgba_circle.vert";
        objectArray35[0] = l2;
        Object[] objectArray36 = new Object[2];
        objectArray36[1] = "shaders/standard/position_rgba_circle.frag";
        objectArray36[0] = l2;
        EspPipelineHelper.l = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray34)).withVertexBinding(0, ColorHelper.i).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray35)).withFragmentShader(BozeHelper.a(objectArray36)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray37 = new Object[2];
        objectArray37[1] = "pipeline/standard/hsba_2d_circle";
        objectArray37[0] = l2;
        Object[] objectArray38 = new Object[2];
        objectArray38[1] = "shaders/standard/position_hsba_circle.vert";
        objectArray38[0] = l2;
        Object[] objectArray39 = new Object[2];
        objectArray39[1] = "shaders/standard/position_hsba_circle.frag";
        objectArray39[0] = l2;
        m = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray37)).withVertexBinding(0, ColorHelper.i).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray38)).withFragmentShader(BozeHelper.a(objectArray39)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray40 = new Object[2];
        objectArray40[1] = "pipeline/standard/gradient_2d_circle";
        objectArray40[0] = l2;
        Object[] objectArray41 = new Object[2];
        objectArray41[1] = "shaders/standard/position_gradient_circle.vert";
        objectArray41[0] = l2;
        Object[] objectArray42 = new Object[2];
        objectArray42[1] = "shaders/standard/position_gradient_circle.frag";
        objectArray42[0] = l2;
        n = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray40)).withVertexBinding(0, ColorHelper.i).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray41)).withFragmentShader(BozeHelper.a(objectArray42)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray43 = new Object[2];
        objectArray43[1] = "pipeline/standard/text_color_2d";
        objectArray43[0] = l2;
        Object[] objectArray44 = new Object[2];
        objectArray44[1] = "shaders/standard/text.vert";
        objectArray44[0] = l2;
        Object[] objectArray45 = new Object[2];
        objectArray45[1] = "shaders/standard/text_color.frag";
        objectArray45[0] = l2;
        o = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray43)).withVertexBinding(0, ColorHelper.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray44)).withFragmentShader(BozeHelper.a(objectArray45)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray46 = new Object[2];
        objectArray46[1] = "pipeline/standard/text_gradient_2d";
        objectArray46[0] = l2;
        Object[] objectArray47 = new Object[2];
        objectArray47[1] = "shaders/standard/text_gradient.vert";
        objectArray47[0] = l2;
        Object[] objectArray48 = new Object[2];
        objectArray48[1] = "shaders/standard/text_gradient.frag";
        objectArray48[0] = l2;
        p = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray46)).withVertexBinding(0, ColorHelper.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_FontTexture").withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray47)).withFragmentShader(BozeHelper.a(objectArray48)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray49 = new Object[2];
        objectArray49[1] = "pipeline/standard/text_vanilla_2d";
        objectArray49[0] = l2;
        Object[] objectArray50 = new Object[2];
        objectArray50[1] = "shaders/standard/text_vanilla.vert";
        objectArray50[0] = l2;
        Object[] objectArray51 = new Object[2];
        objectArray51[1] = "shaders/standard/text_vanilla.frag";
        objectArray51[0] = l2;
        q = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray49)).withVertexBinding(0, ColorHelper.h).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("TransformUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray50)).withFragmentShader(BozeHelper.a(objectArray51)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(true).build();
        Object[] objectArray52 = new Object[2];
        objectArray52[1] = "pipeline/framebuffer/esp_color";
        objectArray52[0] = l2;
        Object[] objectArray53 = new Object[2];
        objectArray53[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray53[0] = l2;
        Object[] objectArray54 = new Object[2];
        objectArray54[1] = "shaders/framebuffer/esp_color.frag";
        objectArray54[0] = l2;
        r = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray52)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("EspUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray53)).withFragmentShader(BozeHelper.a(objectArray54)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray55 = new Object[2];
        objectArray55[1] = "pipeline/framebuffer/esp_gradient";
        objectArray55[0] = l2;
        Object[] objectArray56 = new Object[2];
        objectArray56[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray56[0] = l2;
        Object[] objectArray57 = new Object[2];
        objectArray57[1] = "shaders/framebuffer/esp_gradient.frag";
        objectArray57[0] = l2;
        s = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray55)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("EspUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray56)).withFragmentShader(BozeHelper.a(objectArray57)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray58 = new Object[2];
        objectArray58[1] = "pipeline/framebuffer/esp_image";
        objectArray58[0] = l2;
        Object[] objectArray59 = new Object[2];
        objectArray59[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray59[0] = l2;
        Object[] objectArray60 = new Object[2];
        objectArray60[1] = "shaders/framebuffer/esp_image.frag";
        objectArray60[0] = l2;
        t = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray58)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Image").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("EspImageUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray59)).withFragmentShader(BozeHelper.a(objectArray60)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray61 = new Object[2];
        objectArray61[1] = "pipeline/framebuffer/sky_color";
        objectArray61[0] = l2;
        Object[] objectArray62 = new Object[2];
        objectArray62[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray62[0] = l2;
        Object[] objectArray63 = new Object[2];
        objectArray63[1] = "shaders/framebuffer/sky_color.frag";
        objectArray63[0] = l2;
        u = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray61)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("SkyUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray62)).withFragmentShader(BozeHelper.a(objectArray63)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray64 = new Object[2];
        objectArray64[1] = "pipeline/framebuffer/sky_gradient";
        objectArray64[0] = l2;
        Object[] objectArray65 = new Object[2];
        objectArray65[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray65[0] = l2;
        Object[] objectArray66 = new Object[2];
        objectArray66[1] = "shaders/framebuffer/sky_gradient.frag";
        objectArray66[0] = l2;
        v = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray64)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("SkyUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray65)).withFragmentShader(BozeHelper.a(objectArray66)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray67 = new Object[2];
        objectArray67[1] = "pipeline/framebuffer/esp_glint";
        objectArray67[0] = l2;
        Object[] objectArray68 = new Object[2];
        objectArray68[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray68[0] = l2;
        Object[] objectArray69 = new Object[2];
        objectArray69[1] = "shaders/framebuffer/esp_glint.frag";
        objectArray69[0] = l2;
        w = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray67)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Mask").withSampler("u_GlintTexture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GlintUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray68)).withFragmentShader(BozeHelper.a(objectArray69)).withColorTargetState(new ColorTargetState(BlendFunction.GLINT)).withCull(false).build();
        Object[] objectArray70 = new Object[2];
        objectArray70[1] = "pipeline/framebuffer/gui_color";
        objectArray70[0] = l2;
        Object[] objectArray71 = new Object[2];
        objectArray71[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray71[0] = l2;
        Object[] objectArray72 = new Object[2];
        objectArray72[1] = "shaders/framebuffer/gui_color.frag";
        objectArray72[0] = l2;
        x = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray70)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray71)).withFragmentShader(BozeHelper.a(objectArray72)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray73 = new Object[2];
        objectArray73[1] = "pipeline/framebuffer/gui_gradient";
        objectArray73[0] = l2;
        Object[] objectArray74 = new Object[2];
        objectArray74[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray74[0] = l2;
        Object[] objectArray75 = new Object[2];
        objectArray75[1] = "shaders/framebuffer/gui_gradient.frag";
        objectArray75[0] = l2;
        y = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray73)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray74)).withFragmentShader(BozeHelper.a(objectArray75)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray76 = new Object[2];
        objectArray76[1] = "pipeline/framebuffer/gui_color_filled";
        objectArray76[0] = l2;
        Object[] objectArray77 = new Object[2];
        objectArray77[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray77[0] = l2;
        Object[] objectArray78 = new Object[2];
        objectArray78[1] = "shaders/framebuffer/gui_color_filled.frag";
        objectArray78[0] = l2;
        z = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray76)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray77)).withFragmentShader(BozeHelper.a(objectArray78)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray79 = new Object[2];
        objectArray79[1] = "pipeline/framebuffer/gui_gradient_filled";
        objectArray79[0] = l2;
        Object[] objectArray80 = new Object[2];
        objectArray80[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray80[0] = l2;
        Object[] objectArray81 = new Object[2];
        objectArray81[1] = "shaders/framebuffer/gui_gradient_filled.frag";
        objectArray81[0] = l2;
        A = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray79)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("GuiUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray80)).withFragmentShader(BozeHelper.a(objectArray81)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray82 = new Object[2];
        objectArray82[1] = "pipeline/framebuffer/text_gradient";
        objectArray82[0] = l2;
        Object[] objectArray83 = new Object[2];
        objectArray83[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray83[0] = l2;
        Object[] objectArray84 = new Object[2];
        objectArray84[1] = "shaders/framebuffer/text_gradient.frag";
        objectArray84[0] = l2;
        B = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray82)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Gradient").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray83)).withFragmentShader(BozeHelper.a(objectArray84)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withCull(false).build();
        Object[] objectArray85 = new Object[2];
        objectArray85[1] = "pipeline/framebuffer/downsample";
        objectArray85[0] = l2;
        Object[] objectArray86 = new Object[2];
        objectArray86[1] = "shaders/framebuffer/framebuffer_nooffset.vert";
        objectArray86[0] = l2;
        Object[] objectArray87 = new Object[2];
        objectArray87[1] = "shaders/framebuffer/downsample.frag";
        objectArray87[0] = l2;
        C = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray85)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("DualFilterUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray86)).withFragmentShader(BozeHelper.a(objectArray87)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray88 = new Object[2];
        objectArray88[1] = "pipeline/framebuffer/upsample";
        objectArray88[0] = l2;
        Object[] objectArray89 = new Object[2];
        objectArray89[1] = "shaders/framebuffer/framebuffer_nooffset.vert";
        objectArray89[0] = l2;
        Object[] objectArray90 = new Object[2];
        objectArray90[1] = "shaders/framebuffer/upsample.frag";
        objectArray90[0] = l2;
        D = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray88)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("DualFilterUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray89)).withFragmentShader(BozeHelper.a(objectArray90)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray91 = new Object[2];
        objectArray91[1] = "pipeline/framebuffer/blit";
        objectArray91[0] = l2;
        Object[] objectArray92 = new Object[2];
        objectArray92[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray92[0] = l2;
        Object[] objectArray93 = new Object[2];
        objectArray93[1] = "shaders/framebuffer/blit.frag";
        objectArray93[0] = l2;
        E = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray91)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray92)).withFragmentShader(BozeHelper.a(objectArray93)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray94 = new Object[2];
        objectArray94[1] = "pipeline/framebuffer/blit_mask";
        objectArray94[0] = l2;
        Object[] objectArray95 = new Object[2];
        objectArray95[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray95[0] = l2;
        Object[] objectArray96 = new Object[2];
        objectArray96[1] = "shaders/framebuffer/blit_mask.frag";
        objectArray96[0] = l2;
        F = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray94)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray95)).withFragmentShader(BozeHelper.a(objectArray96)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray97 = new Object[2];
        objectArray97[1] = "pipeline/framebuffer/blit_mask_inverse";
        objectArray97[0] = l2;
        Object[] objectArray98 = new Object[2];
        objectArray98[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray98[0] = l2;
        Object[] objectArray99 = new Object[2];
        objectArray99[1] = "shaders/framebuffer/blit_mask_inverse.frag";
        objectArray99[0] = l2;
        G = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray97)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray98)).withFragmentShader(BozeHelper.a(objectArray99)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray100 = new Object[2];
        objectArray100[1] = "pipeline/framebuffer/blit_mask_soft_inverse";
        objectArray100[0] = l2;
        Object[] objectArray101 = new Object[2];
        objectArray101[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray101[0] = l2;
        Object[] objectArray102 = new Object[2];
        objectArray102[1] = "shaders/framebuffer/blit_mask_soft_inverse.frag";
        objectArray102[0] = l2;
        H = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray100)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray101)).withFragmentShader(BozeHelper.a(objectArray102)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray103 = new Object[2];
        objectArray103[1] = "pipeline/framebuffer/blit_depth_masked";
        objectArray103[0] = l2;
        Object[] objectArray104 = new Object[2];
        objectArray104[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray104[0] = l2;
        Object[] objectArray105 = new Object[2];
        objectArray105[1] = "shaders/framebuffer/blit_depth_masked.frag";
        objectArray105[0] = l2;
        I = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray103)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Depth").withSampler("u_WorldDepth").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray104)).withFragmentShader(BozeHelper.a(objectArray105)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)).withCull(false).build();
        Object[] objectArray106 = new Object[2];
        objectArray106[1] = "pipeline/framebuffer/blit_copy_premultiplied";
        objectArray106[0] = l2;
        Object[] objectArray107 = new Object[2];
        objectArray107[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray107[0] = l2;
        Object[] objectArray108 = new Object[2];
        objectArray108[1] = "shaders/framebuffer/blit_copy.frag";
        objectArray108[0] = l2;
        J = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray106)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray107)).withFragmentShader(BozeHelper.a(objectArray108)).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)).withCull(false).build();
        Object[] objectArray109 = new Object[2];
        objectArray109[1] = "pipeline/framebuffer/blit_bloom";
        objectArray109[0] = l2;
        Object[] objectArray110 = new Object[2];
        objectArray110[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray110[0] = l2;
        Object[] objectArray111 = new Object[2];
        objectArray111[1] = "shaders/framebuffer/blit_bloom.frag";
        objectArray111[0] = l2;
        K = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray109)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("BloomUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray110)).withFragmentShader(BozeHelper.a(objectArray111)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray112 = new Object[2];
        objectArray112[1] = "pipeline/framebuffer/blit_bloom_keep";
        objectArray112[0] = l2;
        Object[] objectArray113 = new Object[2];
        objectArray113[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray113[0] = l2;
        Object[] objectArray114 = new Object[2];
        objectArray114[1] = "shaders/framebuffer/blit_bloom_keep.frag";
        objectArray114[0] = l2;
        L = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray112)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Mask").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("BloomUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray113)).withFragmentShader(BozeHelper.a(objectArray114)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
        Object[] objectArray115 = new Object[2];
        objectArray115[1] = "pipeline/framebuffer/motion_blur";
        objectArray115[0] = l2;
        Object[] objectArray116 = new Object[2];
        objectArray116[1] = "shaders/framebuffer/framebuffer.vert";
        objectArray116[0] = l2;
        Object[] objectArray117 = new Object[2];
        objectArray117[1] = "shaders/framebuffer/motion_blur.frag";
        objectArray117[0] = l2;
        M = new RenderPipeline.Builder().withLocation(BozeHelper.a(objectArray115)).withVertexBinding(0, ColorHelper.f).withPrimitiveTopology(PrimitiveTopology.TRIANGLES).withBindGroupLayout(BindGroupLayout.builder().withSampler("u_Texture").withSampler("u_Previous").withUniform("SizeUBO", UniformType.UNIFORM_BUFFER).withUniform("MotionBlurUBO", UniformType.UNIFORM_BUFFER).build()).withVertexShader(BozeHelper.a(objectArray116)).withFragmentShader(BozeHelper.a(objectArray117)).withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE)).withCull(false).build();
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

