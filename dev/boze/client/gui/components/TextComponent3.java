/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.DynamicUniformImpl7;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextComponent3
implements MinecraftAccessor {
    private static RenderTarget a;
    private static UMaskRenderHelper b;
    private static int c;
    private static boolean d;
    private static final long e;
    private static final Map h;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        int n;
        block5: {
            long l;
            long l2;
            int n2;
            block6: {
                n2 = (Integer)objectArray[0];
                long l3 = (Long)objectArray[1];
                long l4 = l3 = e ^ l3;
                l2 = l4 ^ 0x28601203E8EAL;
                l = l4 ^ 0x7B5289CE71CCL;
                CallSite callSite = ZkmStringPool.a("r", (long)913870415873612710L, (long)l3);
                
                n = n2;
                if (callSite == null) break block5;
            
                {
                    if (n > 0) break block6;
                }
                d = false;
                return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            TextComponent3.c(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n2;
            objectArray3[0] = l2;
            TextComponent3.d(objectArray3);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Nametag Bloom Capture Clear", a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), a.getDepthTextureView(), OptionalDouble.of(0.0)).close();
            n = 1;
        }
        d = n;
    }

    public static boolean a(Object[] objectArray) {
        return d;
    }

    public static RenderTarget a(Object[] objectArray) {
        return a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        block24: {
            block22: {
                block23: {
                    block21: {
                        block20: {
                            var1_1 = (Long)var0[0];
                            v0 = var1_1 = TextComponent3.e ^ var1_1;
                            var3_2 = v0 ^ 18303449499358L;
                            var5_3 = v0 ^ 102923175409375L;
                            var7_4 = v0 ^ 55021145558742L;
                            var9_5 = v0 ^ 87753609545807L;
                            var11_6 = v0 ^ 3240243877180L;
                            var13_7 = v0 ^ 58953515874113L;
                            var15_8 = v0 ^ 46250346464267L;
                            var17_9 = ZkmStringPool.a("r", (long)2623792957830706017L, (long)var1_1);
                            
                            v1 /* !! */  = TextComponent3.d;
                            if (var17_9 == null) break block20;
                            if (v1 /* !! */  == 0) {
                                return;
                            }
                        
                            TextComponent3.d = false;
                            v1 /* !! */  = (int)ZkmStringPool.a("r", (Object)new Object[0], (long)2764239248050519240L, (long)var1_1);
                        }
                        var18_10 = v1 /* !! */ ;
                        
                        if (var18_10 <= 0) return;
                    
                        {
                            if (TextComponent3.a == null) return;
                            if (TextComponent3.b != null) break block21;
                            return;
                        }
                    }
                    var19_11 = ZkmStringPool.a("r", (Object)new Object[0], (long)2659592848457100062L, (long)var1_1);
                    var20_12 = ZkmStringPool.a("r", (Object)new Object[0], (long)2715828724641529370L, (long)var1_1);
                    v6 = new Object[1];
                    v6[0] = var9_5;
                    var21_13 = TextComponent3.b.a(v6);
                    RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$flush$0(), ()Ljava/lang/String;)(), var21_13, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
                    var22_14 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent3.l.getWindow().getWidth(), TextComponent3.l.getWindow().getHeight()));
                    
                    v7 = new Object[5];
                    v7[4] = ClientHelper5.a;
                    v7[3] = EspPipelineHelper.J;
                    v7[2] = null;
                    v7[1] = var11_6;
                    v7[0] = var21_13;
                    v8 = new Object[4];
                    v8[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                    v8[2] = var13_7;
                    v8[1] = TextComponent3.a.getColorTextureView();
                    v8[0] = "u_Texture";
                    v9 = new Object[2];
                    v9[1] = var22_14;
                    v9[0] = "SizeUBO";
                    v10 = new Object[1];
                    v10[0] = var5_3;
                    ClientComponent77.c(v7).f(v8).e(v9).a(v10);
                    if (var17_9 == null) break block22;
                    if (var19_11 == KeepAddMode.Off) break block23;
                
                    var22_14 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent3.l.getWindow().getWidth(), TextComponent3.l.getWindow().getHeight()));
                    v12 = new Object[4];
                    v12[3] = var15_8;
                    v12[2] = ClientHelper5.a;
                    v12[1] = EspPipelineHelper.J;
                    v12[0] = TextComponent3.l.gameRenderer.mainRenderTarget();
                    v13 = new Object[4];
                    v13[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                    v13[2] = var13_7;
                    v13[1] = TextComponent3.a.getColorTextureView();
                    v13[0] = "u_Texture";
                    v14 = new Object[2];
                    v14[1] = var22_14;
                    v14[0] = "SizeUBO";
                    v15 = new Object[1];
                    v15[0] = var5_3;
                    ClientComponent77.d(v12).f(v13).e(v14).a(v15);
                }
                v16 = new Object[4];
                v16[3] = var3_2;
                v16[2] = false;
                v16[1] = Float.valueOf(1.0f);
                v16[0] = var18_10;
                TextComponent3.b.a(v16);
                v17 = new Object[1];
                v17[0] = var7_4;
                TextComponent3.b.d(v17);
            }
            v18 = new Object[1];
            v18[0] = var9_5;
            var23_15 = TextComponent3.b.a(v18);
            var22_14 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent3.l.getWindow().getWidth(), TextComponent3.l.getWindow().getHeight()));
            var24_16 = UMaskRenderHelper.k.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl7((float)var20_12));
            
            if (var17_9 == null) break block24;
        
            {
                if (var19_11 != KeepAddMode.Keep) ** GOTO lbl157
            }
            v21 = new Object[4];
            v21[3] = var15_8;
            v21[2] = ClientHelper5.a;
            v21[1] = EspPipelineHelper.L;
            v21[0] = TextComponent3.l.gameRenderer.mainRenderTarget();
            v22 = new Object[4];
            v22[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v22[2] = var13_7;
            v22[1] = var23_15;
            v22[0] = "u_Texture";
            v23 = new Object[4];
            v23[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            v23[2] = var13_7;
            v23[1] = TextComponent3.a.getColorTextureView();
            v23[0] = "u_Mask";
            v24 = new Object[2];
            v24[1] = var22_14;
            v24[0] = "SizeUBO";
            v25 = new Object[2];
            v25[1] = var24_16;
            v25[0] = "BloomUBO";
            v26 = new Object[1];
            v26[0] = var5_3;
            ClientComponent77.d(v21).f(v22).f(v23).e(v24).e(v25).a(v26);
        }
        
        if (var17_9 != null) return;
lbl157:
        // 2 sources

        v27 = new Object[4];
        v27[3] = var15_8;
        v27[2] = ClientHelper5.a;
        v27[1] = EspPipelineHelper.K;
        v27[0] = TextComponent3.l.gameRenderer.mainRenderTarget();
        v28 = new Object[4];
        v28[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        v28[2] = var13_7;
        v28[1] = var23_15;
        v28[0] = "u_Texture";
        v29 = new Object[2];
        v29[1] = var22_14;
        v29[0] = "SizeUBO";
        v30 = new Object[2];
        v30[1] = var24_16;
        v30[0] = "BloomUBO";
        v31 = new Object[1];
        v31[0] = var5_3;
        ClientComponent77.d(v27).f(v28).e(v29).e(v30).a(v31);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void c(Object[] objectArray) {
        block24: {
            int n;
            int n2;
            block23: {
                RenderTarget renderTarget;
                block22: {
                    CallSite callSite;
                    long l;
                    block20: {
                        block21: {
                            l = (Long)objectArray[0];
                            l = e ^ l;
                            n2 = TextComponent3.l.getWindow().getWidth();
                            n = TextComponent3.l.getWindow().getHeight();
                            callSite = ZkmStringPool.a("r", (long)1394871011300836435L, (long)l);
                            
                            renderTarget = a;
                            if (callSite == null) break block20;
                        
                            {
                                if (renderTarget == null) break block21;
                                if (TextComponent3.a.width != n2) break block21;
                            }
                            if (TextComponent3.a.height == n) break block24;
                        }
                        renderTarget = a;
                    }
                    
                    if (callSite == null) break block22;
                    if (renderTarget == null) break block23;
                
                    renderTarget = a;
                }
                renderTarget.destroyBuffers();
            }
            a = new TextureTarget("Boze Nametag Bloom Capture", n2, n, true, GpuFormat.RGBA8_UNORM);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] objectArray) {
        long l;
        int n;
        block15: {
            int n2;
            long l2 = (Long)objectArray[0];
            n = (Integer)objectArray[1];
            long l3 = l2 = e ^ l2;
            l = l3 ^ 0x70F5AED1D772L;
            long l4 = l3 ^ 0x249C9E66D8F5L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8467399544481637003L, (long)l2);
            
            n2 = n;
        
            {
                if (n2 == c) return;
            }
            c = n;
            
            if (n <= 0) return;
        
            {
                if (b != null) break block15;
            }
            b = new UMaskRenderHelper(n, 1.0f, l4, false);
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n;
        b.j(objectArray2);
    }

    public static void e(Object[] objectArray) {
        block7: {
            UMaskRenderHelper uMaskRenderHelper;
            long l;
            int n;
            int n2;
            block6: {
                CallSite callSite;
                long l2;
                block5: {
                    RenderTarget renderTarget;
                    block4: {
                        n2 = (Integer)objectArray[0];
                        l2 = (Long)objectArray[1];
                        n = (Integer)objectArray[2];
                        l = (l2 = e ^ l2) ^ 0x7B37176B91BAL;
                        callSite = ZkmStringPool.a("r", (long)-1872145083711655668L, (long)l2);
                        
                        renderTarget = a;
                        if (callSite == null) break block4;
                        if (renderTarget == null) break block5;
                    
                        renderTarget = a;
                    }
                    renderTarget.resize(n2, n);
                }
                
                uMaskRenderHelper = b;
                if (callSite == null) break block6;
                if (uMaskRenderHelper == null) break block7;
            
                uMaskRenderHelper = b;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l;
            objectArray2[1] = n;
            objectArray2[0] = n2;
            uMaskRenderHelper.i(objectArray2);
        }
    }

    private static /* synthetic */ String lambda$flush$0() {
        return "Boze Nametag Bloom Input Clear";
    }

    static {
        e = 88874906775097L;
        h = new HashMap(13);
        a = null;
        b = null;
        c = 0;
        d = false;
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

