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
import java.util.function.Supplier;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AddonComponent1
implements MinecraftAccessor {
    private static RenderTarget a;
    private static UMaskRenderHelper b;
    private static int c;
    private static boolean d;
    private static int e;
    private static float f;
    private static KeepAddMode g;
    private static final long h;
    private static final Map k;

    /*
     * Exception decompiling
     */
    public static void a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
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
        block21: {
            var1_1 = (Long)var0[0];
            v0 = var1_1 = AddonComponent1.h ^ var1_1;
            var3_2 = v0 ^ 12681035485792L;
            var5_3 = v0 ^ 77750606602849L;
            var7_4 = v0 ^ 45249792612968L;
            var9_5 = v0 ^ 93332470439153L;
            var11_6 = v0 ^ 28447708758402L;
            var13_7 = v0 ^ 51347363308543L;
            var15_8 = v0 ^ 54139899760821L;
            var17_9 = ZkmStringPool.a("r", (long)-5703933283513063457L, (long)var1_1);
            
            if (!AddonComponent1.d) {
                return;
            }
        
            AddonComponent1.d = false;
            
            if (AddonComponent1.e <= 0) return;
        
            {
                if (AddonComponent1.a == null) return;
                ** if (AddonComponent1.b != null) goto lbl34
            }
lbl33:
            // 1 sources

            return;
lbl34:
            // 1 sources

            v5 = new Object[1];
            v5[0] = var9_5;
            var18_10 = AddonComponent1.b.a(v5);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$flush$0(), ()Ljava/lang/String;)(), var18_10, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            var19_11 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(AddonComponent1.l.getWindow().getWidth(), AddonComponent1.l.getWindow().getHeight()));
            
            v6 = new Object[5];
            v6[4] = ClientHelper5.a;
            v6[3] = EspPipelineHelper.J;
            v6[2] = null;
            v6[1] = var11_6;
            v6[0] = var18_10;
            v7 = new Object[4];
            v7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v7[2] = var13_7;
            v7[1] = AddonComponent1.a.getColorTextureView();
            v7[0] = "u_Texture";
            v8 = new Object[2];
            v8[1] = var19_11;
            v8[0] = "SizeUBO";
            v9 = new Object[1];
            v9[0] = var5_3;
            ClientComponent77.c(v6).f(v7).e(v8).a(v9);
            if (AddonComponent1.g == KeepAddMode.Off) break block21;
        
            var19_11 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(AddonComponent1.l.getWindow().getWidth(), AddonComponent1.l.getWindow().getHeight()));
            v11 = new Object[4];
            v11[3] = var15_8;
            v11[2] = ClientHelper5.a;
            v11[1] = EspPipelineHelper.J;
            v11[0] = AddonComponent1.l.gameRenderer.mainRenderTarget();
            v12 = new Object[4];
            v12[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v12[2] = var13_7;
            v12[1] = AddonComponent1.a.getColorTextureView();
            v12[0] = "u_Texture";
            v13 = new Object[2];
            v13[1] = var19_11;
            v13[0] = "SizeUBO";
            v14 = new Object[1];
            v14[0] = var5_3;
            ClientComponent77.d(v11).f(v12).e(v13).a(v14);
        }
        v15 = new Object[4];
        v15[3] = var3_2;
        v15[2] = false;
        v15[1] = Float.valueOf(1.0f);
        v15[0] = AddonComponent1.e;
        AddonComponent1.b.a(v15);
        v16 = new Object[1];
        v16[0] = var7_4;
        AddonComponent1.b.d(v16);
        v17 = new Object[1];
        v17[0] = var9_5;
        var20_12 = AddonComponent1.b.a(v17);
        var19_11 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(AddonComponent1.l.getWindow().getWidth(), AddonComponent1.l.getWindow().getHeight()));
        var21_13 = UMaskRenderHelper.k.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl7(AddonComponent1.f));
        
        
        if (AddonComponent1.g == KeepAddMode.Keep) {
        }
        ** GOTO lbl147
    
        v19 = new Object[4];
        v19[3] = var15_8;
        v19[2] = ClientHelper5.a;
        v19[1] = EspPipelineHelper.L;
        v19[0] = AddonComponent1.l.gameRenderer.mainRenderTarget();
        v20 = new Object[4];
        v20[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        v20[2] = var13_7;
        v20[1] = var20_12;
        v20[0] = "u_Texture";
        v21 = new Object[4];
        v21[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        v21[2] = var13_7;
        v21[1] = AddonComponent1.a.getColorTextureView();
        v21[0] = "u_Mask";
        v22 = new Object[2];
        v22[1] = var19_11;
        v22[0] = "SizeUBO";
        v23 = new Object[2];
        v23[1] = var21_13;
        v23[0] = "BloomUBO";
        v24 = new Object[1];
        v24[0] = var5_3;
        ClientComponent77.d(v19).f(v20).f(v21).e(v22).e(v23).a(v24);
    
        
        return;
lbl147:
        // 1 sources

        v26 = new Object[4];
        v26[3] = var15_8;
        v26[2] = ClientHelper5.a;
        v26[1] = EspPipelineHelper.K;
        v26[0] = AddonComponent1.l.gameRenderer.mainRenderTarget();
        v27 = new Object[4];
        v27[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        v27[2] = var13_7;
        v27[1] = var20_12;
        v27[0] = "u_Texture";
        v28 = new Object[2];
        v28[1] = var19_11;
        v28[0] = "SizeUBO";
        v29 = new Object[2];
        v29[1] = var21_13;
        v29[0] = "BloomUBO";
        v30 = new Object[1];
        v30[0] = var5_3;
        ClientComponent77.d(v26).f(v27).e(v28).e(v29).a(v30);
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
                            l = h ^ l;
                            n2 = AddonComponent1.l.getWindow().getWidth();
                            n = AddonComponent1.l.getWindow().getHeight();
                            callSite = ZkmStringPool.a("r", (long)-6839031194414598626L, (long)l);
                            
                            renderTarget = a;
                            if (callSite == null) break block20;
                        
                            {
                                if (renderTarget == null) break block21;
                                if (AddonComponent1.a.width != n2) break block21;
                            }
                            if (AddonComponent1.a.height == n) break block24;
                        }
                        renderTarget = a;
                    }
                    
                    if (callSite == null) break block22;
                    if (renderTarget == null) break block23;
                
                    renderTarget = a;
                }
                renderTarget.destroyBuffers();
            }
            a = new TextureTarget("Boze Addon Text Bloom Capture", n2, n, false, GpuFormat.RGBA8_UNORM);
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
            long l3 = l2 = h ^ l2;
            l = l3 ^ 0x7FAFE4D4E6D4L;
            long l4 = l3 ^ 0x2BC6D463E953L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4910102666746843949L, (long)l2);
            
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
                        n = (Integer)objectArray[1];
                        l2 = (Long)objectArray[2];
                        l = (l2 = h ^ l2) ^ 0x7EF729888024L;
                        callSite = ZkmStringPool.a("r", (long)-604951060913823598L, (long)l2);
                        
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
        return "Boze Addon Text Bloom Input Clear";
    }

    private static /* synthetic */ String lambda$begin$0() {
        return "Boze Addon Text Bloom Capture Clear";
    }

    static {
        h = 46851064221150L;
        k = new HashMap(13);
        a = null;
        b = null;
        c = 0;
        d = false;
        e = 0;
        f = 1.0f;
        g = KeepAddMode.Keep;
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

