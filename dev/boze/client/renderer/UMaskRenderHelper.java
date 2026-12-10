/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.buffers.Std140SizeCalculator
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.AddressMode
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.DynamicUniformStorage
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.OffonMode;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.DynamicUniformImpl8;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniformStorage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class UMaskRenderHelper {
    private final Minecraft a;
    private GpuTextureView[] b;
    private int c;
    private float d;
    private boolean e;
    private OffonMode f;
    private GpuTextureView g;
    private static final int h;
    public static final DynamicUniformStorage i;
    private static final int j;
    public static final DynamicUniformStorage k;
    private static final long l;
    private static final Map o;

    public UMaskRenderHelper(int n, float f, long l, boolean bl) {
        long l2 = (l = UMaskRenderHelper.l ^ l) ^ 0x3FEE02B4CD81L;
        this.a = Minecraft.getInstance();
        this.b = null;
        this.c = 0;
        this.d = 1.0f;
        this.e = false;
        this.f = OffonMode.OFF;
        this.g = null;
        this.c = n;
        this.d = f;
        this.e = bl;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.h(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block26: {
            block25: {
                block24: {
                    var2_2 = (Integer)var1_1[0];
                    var6_3 = ((Float)var1_1[1]).floatValue();
                    var5_4 = (Boolean)var1_1[2];
                    var3_5 = (Long)var1_1[3];
                    var7_6 = (var3_5 = UMaskRenderHelper.l ^ var3_5) ^ 104341167717822L;
                    var9_7 = ZkmStringPool.a("r", (long)3857121085522577867L, (long)var3_5);
                    
                    v0 = this.c;
                    if (var9_7 == false) break block24;
                
                    {
                        if (v0 != var2_2) ** GOTO lbl-1000
                        cfr_temp_0 = this.d - var6_3;
                        if ((cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1)) != false) ** GOTO lbl-1000
                    }
                    if (this.e != var5_4) lbl-1000:
                    // 3 sources

                    {
                        v0 = 1;
                    } else {
                        v0 = 0;
                    }
                }
                var10_8 = v0;
                
                this.c = var2_2;
                this.d = var6_3;
                v7 = this;
                if (var9_7 == false) break block25;
            
                {
                    v7.e = var5_4;
                    if (var10_8 == 0) break block26;
                }
                v7 = this;
            }
            v10 = new Object[1];
            v10[0] = var7_6;
            v7.h(v10);
        }
    }

    public void b(Object[] objectArray) {
        OffonMode offonMode = (OffonMode)((Object)objectArray[0]);
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[1];
        this.f = offonMode;
        this.g = gpuTextureView;
    }

    /*
     * Exception decompiling
     */
    public void c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 8[SWITCH]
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

    public void d(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        long l2;
        block11: {
            block9: {
                int n2;
                block10: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = UMaskRenderHelper.l ^ l2) ^ 0x3ABA1D011AAAL;
                    callSite = ZkmStringPool.a("r", (long)4435796731005960643L, (long)l2);
                    
                    n2 = this.c;
                    if (callSite == false) break block9;
                    if (n2 != 0) break block10;
                
                    return;
                }
                n2 = n = 0;
            }
            while (n < this.c) {
                
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = EspPipelineHelper.C;
                objectArray2[2] = l;
                objectArray2[1] = this.b[n];
                objectArray2[0] = this.b[n + 1];
                this.e(objectArray2);
                ++n;
                if (callSite != false) {
                    continue;
                }
                break block11;
            
            }
            n = this.c;
        }
        
        while (n >= 1) {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = EspPipelineHelper.D;
            objectArray3[2] = l;
            objectArray3[1] = this.b[n];
            objectArray3[0] = this.b[n - 1];
            this.e(objectArray3);
            --n;
            if (callSite != false) continue;
            break;
        }
    
    }

    private void e(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[1];
        long l = (Long)objectArray[2];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[3];
        long l2 = l = UMaskRenderHelper.l ^ l;
        long l3 = l2 ^ 0x552B2D9822A3L;
        long l4 = l2 ^ 0xA42EB42C140L;
        long l5 = l2 ^ 0x3D2EA988233DL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = ClientHelper5.a;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = null;
        objectArray2[1] = l4;
        objectArray2[0] = gpuTextureView;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = i.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl8(this.d));
        objectArray3[0] = "DualFilterUBO";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(gpuTextureView.getWidth(0), gpuTextureView.getHeight(0)));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = RenderSystem.getSamplerCache().getSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
        objectArray5[2] = l5;
        objectArray5[1] = gpuTextureView2;
        objectArray5[0] = "u_Texture";
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        ClientComponent77.c(objectArray2).e(objectArray3).e(objectArray4).f(objectArray5).g(new Object[]{IntState5.c}).a(objectArray6);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = UMaskRenderHelper.l ^ l;
        if (this.b != null) {
            for (GpuTextureView gpuTextureView : this.b) {
                
                if (gpuTextureView == null) continue;
                gpuTextureView.close();
            
            }
            this.b = null;
        }
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = UMaskRenderHelper.l ^ l) ^ 0x713E70412102L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.f(objectArray2);
        this.b = new GpuTextureView[n];
        for (int i = 0; i < this.b.length; ++i) {
            double d = 1.0 / Math.pow(2.0, i);
            int n2 = (int)((double)this.a.getWindow().getWidth() * d);
            int n3 = (int)((double)this.a.getWindow().getHeight() * d);
            this.b[i] = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Blur #" + i, 15, GpuFormat.RGBA8_UNORM, n2, n3, 1, 1));
        }
    }

    private void h(Object[] objectArray) {
        block3: {
            long l;
            block2: {
                long l2 = (Long)objectArray[0];
                long l3 = l2 = UMaskRenderHelper.l ^ l2;
                l = l3 ^ 0x6DF48FC9CF4AL;
                long l4 = l3 ^ 0x25BE29DEF9B4L;
                
                if (this.c <= 0) break block2;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this.c + 1;
                objectArray2[0] = l4;
                this.g(objectArray2);
                break block3;
            
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            this.f(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public GpuTextureView a(Object[] objectArray) {
        block14: {
            UMaskRenderHelper uMaskRenderHelper;
            long l;
            block12: {
                block13: {
                    long l2 = (Long)objectArray[0];
                    l = (l2 = UMaskRenderHelper.l ^ l2) ^ 0x1D450D96DD67L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5107908601443153022L, (long)l2);
                    
                    uMaskRenderHelper = this;
                    if (callSite != false) break block12;
                
                    {
                        if (uMaskRenderHelper.b == null) break block13;
                        if (this.b.length != 0) break block14;
                    }
                }
                uMaskRenderHelper = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this.c + 1;
            objectArray2[0] = l;
            uMaskRenderHelper.g(objectArray2);
        }
        return this.b[0];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        l = UMaskRenderHelper.l ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)7099217776089714714L, (long)l);
        if (this.b != null) {
            for (int i = 0; i < this.b.length; ++i) {
                block8: {
                    GpuTextureView gpuTextureView;
                    block7: {
                        
                        gpuTextureView = this.b[i];
                        if (callSite != false) break block7;
                    
                        {
                            if (gpuTextureView == null) break block8;
                        }
                        gpuTextureView = this.b[i];
                    }
                    gpuTextureView.close();
                }
                double d = 1.0 / Math.pow(2.0, i);
                int n3 = (int)((double)n * d);
                int n4 = (int)((double)n2 * d);
                this.b[i] = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Blur #" + i, 15, GpuFormat.RGBA8_UNORM, n3, n4, 1, 1));
                if (callSite == false) continue;
            }
        }
    }

    public int a(Object[] objectArray) {
        return this.c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        block6: {
            UMaskRenderHelper uMaskRenderHelper;
            long l;
            block5: {
                int n = (Integer)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = (l2 = UMaskRenderHelper.l ^ l2) ^ 0x6B873203C206L;
                CallSite callSite = ZkmStringPool.a("r", (long)5202917851963095723L, (long)l2);
                
                uMaskRenderHelper = this;
                if (callSite != false) break block5;
            
                {
                    if (uMaskRenderHelper.c == n) break block6;
                }
                this.c = n;
                uMaskRenderHelper = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            uMaskRenderHelper.h(objectArray2);
        }
    }

    public void k(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        this.d = f;
    }

    public void l(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.e = bl;
    }

    public static void m(Object[] objectArray) {
        i.endFrame();
        k.endFrame();
    }

    static {
        l = 63173974956028L;
        o = new HashMap(13);
        h = new Std140SizeCalculator().putFloat().get();
        i = new DynamicUniformStorage("Boze World Blur UBO", h, 16);
        j = new Std140SizeCalculator().putFloat().get();
        k = new DynamicUniformStorage("Boze Bloom UBO", j, 16);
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

