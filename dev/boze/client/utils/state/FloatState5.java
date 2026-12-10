/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.textures.GpuSampler
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.utils.state;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.RgbaHsbaMode;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FloatState5 {
    public static float a;
    public boolean b = false;
    public static FloatState5 c;
    public static FloatState5 d;
    public static FloatState5 e;
    public static FloatState5 f;
    private RgbaHsbaMode g;
    public final ClientComponent63 h;
    public final ClientComponent63 i;
    public final ClientComponent63 j;
    public static boolean k;
    private boolean l;
    private static boolean m;
    private static String n;
    private static final long o;
    private static final Map r;

    public FloatState5(RgbaHsbaMode rgbaHsbaMode) {
        this.g = rgbaHsbaMode;
        this.h = new ClientComponent63(rgbaHsbaMode.a);
        this.i = new ClientComponent63(rgbaHsbaMode.b);
        this.j = new ClientComponent63(rgbaHsbaMode.c);
    }

    public static void a(Object[] objectArray) {
        k = true;
        c = new FloatState5(RgbaHsbaMode.RGBA);
        d = new FloatState5(RgbaHsbaMode.HSBA);
        e = new FloatState5(RgbaHsbaMode.GRADIENT);
        f = new FloatState5(RgbaHsbaMode.TEXTURE);
    }

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = o ^ l) ^ 0x3200A76DD64L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        FloatState5.d(objectArray2);
        FloatState5.c(new Object[0]);
    }

    public static void c(Object[] objectArray) {
        m = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        boolean bl;
        long l;
        block18: {
            long l2;
            block19: {
                CallSite callSite;
                block16: {
                    block17: {
                        block15: {
                            l2 = (Long)objectArray[0];
                            l = (l2 = o ^ l2) ^ 0x48B661FDB0F4L;
                            callSite = ZkmStringPool.a("r", (long)7107557094708387218L, (long)l2);
                            try {
                                bl = m;
                                if (callSite != null) break block15;
                                if (!bl) {
                                    return;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)7042360788297235638L, (long)l2);
                            }
                            bl = FloatState5.c.l;
                        }
                        try {
                            if (callSite != null) break block16;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)7042360788297235638L, (long)l2);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)7042360788297235638L, (long)l2);
                            }
                        }
                        {
                            if (!bl) break block17;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l;
                        c.v(objectArray2);
                    }
                    bl = FloatState5.d.l;
                }
                try {
                    if (callSite != null) break block18;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)7042360788297235638L, (long)l2);
                    }
                    catch (RuntimeException runtimeException3) {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)7042360788297235638L, (long)l2);
                    }
                }
                {
                    if (!bl) break block19;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                d.v(objectArray3);
            }
            try {
                bl = FloatState5.e.l;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)7042360788297235638L, (long)l2);
            }
        }
        if (!bl) return;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        e.v(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] objectArray) {
        block6: {
            FloatState5 floatState5;
            long l;
            block5: {
                long l2 = (Long)objectArray[0];
                l = (l2 = o ^ l2) ^ 0x5FDB2E58A3BAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-647100725421340620L, (long)l2);
                try {
                    floatState5 = e;
                    if (callSite != null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-856412872876283632L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-856412872876283632L, (long)l2);
                    }
                }
                {
                    if (floatState5.l) break block6;
                }
                floatState5 = e;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            floatState5.u(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        block6: {
            FloatState5 floatState5;
            long l;
            block5: {
                long l2 = (Long)objectArray[0];
                l = (l2 = o ^ l2) ^ 0x56BE085FEE6L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6171809587000224408L, (long)l2);
                try {
                    floatState5 = c;
                    if (callSite != null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6250657945164549044L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-6250657945164549044L, (long)l2);
                    }
                }
                {
                    if (floatState5.l) break block6;
                }
                floatState5 = c;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            floatState5.u(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static FloatState5 a(Object[] objectArray) {
        FloatState5 floatState5;
        block7: {
            FloatState5 floatState52;
            block8: {
                FloatState5 floatState53;
                long l = (Long)objectArray[0];
                IntState5 intState5 = (IntState5)objectArray[1];
                long l2 = (l = o ^ l) ^ 0x7453BA3D3C18L;
                CallSite callSite = ZkmStringPool.a("r", (long)7541034416512472982L, (long)l);
                try {
                    floatState53 = intState5.g ? d : c;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)7763997464679855794L, (long)l);
                }
                floatState52 = floatState53;
                try {
                    floatState5 = floatState52;
                    if (callSite != null) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)7763997464679855794L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)7763997464679855794L, (long)l);
                    }
                }
                {
                    if (floatState5.l) break block8;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                floatState52.u(objectArray2);
            }
            floatState5 = floatState52;
        }
        return floatState5;
    }

    public static void g(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        StringState9 stringState9 = (StringState9)objectArray[5];
        long l2 = (l = o ^ l) ^ 0x111567BCBA63L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Float.valueOf(stringState9.c);
        objectArray2[5] = stringState9.b;
        objectArray2[4] = d4;
        objectArray2[3] = l2;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        FloatState5.j(objectArray2);
    }

    public static void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        StringState9 stringState9 = (StringState9)objectArray[5];
        StringState9 stringState92 = (StringState9)objectArray[6];
        StringState9 stringState93 = (StringState9)objectArray[7];
        StringState9 stringState94 = (StringState9)objectArray[8];
        long l2 = (l = o ^ l) ^ 0x3D96FDD82B84L;
        Object[] objectArray2 = new Object[13];
        objectArray2[12] = Float.valueOf(stringState94.c);
        objectArray2[11] = Float.valueOf(stringState93.c);
        objectArray2[10] = Float.valueOf(stringState92.c);
        objectArray2[9] = Float.valueOf(stringState9.c);
        objectArray2[8] = stringState94.b;
        objectArray2[7] = stringState93.b;
        objectArray2[6] = stringState92.b;
        objectArray2[5] = stringState9.b;
        objectArray2[4] = d4;
        objectArray2[3] = d3;
        objectArray2[2] = d2;
        objectArray2[1] = l2;
        objectArray2[0] = d;
        FloatState5.k(objectArray2);
    }

    public static void i(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        IntState5 intState5 = (IntState5)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        long l2 = (l = o ^ l) ^ 0x1A54BEE5B55L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Float.valueOf(f);
        objectArray2[5] = intState5;
        objectArray2[4] = d4;
        objectArray2[3] = l2;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        FloatState5.j(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j(Object[] var0) {
        var3_1 = (Double)var0[0];
        var5_2 = (Double)var0[1];
        var7_3 = (Double)var0[2];
        var9_4 = (Long)var0[3];
        var11_5 = (Double)var0[4];
        var1_6 = (ClientComponent79)var0[5];
        var2_7 = ((Float)var0[6]).floatValue();
        v0 = var9_4 = FloatState5.o ^ var9_4;
        var13_8 = v0 ^ 99462523133555L;
        var15_9 = v0 ^ 108521519703869L;
        var17_10 = v0 ^ 61589503654497L;
        var19_11 = v0 ^ 99462523133555L;
        var21_12 = v0 ^ 80520818227359L;
        var23_13 = v0 ^ 85666296470403L;
        var25_14 = ZkmStringPool.a("r", (long)-6375935300983039819L, (long)var9_4);
        try {
            if (!FloatState5.m) {
                return;
            }
        }
        catch (RuntimeException v1) {
            throw ZkmStringPool.a("r", (Object)v1, (long)-6585317318820726383L, (long)var9_4);
        }
        try {
            if (var1_6 instanceof LYr4ZbCryptoHelper) {
            }
            ** GOTO lbl54
        }
        catch (RuntimeException v2) {
            throw ZkmStringPool.a("r", (Object)v2, (long)-6585317318820726383L, (long)var9_4);
        }
        var26_15 = (LYr4ZbCryptoHelper)var1_6;
        try {
            v3 = new Object[1];
            v3[0] = var15_9;
            FloatState5.e(v3);
            v4 = new Object[1];
            v4[0] = var19_11;
            v5 = new Object[7];
            v5[6] = var23_13;
            v5[5] = Float.valueOf(var2_7);
            v5[4] = var26_15.a(v4);
            v5[3] = var11_5;
            v5[2] = var7_3;
            v5[1] = var5_2;
            v5[0] = var3_1;
            FloatState5.e.r(v5);
            return;
lbl54:
            // 1 sources

            v6 = var1_6 instanceof ISO88591CryptoHelper2;
        }
        catch (RuntimeException v7) {
            throw ZkmStringPool.a("r", (Object)v7, (long)-6585317318820726383L, (long)var9_4);
        }
        try {
            if (v6) {
            }
            ** GOTO lbl-1000
        }
        catch (RuntimeException v8) {
            throw ZkmStringPool.a("r", (Object)v8, (long)-6585317318820726383L, (long)var9_4);
        }
        var27_16 = (ISO88591CryptoHelper2)var1_6;
        try {
            v9 = new Object[1];
            v9[0] = var17_10;
            FloatState5.f(v9);
            v10 = new Object[1];
            v10[0] = var13_8;
            v11 = new Object[7];
            v11[6] = var23_13;
            v11[5] = Float.valueOf(var2_7);
            v11[4] = var27_16.a(v10);
            v11[3] = var11_5;
            v11[2] = var7_3;
            v11[1] = var5_2;
            v11[0] = var3_1;
            FloatState5.c.r(v11);
            return;
        }
        catch (RuntimeException v12) {
            try {
                throw ZkmStringPool.a("r", (Object)v12, (long)-6585317318820726383L, (long)var9_4);
            }
            catch (RuntimeException v13) {
                throw ZkmStringPool.a("r", (Object)v13, (long)-6585317318820726383L, (long)var9_4);
            }
        }
lbl-1000:
        // 1 sources

        {
            if (var1_6 instanceof IntState5 == false) return;
        }
        var28_17 = (IntState5)var1_6;
        v14 = new Object[2];
        v14[1] = var28_17;
        v14[0] = var21_12;
        v15 = new Object[7];
        v15[6] = var23_13;
        v15[5] = Float.valueOf(var2_7);
        v15[4] = var28_17;
        v15[3] = var11_5;
        v15[2] = var7_3;
        v15[1] = var5_2;
        v15[0] = var3_1;
        FloatState5.a(v14).r(v15);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void k(Object[] var0) {
        var3_1 = (Double)var0[0];
        var5_2 = (Long)var0[1];
        var7_3 = (Double)var0[2];
        var9_4 = (Double)var0[3];
        var11_5 = (Double)var0[4];
        var16_6 = (ClientComponent79)var0[5];
        var17_7 = (ClientComponent79)var0[6];
        var18_8 = (ClientComponent79)var0[7];
        var2_9 = (ClientComponent79)var0[8];
        var1_10 = ((Float)var0[9]).floatValue();
        var13_11 = ((Float)var0[10]).floatValue();
        var14_12 = ((Float)var0[11]).floatValue();
        var15_13 = ((Float)var0[12]).floatValue();
        v0 = var5_2 = FloatState5.o ^ var5_2;
        var19_14 = v0 ^ 63332169926535L;
        var21_15 = v0 ^ 101084930335637L;
        var23_16 = v0 ^ 24851604908385L;
        var25_17 = v0 ^ 47106964693355L;
        var27_18 = ZkmStringPool.a("r", (long)9110856210544427329L, (long)var5_2);
        try {
            if (!FloatState5.m) {
                return;
            }
        }
        catch (RuntimeException v1) {
            throw ZkmStringPool.a("r", (Object)v1, (long)9036511297249189989L, (long)var5_2);
        }
        try {
            try {
                if (var16_6 instanceof LYr4ZbCryptoHelper) {
                    throw new RuntimeException("Tried to render gradient of gradient");
                }
            }
            catch (RuntimeException v2) {
                throw ZkmStringPool.a("r", (Object)v2, (long)9036511297249189989L, (long)var5_2);
            }
        }
        catch (RuntimeException v3) {
            throw ZkmStringPool.a("r", (Object)v3, (long)9036511297249189989L, (long)var5_2);
        }
        try {
            if (var16_6 instanceof ISO88591CryptoHelper2) {
            }
            ** GOTO lbl-1000
        }
        catch (RuntimeException v4) {
            throw ZkmStringPool.a("r", (Object)v4, (long)9036511297249189989L, (long)var5_2);
        }
        var28_19 = (ISO88591CryptoHelper2)var16_6;
        v5 = new Object[1];
        v5[0] = var21_15;
        FloatState5.f(v5);
        v6 = new Object[1];
        v6[0] = var19_14;
        var29_20 = var28_19.a(v6);
        v7 = new Object[1];
        v7[0] = var19_14;
        var30_22 = ((ISO88591CryptoHelper2)var17_7).a(v7);
        v8 = new Object[1];
        v8[0] = var19_14;
        var31_24 = ((ISO88591CryptoHelper2)var18_8).a(v8);
        v9 = new Object[1];
        v9[0] = var19_14;
        var32_26 = ((ISO88591CryptoHelper2)var2_9).a(v9);
        try {
            v10 = new Object[13];
            v10[12] = Float.valueOf(var15_13);
            v10[11] = Float.valueOf(var14_12);
            v10[10] = Float.valueOf(var13_11);
            v10[9] = Float.valueOf(var1_10);
            v10[8] = var32_26;
            v10[7] = var31_24;
            v10[6] = var30_22;
            v10[5] = var29_20;
            v10[4] = var11_5;
            v10[3] = var23_16;
            v10[2] = var9_4;
            v10[1] = var7_3;
            v10[0] = var3_1;
            FloatState5.c.s(v10);
            return;
        }
        catch (RuntimeException v11) {
            try {
                throw ZkmStringPool.a("r", (Object)v11, (long)9036511297249189989L, (long)var5_2);
            }
            catch (RuntimeException v12) {
                throw ZkmStringPool.a("r", (Object)v12, (long)9036511297249189989L, (long)var5_2);
            }
        }
lbl-1000:
        // 1 sources

        {
            if (var16_6 instanceof IntState5 == false) return;
        }
        var29_21 = (IntState5)var16_6;
        var30_23 = (IntState5)var17_7;
        var31_25 = (IntState5)var18_8;
        var32_27 = (IntState5)var2_9;
        v13 = new Object[2];
        v13[1] = var29_21;
        v13[0] = var25_17;
        var33_28 = FloatState5.a(v13);
        v14 = new Object[13];
        v14[12] = Float.valueOf(var15_13);
        v14[11] = Float.valueOf(var14_12);
        v14[10] = Float.valueOf(var13_11);
        v14[9] = Float.valueOf(var1_10);
        v14[8] = var32_27;
        v14[7] = var31_25;
        v14[6] = var30_23;
        v14[5] = var29_21;
        v14[4] = var11_5;
        v14[3] = var23_16;
        v14[2] = var9_4;
        v14[1] = var7_3;
        v14[0] = var3_1;
        var33_28.s(v14);
    }

    public static void l(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        StringState9 stringState9 = (StringState9)objectArray[5];
        long l2 = (l = o ^ l) ^ 0x308B86EAC658L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Float.valueOf(stringState9.d);
        objectArray2[5] = stringState9.b;
        objectArray2[4] = d4;
        objectArray2[3] = l2;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        FloatState5.m(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void m(Object[] var0) {
        var1_1 = (Double)var0[0];
        var3_2 = (Double)var0[1];
        var5_3 = (Double)var0[2];
        var7_4 = (Long)var0[3];
        var9_5 = (Double)var0[4];
        var11_6 = (ClientComponent79)var0[5];
        var12_7 = ((Float)var0[6]).floatValue();
        v0 = var7_4 = FloatState5.o ^ var7_4;
        var13_8 = v0 ^ 29053834572339L;
        var15_9 = v0 ^ 90744287810626L;
        var17_10 = v0 ^ 116886527782156L;
        var19_11 = v0 ^ 83474365186650L;
        var21_12 = v0 ^ 53867700744272L;
        var23_13 = v0 ^ 90744287810626L;
        var25_14 = v0 ^ 139552813071387L;
        var27_15 = v0 ^ 84481720793656L;
        var29_16 = v0 ^ 72320128529070L;
        var31_17 = ZkmStringPool.a("r", (long)-1318102914104946044L, (long)var7_4);
        try {
            if (!FloatState5.m) {
                return;
            }
        }
        catch (RuntimeException v1) {
            throw ZkmStringPool.a("r", (Object)v1, (long)-1248262133014056032L, (long)var7_4);
        }
        try {
            if (var11_6 instanceof LYr4ZbCryptoHelper) {
            }
            ** GOTO lbl80
        }
        catch (RuntimeException v2) {
            throw ZkmStringPool.a("r", (Object)v2, (long)-1248262133014056032L, (long)var7_4);
        }
        var32_18 = (LYr4ZbCryptoHelper)var11_6;
        v3 = new Object[1];
        v3[0] = var17_10;
        FloatState5.e(v3);
        v4 = new Object[1];
        v4[0] = var23_13;
        var35_19 = var32_18.a(v4);
        v5 = new Object[1];
        v5[0] = var13_8;
        FloatState5.e.i.h(v5);
        v6 = new Object[3];
        v6[2] = var3_2;
        v6[1] = var25_14;
        v6[0] = var1_1;
        v7 = new Object[3];
        v7[2] = var27_15;
        v7[1] = Float.valueOf(var12_7);
        v7[0] = var35_19;
        var36_22 = FloatState5.e.i.b(v6).e(v7).a(new Object[0]);
        v8 = new Object[3];
        v8[2] = var9_5;
        v8[1] = var25_14;
        v8[0] = var5_3;
        v9 = new Object[3];
        v9[2] = var27_15;
        v9[1] = Float.valueOf(var12_7);
        v9[0] = var35_19;
        var37_25 = FloatState5.e.i.b(v8).e(v9).a(new Object[0]);
        try {
            v10 = new Object[3];
            v10[2] = var19_11;
            v10[1] = var37_25;
            v10[0] = var36_22;
            FloatState5.e.i.a(v10);
            return;
lbl80:
            // 1 sources

            v11 = var11_6 instanceof ISO88591CryptoHelper2;
        }
        catch (RuntimeException v12) {
            throw ZkmStringPool.a("r", (Object)v12, (long)-1248262133014056032L, (long)var7_4);
        }
        try {
            if (v11) {
            }
            ** GOTO lbl-1000
        }
        catch (RuntimeException v13) {
            throw ZkmStringPool.a("r", (Object)v13, (long)-1248262133014056032L, (long)var7_4);
        }
        var33_28 = (ISO88591CryptoHelper2)var11_6;
        v14 = new Object[1];
        v14[0] = var21_12;
        FloatState5.f(v14);
        v15 = new Object[1];
        v15[0] = var15_9;
        var35_20 = var33_28.a(v15);
        v16 = new Object[1];
        v16[0] = var13_8;
        FloatState5.c.i.h(v16);
        v17 = new Object[3];
        v17[2] = var3_2;
        v17[1] = var25_14;
        v17[0] = var1_1;
        v18 = new Object[3];
        v18[2] = var27_15;
        v18[1] = Float.valueOf(var12_7);
        v18[0] = var35_20;
        var36_23 = FloatState5.c.i.b(v17).e(v18).a(new Object[0]);
        v19 = new Object[3];
        v19[2] = var9_5;
        v19[1] = var25_14;
        v19[0] = var5_3;
        v20 = new Object[3];
        v20[2] = var27_15;
        v20[1] = Float.valueOf(var12_7);
        v20[0] = var35_20;
        var37_26 = FloatState5.c.i.b(v19).e(v20).a(new Object[0]);
        try {
            v21 = new Object[3];
            v21[2] = var19_11;
            v21[1] = var37_26;
            v21[0] = var36_23;
            FloatState5.c.i.a(v21);
            return;
        }
        catch (RuntimeException v22) {
            try {
                throw ZkmStringPool.a("r", (Object)v22, (long)-1248262133014056032L, (long)var7_4);
            }
            catch (RuntimeException v23) {
                throw ZkmStringPool.a("r", (Object)v23, (long)-1248262133014056032L, (long)var7_4);
            }
        }
lbl-1000:
        // 1 sources

        {
            if (var11_6 instanceof IntState5 == false) return;
        }
        var34_29 = (IntState5)var11_6;
        v24 = new Object[2];
        v24[1] = var34_29;
        v24[0] = var29_16;
        var35_21 = FloatState5.a(v24);
        v25 = new Object[1];
        v25[0] = var13_8;
        var35_21.i.h(v25);
        v26 = new Object[3];
        v26[2] = var3_2;
        v26[1] = var25_14;
        v26[0] = var1_1;
        v27 = new Object[3];
        v27[2] = var27_15;
        v27[1] = Float.valueOf(var12_7);
        v27[0] = var34_29;
        var36_24 = var35_21.i.b(v26).e(v27).a(new Object[0]);
        v28 = new Object[3];
        v28[2] = var9_5;
        v28[1] = var25_14;
        v28[0] = var5_3;
        v29 = new Object[3];
        v29[2] = var27_15;
        v29[1] = Float.valueOf(var12_7);
        v29[0] = var34_29;
        var37_27 = var35_21.i.b(v28).e(v29).a(new Object[0]);
        v30 = new Object[3];
        v30[2] = var19_11;
        v30[1] = var37_27;
        v30[0] = var36_24;
        var35_21.i.a(v30);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void n(Object[] objectArray) {
        float f;
        IntState5 intState5;
        FloatState5 floatState5;
        long l;
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        block13: {
            boolean bl;
            ClientComponent79 clientComponent79;
            long l2;
            StringState9 stringState9;
            long l3;
            block12: {
                long l4;
                long l5;
                block11: {
                    d5 = (Double)objectArray[0];
                    d4 = (Double)objectArray[1];
                    d3 = (Double)objectArray[2];
                    d2 = (Double)objectArray[3];
                    n = (Integer)objectArray[4];
                    d = (Double)objectArray[5];
                    l3 = (Long)objectArray[6];
                    stringState9 = (StringState9)objectArray[7];
                    long l6 = l3 = o ^ l3;
                    l = l6 ^ 0x2516E325BAC4L;
                    l5 = l6 ^ 0x6080F5839676L;
                    long l7 = l6 ^ 0x58463B7E6F38L;
                    l4 = l6 ^ 0x2F6F5A33264L;
                    long l8 = l6 ^ 0x6080F5839676L;
                    l2 = l6 ^ 0x73CEAF1BF09AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3423046238169714864L, (long)l3);
                    try {
                        if (!m) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3213734211108860308L, (long)l3);
                    }
                    clientComponent79 = stringState9.b;
                    try {
                        if (!(clientComponent79 instanceof LYr4ZbCryptoHelper)) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3213734211108860308L, (long)l3);
                    }
                    LYr4ZbCryptoHelper lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)clientComponent79;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l7;
                    FloatState5.e(objectArray2);
                    floatState5 = e;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l8;
                    intState5 = lYr4ZbCryptoHelper.a(objectArray3);
                    f = stringState9.c;
                    break block13;
                }
                clientComponent79 = stringState9.b;
                try {
                    if (!(clientComponent79 instanceof ISO88591CryptoHelper2)) break block12;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)3213734211108860308L, (long)l3);
                }
                ISO88591CryptoHelper2 iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)clientComponent79;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                FloatState5.f(objectArray4);
                floatState5 = c;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l5;
                intState5 = iSO88591CryptoHelper2.a(objectArray5);
                f = stringState9.c;
                break block13;
            }
            clientComponent79 = stringState9.b;
            try {
                bl = clientComponent79 instanceof IntState5;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)3213734211108860308L, (long)l3);
            }
            if (!bl) return;
            IntState5 intState52 = (IntState5)clientComponent79;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = intState52;
            objectArray6[0] = l2;
            floatState5 = FloatState5.a(objectArray6);
            intState5 = intState52;
            f = stringState9.c;
            try {
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)3213734211108860308L, (long)l3);
            }
        }
        Object[] objectArray7 = new Object[9];
        objectArray7[8] = Float.valueOf(f);
        objectArray7[7] = intState5;
        objectArray7[6] = d;
        objectArray7[5] = n;
        objectArray7[4] = d2;
        objectArray7[3] = d3;
        objectArray7[2] = l;
        objectArray7[1] = d4;
        objectArray7[0] = d5;
        floatState5.o(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void o(Object[] objectArray) {
        double d;
        long l;
        long l2;
        float f;
        IntState5 intState5;
        int n;
        double d2;
        long l3;
        double d3;
        double d4;
        block36: {
            double d5;
            block35: {
                block34: {
                    block33: {
                        block37: {
                            block32: {
                                float f2;
                                IntState5 intState52;
                                double d6;
                                double d7;
                                double d8;
                                double d9;
                                FloatState5 floatState5;
                                double d10;
                                double d11;
                                block31: {
                                    block30: {
                                        double d12;
                                        d4 = (Double)objectArray[0];
                                        d3 = (Double)objectArray[1];
                                        l3 = (Long)objectArray[2];
                                        d2 = (Double)objectArray[3];
                                        d5 = (Double)objectArray[4];
                                        n = (Integer)objectArray[5];
                                        d11 = (Double)objectArray[6];
                                        intState5 = (IntState5)objectArray[7];
                                        f = ((Float)objectArray[8]).floatValue();
                                        long l4 = l3 = o ^ l3;
                                        l2 = l4 ^ 0x197708251EFEL;
                                        l = l4 ^ 0xCEA2B1840D7L;
                                        CallSite callSite = ZkmStringPool.a("r", (long)2520173015460142536L, (long)l3);
                                        try {
                                            double d13 = d11 - 0.0;
                                            d12 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                        }
                                        catch (RuntimeException runtimeException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
                                            }
                                            catch (RuntimeException runtimeException2) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2441254838172450028L, (long)l3);
                                            }
                                        }
                                        {
                                            if (d12 != false) break block30;
                                        }
                                        Object[] objectArray2 = new Object[7];
                                        objectArray2[6] = l2;
                                        objectArray2[5] = Float.valueOf(f);
                                        objectArray2[4] = intState5;
                                        objectArray2[3] = d5;
                                        objectArray2[2] = d2;
                                        objectArray2[1] = d3;
                                        objectArray2[0] = d4;
                                        this.r(objectArray2);
                                        return;
                                    }
                                    try {
                                        if (!(d11 > d2 / 2.0)) break block31;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
                                    }
                                    d11 = d2 / 2.0;
                                }
                                try {
                                    double d14 = d11 - d5 / 2.0;
                                    d10 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
                                }
                                if (d10 > 0) {
                                    d11 = d5 / 2.0;
                                }
                                d = d11;
                                try {
                                    Object[] objectArray3 = new Object[7];
                                    objectArray3[6] = l2;
                                    objectArray3[5] = Float.valueOf(f);
                                    objectArray3[4] = intState5;
                                    objectArray3[3] = d5;
                                    objectArray3[2] = d2 - 2.0 * d;
                                    objectArray3[1] = d3;
                                    objectArray3[0] = d4 + d;
                                    this.r(objectArray3);
                                    Object[] objectArray4 = new Object[7];
                                    objectArray4[6] = l2;
                                    objectArray4[5] = Float.valueOf(f);
                                    objectArray4[4] = intState5;
                                    objectArray4[3] = d5 - 2.0 * d;
                                    objectArray4[2] = d;
                                    objectArray4[1] = d3 + d;
                                    objectArray4[0] = d4;
                                    this.r(objectArray4);
                                    floatState5 = this;
                                    d9 = d4 + d2 - d;
                                    d8 = d3 + d;
                                    d7 = d;
                                    d6 = d5 - 2.0 * d;
                                    intState52 = intState5;
                                    f2 = f;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
                                    }
                                    catch (RuntimeException runtimeException3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)2441254838172450028L, (long)l3);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)2441254838172450028L, (long)l3);
                                        }
                                    }
                                }
                                {
                                    Object[] objectArray5 = new Object[7];
                                    objectArray5[6] = l2;
                                    objectArray5[5] = Float.valueOf(f2);
                                    objectArray5[4] = intState52;
                                    objectArray5[3] = d6;
                                    objectArray5[2] = d7;
                                    objectArray5[1] = d8;
                                    objectArray5[0] = d9;
                                    floatState5.r(objectArray5);
                                    if ((n & 1) == 0) break block32;
                                }
                                Object[] objectArray6 = new Object[9];
                                objectArray6[8] = Float.valueOf(f);
                                objectArray6[7] = intState5;
                                objectArray6[6] = 360.0;
                                objectArray6[5] = 270.0;
                                objectArray6[4] = d3 + d;
                                objectArray6[3] = d4 + d;
                                objectArray6[2] = l;
                                objectArray6[1] = d;
                                objectArray6[0] = this.j;
                                this.q(objectArray6);
                                break block37;
                            }
                            Object[] objectArray7 = new Object[7];
                            objectArray7[6] = l2;
                            objectArray7[5] = Float.valueOf(f);
                            objectArray7[4] = intState5;
                            objectArray7[3] = d;
                            objectArray7[2] = d;
                            objectArray7[1] = d3;
                            objectArray7[0] = d4;
                            this.r(objectArray7);
                        }
                        try {
                            if ((n & 8) == 0) break block33;
                            Object[] objectArray8 = new Object[9];
                            objectArray8[8] = Float.valueOf(f);
                            objectArray8[7] = intState5;
                            objectArray8[6] = 270.0;
                            objectArray8[5] = 180.0;
                            objectArray8[4] = d3 + d5 - d;
                            objectArray8[3] = d4 + d;
                            objectArray8[2] = l;
                            objectArray8[1] = d;
                            objectArray8[0] = this.j;
                            this.q(objectArray8);
                            break block34;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
                            }
                            catch (RuntimeException runtimeException5) {
                                throw ZkmStringPool.a("r", (Object)runtimeException5, (long)2441254838172450028L, (long)l3);
                            }
                        }
                    }
                    Object[] objectArray9 = new Object[7];
                    objectArray9[6] = l2;
                    objectArray9[5] = Float.valueOf(f);
                    objectArray9[4] = intState5;
                    objectArray9[3] = d;
                    objectArray9[2] = d;
                    objectArray9[1] = d3 + d5 - d;
                    objectArray9[0] = d4;
                    this.r(objectArray9);
                }
                try {
                    if ((n & 4) == 0) break block35;
                    Object[] objectArray10 = new Object[9];
                    objectArray10[8] = Float.valueOf(f);
                    objectArray10[7] = intState5;
                    objectArray10[6] = 180.0;
                    objectArray10[5] = 90.0;
                    objectArray10[4] = d3 + d5 - d;
                    objectArray10[3] = d4 + d2 - d;
                    objectArray10[2] = l;
                    objectArray10[1] = d;
                    objectArray10[0] = this.j;
                    this.q(objectArray10);
                    break block36;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
                    }
                    catch (RuntimeException runtimeException6) {
                        throw ZkmStringPool.a("r", (Object)runtimeException6, (long)2441254838172450028L, (long)l3);
                    }
                }
            }
            Object[] objectArray11 = new Object[7];
            objectArray11[6] = l2;
            objectArray11[5] = Float.valueOf(f);
            objectArray11[4] = intState5;
            objectArray11[3] = d;
            objectArray11[2] = d;
            objectArray11[1] = d3 + d5 - d;
            objectArray11[0] = d4 + d2 - d;
            this.r(objectArray11);
        }
        try {
            if ((n & 2) != 0) {
                Object[] objectArray12 = new Object[9];
                objectArray12[8] = Float.valueOf(f);
                objectArray12[7] = intState5;
                objectArray12[6] = 90.0;
                objectArray12[5] = 0.0;
                objectArray12[4] = d3 + d;
                objectArray12[3] = d4 + d2 - d;
                objectArray12[2] = l;
                objectArray12[1] = d;
                objectArray12[0] = this.j;
                this.q(objectArray12);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)2441254838172450028L, (long)l3);
            }
            catch (RuntimeException runtimeException7) {
                throw ZkmStringPool.a("r", (Object)runtimeException7, (long)2441254838172450028L, (long)l3);
            }
        }
        Object[] objectArray13 = new Object[7];
        objectArray13[6] = l2;
        objectArray13[5] = Float.valueOf(f);
        objectArray13[4] = intState5;
        objectArray13[3] = d;
        objectArray13[2] = d;
        objectArray13[1] = d3;
        objectArray13[0] = d4 + d2 - d;
        this.r(objectArray13);
    }

    public static void p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        StringState9 stringState9 = (StringState9)objectArray[4];
        long l2 = (l = o ^ l) ^ 0x614BFCE9B669L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = stringState9;
        objectArray2[6] = l2;
        objectArray2[5] = d3 / 2.0;
        objectArray2[4] = 15;
        objectArray2[3] = d3;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        FloatState5.n(objectArray2);
    }

    private void q(Object[] objectArray) {
        float f;
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[5];
        double d5 = (Double)objectArray[6];
        IntState5 intState5 = (IntState5)objectArray[7];
        float f2 = ((Float)objectArray[8]).floatValue();
        long l2 = l = o ^ l;
        long l3 = l2 ^ 0x59C6135D6662L;
        long l4 = l2 ^ 0x4F6154223960L;
        long l5 = l2 ^ 0x13BC940D63CDL;
        long l6 = l2 ^ 0x65181B6D843CL;
        long l7 = l2 ^ 0x5721DE41021FL;
        long l8 = l2 ^ 0xB5478EF0ED2L;
        double d6 = d;
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            clientComponent63.g(objectArray2);
            f = this.b ? 0.0f : a;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2987483317909845113L, (long)l);
        }
        float f3 = f;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d3 - d6;
        objectArray3[1] = l6;
        objectArray3[0] = d2 - d6;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l7;
        objectArray4[1] = Float.valueOf(f2);
        objectArray4[0] = intState5;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l5;
        objectArray5[1] = d3;
        objectArray5[0] = d2;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = Float.valueOf((float)d5);
        objectArray6[3] = Float.valueOf((float)d4);
        objectArray6[2] = Float.valueOf((float)d);
        objectArray6[1] = l8;
        objectArray6[0] = Float.valueOf(f3);
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d3 + d6;
        objectArray7[1] = l6;
        objectArray7[0] = d2 - d6;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l7;
        objectArray8[1] = Float.valueOf(f2);
        objectArray8[0] = intState5;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = l5;
        objectArray9[1] = d3;
        objectArray9[0] = d2;
        Object[] objectArray10 = new Object[5];
        objectArray10[4] = Float.valueOf((float)d5);
        objectArray10[3] = Float.valueOf((float)d4);
        objectArray10[2] = Float.valueOf((float)d);
        objectArray10[1] = l8;
        objectArray10[0] = Float.valueOf(f3);
        Object[] objectArray11 = new Object[3];
        objectArray11[2] = d3 + d6;
        objectArray11[1] = l6;
        objectArray11[0] = d2 + d6;
        Object[] objectArray12 = new Object[3];
        objectArray12[2] = l7;
        objectArray12[1] = Float.valueOf(f2);
        objectArray12[0] = intState5;
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = l5;
        objectArray13[1] = d3;
        objectArray13[0] = d2;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = Float.valueOf((float)d5);
        objectArray14[3] = Float.valueOf((float)d4);
        objectArray14[2] = Float.valueOf((float)d);
        objectArray14[1] = l8;
        objectArray14[0] = Float.valueOf(f3);
        Object[] objectArray15 = new Object[3];
        objectArray15[2] = d3 - d6;
        objectArray15[1] = l6;
        objectArray15[0] = d2 + d6;
        Object[] objectArray16 = new Object[3];
        objectArray16[2] = l7;
        objectArray16[1] = Float.valueOf(f2);
        objectArray16[0] = intState5;
        Object[] objectArray17 = new Object[3];
        objectArray17[2] = l5;
        objectArray17[1] = d3;
        objectArray17[0] = d2;
        Object[] objectArray18 = new Object[5];
        objectArray18[4] = Float.valueOf((float)d5);
        objectArray18[3] = Float.valueOf((float)d4);
        objectArray18[2] = Float.valueOf((float)d);
        objectArray18[1] = l8;
        objectArray18[0] = Float.valueOf(f3);
        Object[] objectArray19 = new Object[5];
        objectArray19[4] = clientComponent63.b(objectArray15).e(objectArray16).g(objectArray17).h(objectArray18).a(new Object[0]);
        objectArray19[3] = clientComponent63.b(objectArray11).e(objectArray12).g(objectArray13).h(objectArray14).a(new Object[0]);
        objectArray19[2] = clientComponent63.b(objectArray7).e(objectArray8).g(objectArray9).h(objectArray10).a(new Object[0]);
        objectArray19[1] = l4;
        objectArray19[0] = clientComponent63.b(objectArray3).e(objectArray4).g(objectArray5).h(objectArray6).a(new Object[0]);
        clientComponent63.b(objectArray19);
    }

    public void r(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        IntState5 intState5 = (IntState5)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        long l = (Long)objectArray[6];
        long l2 = l = o ^ l;
        long l3 = l2 ^ 0x4C5B3060384BL;
        long l4 = l2 ^ 0x5AFC771F6749L;
        long l5 = l2 ^ 0x70853850DA15L;
        long l6 = l2 ^ 0x42BCFD7C5C36L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.h.g(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d2;
        objectArray3[1] = l5;
        objectArray3[0] = d;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l6;
        objectArray4[1] = Float.valueOf(f);
        objectArray4[0] = intState5;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d2 + d4;
        objectArray5[1] = l5;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l6;
        objectArray6[1] = Float.valueOf(f);
        objectArray6[0] = intState5;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d2 + d4;
        objectArray7[1] = l5;
        objectArray7[0] = d + d3;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l6;
        objectArray8[1] = Float.valueOf(f);
        objectArray8[0] = intState5;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d2;
        objectArray9[1] = l5;
        objectArray9[0] = d + d3;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l6;
        objectArray10[1] = Float.valueOf(f);
        objectArray10[0] = intState5;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = this.h.b(objectArray9).e(objectArray10).a(new Object[0]);
        objectArray11[3] = this.h.b(objectArray7).e(objectArray8).a(new Object[0]);
        objectArray11[2] = this.h.b(objectArray5).e(objectArray6).a(new Object[0]);
        objectArray11[1] = l4;
        objectArray11[0] = this.h.b(objectArray3).e(objectArray4).a(new Object[0]);
        this.h.b(objectArray11);
    }

    public void s(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d4 = (Double)objectArray[4];
        IntState5 intState5 = (IntState5)objectArray[5];
        IntState5 intState52 = (IntState5)objectArray[6];
        IntState5 intState53 = (IntState5)objectArray[7];
        IntState5 intState54 = (IntState5)objectArray[8];
        float f = ((Float)objectArray[9]).floatValue();
        float f2 = ((Float)objectArray[10]).floatValue();
        float f3 = ((Float)objectArray[11]).floatValue();
        float f4 = ((Float)objectArray[12]).floatValue();
        long l2 = l = o ^ l;
        long l3 = l2 ^ 0x74C4FD7F535DL;
        long l4 = l2 ^ 0x6263BA000C5FL;
        long l5 = l2 ^ 0x481AF54FB103L;
        long l6 = l2 ^ 0x7A2330633720L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.h.g(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d2;
        objectArray3[1] = l5;
        objectArray3[0] = d;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l6;
        objectArray4[1] = Float.valueOf(f);
        objectArray4[0] = intState5;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d2 + d4;
        objectArray5[1] = l5;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l6;
        objectArray6[1] = Float.valueOf(f4);
        objectArray6[0] = intState54;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d2 + d4;
        objectArray7[1] = l5;
        objectArray7[0] = d + d3;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l6;
        objectArray8[1] = Float.valueOf(f3);
        objectArray8[0] = intState53;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d2;
        objectArray9[1] = l5;
        objectArray9[0] = d + d3;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l6;
        objectArray10[1] = Float.valueOf(f2);
        objectArray10[0] = intState52;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = this.h.b(objectArray9).e(objectArray10).a(new Object[0]);
        objectArray11[3] = this.h.b(objectArray7).e(objectArray8).a(new Object[0]);
        objectArray11[2] = this.h.b(objectArray5).e(objectArray6).a(new Object[0]);
        objectArray11[1] = l4;
        objectArray11[0] = this.h.b(objectArray3).e(objectArray4).a(new Object[0]);
        this.h.b(objectArray11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void t(Object[] objectArray) {
        block5: {
            double d = (Double)objectArray[0];
            double d2 = (Double)objectArray[1];
            double d3 = (Double)objectArray[2];
            double d4 = (Double)objectArray[3];
            double d5 = (Double)objectArray[4];
            long l = (Long)objectArray[5];
            double d6 = (Double)objectArray[6];
            double d7 = (Double)objectArray[7];
            double d8 = (Double)objectArray[8];
            double d9 = (Double)objectArray[9];
            IntState5 intState5 = (IntState5)objectArray[10];
            float f = ((Float)objectArray[11]).floatValue();
            long l2 = l = o ^ l;
            long l3 = l2 ^ 0x6A2DA71E87A0L;
            long l4 = l2 ^ 0x7C8AE061D8A2L;
            long l5 = l2 ^ 0x56F3AF2E65FEL;
            long l6 = l2 ^ 0x64CA6A02E3DDL;
            long l7 = l2 ^ 0x3CC62D411C96L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            this.h.g(objectArray2);
            double d10 = Math.toRadians(d5);
            double d11 = Math.cos(d10);
            double d12 = Math.sin(d10);
            double d13 = d + d3 / 2.0;
            double d14 = d2 + d4 / 2.0;
            CallSite callSite = ZkmStringPool.a("r", (long)3769513427658722145L, (long)l);
            double d15 = (d - d13) * d11 - (d2 - d14) * d12 + d13;
            double d16 = (d2 - d14) * d11 + (d - d13) * d12 + d14;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d16;
            objectArray3[1] = l5;
            objectArray3[0] = d15;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = d7;
            objectArray4[1] = d6;
            objectArray4[0] = l7;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l6;
            objectArray5[1] = Float.valueOf(f);
            objectArray5[0] = intState5;
            int n = this.h.b(objectArray3).c(objectArray4).e(objectArray5).a(new Object[0]);
            double d17 = (d - d13) * d11 - (d2 + d4 - d14) * d12 + d13;
            double d18 = (d2 + d4 - d14) * d11 + (d - d13) * d12 + d14;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = d18;
            objectArray6[1] = l5;
            objectArray6[0] = d17;
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = d9;
            objectArray7[1] = d6;
            objectArray7[0] = l7;
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l6;
            objectArray8[1] = Float.valueOf(f);
            objectArray8[0] = intState5;
            int n2 = this.h.b(objectArray6).c(objectArray7).e(objectArray8).a(new Object[0]);
            double d19 = (d + d3 - d13) * d11 - (d2 + d4 - d14) * d12 + d13;
            double d20 = (d2 + d4 - d14) * d11 + (d + d3 - d13) * d12 + d14;
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = d20;
            objectArray9[1] = l5;
            objectArray9[0] = d19;
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = d9;
            objectArray10[1] = d8;
            objectArray10[0] = l7;
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = l6;
            objectArray11[1] = Float.valueOf(f);
            objectArray11[0] = intState5;
            int n3 = this.h.b(objectArray9).c(objectArray10).e(objectArray11).a(new Object[0]);
            double d21 = (d + d3 - d13) * d11 - (d2 - d14) * d12 + d13;
            double d22 = (d2 - d14) * d11 + (d + d3 - d13) * d12 + d14;
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = d22;
            objectArray12[1] = l5;
            objectArray12[0] = d21;
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = d7;
            objectArray13[1] = d8;
            objectArray13[0] = l7;
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l6;
            objectArray14[1] = Float.valueOf(f);
            objectArray14[0] = intState5;
            int n4 = this.h.b(objectArray12).c(objectArray13).e(objectArray14).a(new Object[0]);
            try {
                Object[] objectArray15 = new Object[5];
                objectArray15[4] = n4;
                objectArray15[3] = n3;
                objectArray15[2] = n2;
                objectArray15[1] = l4;
                objectArray15[0] = n;
                this.h.b(objectArray15);
                if (callSite == null) break block5;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)3983539610823682629L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3983539610823682629L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)3796726561442678276L, (long)l) == false ? 1 : 0) != 0, (long)3841769477302597585L, (long)l);
            }
        }
    }

    public void u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = o ^ l) ^ 0x7B72329B6313L;
        this.l = true;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.i.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        this.h.d(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        this.j.d(objectArray4);
    }

    public void v(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = o ^ l) ^ 0x76B21097EE23L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        objectArray2[0] = l2;
        this.x(objectArray2);
    }

    public void w(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        long l = (Long)objectArray[1];
        GpuSampler gpuSampler = (GpuSampler)objectArray[2];
        long l2 = (l = o ^ l) ^ 0x5826384C968DL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = gpuSampler;
        objectArray2[3] = l2;
        objectArray2[2] = gpuTextureView;
        objectArray2[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray2[0] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getColorTextureView();
        this.z(objectArray2);
    }

    public void x(Object[] objectArray) {
        long l = (Long)objectArray[0];
        RenderTarget renderTarget = (RenderTarget)objectArray[1];
        long l2 = (l = o ^ l) ^ 0xC1F85634B48L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = renderTarget.getDepthTextureView();
        objectArray2[0] = renderTarget.getColorTextureView();
        this.y(objectArray2);
    }

    public void y(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = o ^ l;
        long l3 = l2 ^ 0xF563D577A2BL;
        long l4 = l2 ^ 0x2EEAB395DC36L;
        long l5 = l2 ^ 0x443B67B2D3E1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = ClientComponent70.a(objectArray3);
        objectArray4[3] = l3;
        objectArray4[2] = ClientComponent70.a(objectArray2);
        objectArray4[1] = gpuTextureView2;
        objectArray4[0] = gpuTextureView;
        this.z(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        GpuSampler gpuSampler;
        long l5;
        GpuTextureView gpuTextureView;
        GpuTextureView gpuTextureView2;
        GpuTextureView gpuTextureView3;
        block17: {
            block18: {
                CallSite callSite;
                block15: {
                    block16: {
                        gpuTextureView3 = (GpuTextureView)objectArray[0];
                        gpuTextureView2 = (GpuTextureView)objectArray[1];
                        gpuTextureView = (GpuTextureView)objectArray[2];
                        l5 = (Long)objectArray[3];
                        gpuSampler = (GpuSampler)objectArray[4];
                        long l6 = l5 = o ^ l5;
                        l4 = l6 ^ 0x42577C249BE8L;
                        l3 = l6 ^ 0x5F8E98BC1EAEL;
                        l2 = l6 ^ 0xE75E66FD4DL;
                        l = l6 ^ 0x378B1CAC1F30L;
                        callSite = ZkmStringPool.a("r", (long)943258694143504934L, (long)l5);
                        try {
                            bl = this.i.a(new Object[0]);
                            if (callSite != null) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1013099492419228418L, (long)l5);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)1013099492419228418L, (long)l5);
                            }
                        }
                        {
                            if (!bl) break block16;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        this.i.e(objectArray2);
                    }
                    bl = this.h.a(new Object[0]);
                }
                try {
                    if (callSite != null) break block17;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)1013099492419228418L, (long)l5);
                    }
                    catch (RuntimeException runtimeException3) {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)1013099492419228418L, (long)l5);
                    }
                }
                {
                    if (!bl) break block18;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                this.h.e(objectArray3);
            }
            try {
                bl = this.j.a(new Object[0]);
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1013099492419228418L, (long)l5);
            }
        }
        try {
            if (bl) {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                this.j.e(objectArray4);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)1013099492419228418L, (long)l5);
        }
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = this.h;
        objectArray5[3] = this.g.a;
        objectArray5[2] = gpuTextureView2;
        objectArray5[1] = l2;
        objectArray5[0] = gpuTextureView3;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = gpuSampler;
        objectArray6[2] = l;
        objectArray6[1] = gpuTextureView;
        objectArray6[0] = "u_Texture";
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        ClientComponent77.c(objectArray5).f(objectArray6).a(objectArray7);
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = this.i;
        objectArray8[3] = this.g.b;
        objectArray8[2] = gpuTextureView2;
        objectArray8[1] = l2;
        objectArray8[0] = gpuTextureView3;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = gpuSampler;
        objectArray9[2] = l;
        objectArray9[1] = gpuTextureView;
        objectArray9[0] = "u_Texture";
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l3;
        ClientComponent77.c(objectArray8).f(objectArray9).a(objectArray10);
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = this.j;
        objectArray11[3] = this.g.c;
        objectArray11[2] = gpuTextureView2;
        objectArray11[1] = l2;
        objectArray11[0] = gpuTextureView3;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = gpuSampler;
        objectArray12[2] = l;
        objectArray12[1] = gpuTextureView;
        objectArray12[0] = "u_Texture";
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l3;
        ClientComponent77.c(objectArray11).f(objectArray12).a(objectArray13);
        this.l = false;
    }

    static {
        o = 83001584433084L;
        long l = o ^ 0x3C9FBABEC73AL;
        r = new HashMap(13);
        ZkmStringPool.a("r", null, (long)8494002674781910698L, (long)l);
        a = 1.0f;
        k = false;
        m = false;
    }

    public static void b(String string) {
        n = string;
    }

    public static String b() {
        return n;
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

