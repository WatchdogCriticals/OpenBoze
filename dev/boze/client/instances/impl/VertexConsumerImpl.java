/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexConsumer
 */
package dev.boze.client.instances.impl;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class VertexConsumerImpl
implements VertexConsumer {
    public static final VertexConsumerImpl a;
    private final float[] b = new float[4];
    private final float[] c = new float[4];
    private final float[] d = new float[4];
    private int e = 0;
    private static Jo8AebRenderHelper f;
    private static double g;
    private static double h;
    private static double i;
    private static ClientComponent79 j;
    private static float k;
    private static float l;
    private static LinesTrianglesMode2 m;
    private static Jo8AebRenderHelper n;
    private static final long o;
    private static final long p;

    public static void a(Object[] objectArray) {
        Jo8AebRenderHelper jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        float f2 = ((Float)objectArray[6]).floatValue();
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[7]);
        VertexConsumerImpl.f = jo8AebRenderHelper;
        g = d;
        h = d2;
        i = d3;
        j = clientComponent79;
        k = f;
        l = f2;
        m = linesTrianglesMode2;
    }

    public static void b(Object[] objectArray) {
        Jo8AebRenderHelper jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[0];
        n = jo8AebRenderHelper;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public VertexConsumer addVertex(float var1_1, float var2_2, float var3_3) {
        block34: {
            block29: {
                block32: {
                    block35: {
                        block33: {
                            block31: {
                                v0 = var4_4 = VertexConsumerImpl.o ^ 24942330016897L;
                                var6_5 = v0 ^ 140033907113590L;
                                var8_6 = v0 ^ 71029798677101L;
                                var10_7 = v0 ^ 30446332408131L;
                                var12_8 = v0 ^ 15805781645593L;
                                var14_9 = v0 ^ 58106767582287L;
                                var16_10 = v0 ^ 59441927370122L;
                                var18_11 = v0 ^ 77534904942440L;
                                var20_12 = v0 ^ 19572452289163L;
                                var22_13 = v0 ^ 97690701009170L;
                                var24_14 = v0 ^ 21803856546913L;
                                var26_15 = v0 ^ 59762618292982L;
                                this.b[this.e] = var1_1;
                                this.c[this.e] = var2_2;
                                var28_16 = ZkmStringPool.a("r", (long)-4320846671233685631L, (long)var4_4);
                                
                                this.d[this.e] = var3_3;
                                ++this.e;
                                v1 = this;
                            
                                {
                                    if (v1.e != 4) break block29;
                                    v5 = VertexConsumerImpl.j instanceof LYr4ZbCryptoHelper;
                                }
                                if (v5) {
                                    
                                    if (ClientComponent63.a) ** break block30
                                
                                    v7 = true;
                                } else {
                                    v7 = false;
                                }
                                var29_17 = v7;
                                
                                v8 = new Object[1];
                                v8[0] = var14_9;
                                v9 = VertexConsumerImpl.m.b(v8);
                            
                                {
                                    if (!v9) break block31;
                                }
                                if (var29_17) {
                                    v12 = new Object[1];
                                    v12[0] = var16_10;
                                    VertexConsumerImpl.f.b(v12);
                                    var30_18 = VertexConsumerImpl.f.c;
                                } else {
                                    v13 = new Object[1];
                                    v13[0] = var10_7;
                                    VertexConsumerImpl.f.a(v13);
                                    var30_18 = VertexConsumerImpl.f.a;
                                }
                                v14 = new Object[3];
                                v14[2] = var24_14;
                                v14[1] = (int)VertexConsumerImpl.p;
                                v14[0] = 4;
                                var30_18.i(v14);
                                v15 = new Object[4];
                                v15[3] = VertexConsumerImpl.i + (double)this.d[0];
                                v15[2] = VertexConsumerImpl.h + (double)this.c[0];
                                v15[1] = VertexConsumerImpl.g + (double)this.b[0];
                                v15[0] = var6_5;
                                v16 = new Object[1];
                                v16[0] = var18_11;
                                v17 = new Object[3];
                                v17[2] = var22_13;
                                v17[1] = Float.valueOf(VertexConsumerImpl.k);
                                v17[0] = VertexConsumerImpl.j.a(v16);
                                var31_19 = var30_18.a(v15).e(v17).a(new Object[0]);
                                v18 = new Object[4];
                                v18[3] = VertexConsumerImpl.i + (double)this.d[1];
                                v18[2] = VertexConsumerImpl.h + (double)this.c[1];
                                v18[1] = VertexConsumerImpl.g + (double)this.b[1];
                                v18[0] = var6_5;
                                v19 = new Object[1];
                                v19[0] = var18_11;
                                v20 = new Object[3];
                                v20[2] = var22_13;
                                v20[1] = Float.valueOf(VertexConsumerImpl.k);
                                v20[0] = VertexConsumerImpl.j.a(v19);
                                var32_21 = var30_18.a(v18).e(v20).a(new Object[0]);
                                v21 = new Object[4];
                                v21[3] = VertexConsumerImpl.i + (double)this.d[2];
                                v21[2] = VertexConsumerImpl.h + (double)this.c[2];
                                v21[1] = VertexConsumerImpl.g + (double)this.b[2];
                                v21[0] = var6_5;
                                v22 = new Object[1];
                                v22[0] = var18_11;
                                v23 = new Object[3];
                                v23[2] = var22_13;
                                v23[1] = Float.valueOf(VertexConsumerImpl.k);
                                v23[0] = VertexConsumerImpl.j.a(v22);
                                var33_22 = var30_18.a(v21).e(v23).a(new Object[0]);
                                v24 = new Object[4];
                                v24[3] = VertexConsumerImpl.i + (double)this.d[3];
                                v24[2] = VertexConsumerImpl.h + (double)this.c[3];
                                v24[1] = VertexConsumerImpl.g + (double)this.b[3];
                                v24[0] = var6_5;
                                v25 = new Object[1];
                                v25[0] = var18_11;
                                v26 = new Object[3];
                                v26[2] = var22_13;
                                v26[1] = Float.valueOf(VertexConsumerImpl.k);
                                v26[0] = VertexConsumerImpl.j.a(v25);
                                var34_23 = var30_18.a(v24).e(v26).a(new Object[0]);
                                v27 = new Object[5];
                                v27[4] = var34_23;
                                v27[3] = var33_22;
                                v27[2] = var32_21;
                                v27[1] = var8_6;
                                v27[0] = var31_19;
                                var30_18.b(v27);
                            }
                            v28 = new Object[1];
                            v28[0] = var26_15;
                            
                            if (!VertexConsumerImpl.m.a(v28)) break block32;
                        
                            if (var29_17) {
                                v30 = new Object[1];
                                v30[0] = var16_10;
                                VertexConsumerImpl.f.b(v30);
                                var30_18 = VertexConsumerImpl.f.d;
                            } else {
                                v31 = new Object[1];
                                v31[0] = var10_7;
                                VertexConsumerImpl.f.a(v31);
                                var30_18 = VertexConsumerImpl.f.b;
                            }
                            
                            v32 = new Object[1];
                            v32[0] = var12_8;
                            var30_18.h(v32);
                            v33 = new Object[1];
                            v33[0] = var18_11;
                            v34 = new Object[10];
                            v34[9] = var20_12;
                            v34[8] = Float.valueOf(VertexConsumerImpl.l);
                            v34[7] = VertexConsumerImpl.j.a(v33);
                            v34[6] = VertexConsumerImpl.i + (double)this.d[1];
                            v34[5] = VertexConsumerImpl.h + (double)this.c[1];
                            v34[4] = VertexConsumerImpl.g + (double)this.b[1];
                            v34[3] = VertexConsumerImpl.i + (double)this.d[0];
                            v34[2] = VertexConsumerImpl.h + (double)this.c[0];
                            v34[1] = VertexConsumerImpl.g + (double)this.b[0];
                            v34[0] = var30_18;
                            VertexConsumerImpl.f.u(v34);
                            v35 = new Object[1];
                            v35[0] = var18_11;
                            v36 = new Object[10];
                            v36[9] = var20_12;
                            v36[8] = Float.valueOf(VertexConsumerImpl.l);
                            v36[7] = VertexConsumerImpl.j.a(v35);
                            v36[6] = VertexConsumerImpl.i + (double)this.d[2];
                            v36[5] = VertexConsumerImpl.h + (double)this.c[2];
                            v36[4] = VertexConsumerImpl.g + (double)this.b[2];
                            v36[3] = VertexConsumerImpl.i + (double)this.d[1];
                            v36[2] = VertexConsumerImpl.h + (double)this.c[1];
                            v36[1] = VertexConsumerImpl.g + (double)this.b[1];
                            v36[0] = var30_18;
                            VertexConsumerImpl.f.u(v36);
                            v37 = new Object[1];
                            v37[0] = var18_11;
                            v38 = new Object[10];
                            v38[9] = var20_12;
                            v38[8] = Float.valueOf(VertexConsumerImpl.l);
                            v38[7] = VertexConsumerImpl.j.a(v37);
                            v38[6] = VertexConsumerImpl.i + (double)this.d[3];
                            v38[5] = VertexConsumerImpl.h + (double)this.c[3];
                            v38[4] = VertexConsumerImpl.g + (double)this.b[3];
                            v38[3] = VertexConsumerImpl.i + (double)this.d[2];
                            v38[2] = VertexConsumerImpl.h + (double)this.c[2];
                            v38[1] = VertexConsumerImpl.g + (double)this.b[2];
                            v38[0] = var30_18;
                            VertexConsumerImpl.f.u(v38);
                            v39 = new Object[1];
                            v39[0] = var18_11;
                            v40 = new Object[10];
                            v40[9] = var20_12;
                            v40[8] = Float.valueOf(VertexConsumerImpl.l);
                            v40[7] = VertexConsumerImpl.j.a(v39);
                            v40[6] = VertexConsumerImpl.i + (double)this.d[0];
                            v40[5] = VertexConsumerImpl.h + (double)this.c[0];
                            v40[4] = VertexConsumerImpl.g + (double)this.b[0];
                            v40[3] = VertexConsumerImpl.i + (double)this.d[3];
                            v40[2] = VertexConsumerImpl.h + (double)this.c[3];
                            v40[1] = VertexConsumerImpl.g + (double)this.b[3];
                            v40[0] = var30_18;
                            VertexConsumerImpl.f.u(v40);
                            if (VertexConsumerImpl.n == null) break block32;
                            if (!var29_17) break block33;
                        
                            v42 = new Object[1];
                            v42[0] = var16_10;
                            VertexConsumerImpl.n.b(v42);
                            var31_20 = VertexConsumerImpl.n.d;
                            break block35;
                        }
                        v43 = new Object[1];
                        v43[0] = var10_7;
                        VertexConsumerImpl.n.a(v43);
                        var31_20 = VertexConsumerImpl.n.b;
                    }
                    v44 = new Object[1];
                    v44[0] = var12_8;
                    var31_20.h(v44);
                    v45 = new Object[1];
                    v45[0] = var18_11;
                    v46 = new Object[10];
                    v46[9] = var20_12;
                    v46[8] = Float.valueOf(VertexConsumerImpl.l);
                    v46[7] = VertexConsumerImpl.j.a(v45);
                    v46[6] = VertexConsumerImpl.i + (double)this.d[1];
                    v46[5] = VertexConsumerImpl.h + (double)this.c[1];
                    v46[4] = VertexConsumerImpl.g + (double)this.b[1];
                    v46[3] = VertexConsumerImpl.i + (double)this.d[0];
                    v46[2] = VertexConsumerImpl.h + (double)this.c[0];
                    v46[1] = VertexConsumerImpl.g + (double)this.b[0];
                    v46[0] = var31_20;
                    VertexConsumerImpl.n.u(v46);
                    v47 = new Object[1];
                    v47[0] = var18_11;
                    v48 = new Object[10];
                    v48[9] = var20_12;
                    v48[8] = Float.valueOf(VertexConsumerImpl.l);
                    v48[7] = VertexConsumerImpl.j.a(v47);
                    v48[6] = VertexConsumerImpl.i + (double)this.d[2];
                    v48[5] = VertexConsumerImpl.h + (double)this.c[2];
                    v48[4] = VertexConsumerImpl.g + (double)this.b[2];
                    v48[3] = VertexConsumerImpl.i + (double)this.d[1];
                    v48[2] = VertexConsumerImpl.h + (double)this.c[1];
                    v48[1] = VertexConsumerImpl.g + (double)this.b[1];
                    v48[0] = var31_20;
                    VertexConsumerImpl.n.u(v48);
                    v49 = new Object[1];
                    v49[0] = var18_11;
                    v50 = new Object[10];
                    v50[9] = var20_12;
                    v50[8] = Float.valueOf(VertexConsumerImpl.l);
                    v50[7] = VertexConsumerImpl.j.a(v49);
                    v50[6] = VertexConsumerImpl.i + (double)this.d[3];
                    v50[5] = VertexConsumerImpl.h + (double)this.c[3];
                    v50[4] = VertexConsumerImpl.g + (double)this.b[3];
                    v50[3] = VertexConsumerImpl.i + (double)this.d[2];
                    v50[2] = VertexConsumerImpl.h + (double)this.c[2];
                    v50[1] = VertexConsumerImpl.g + (double)this.b[2];
                    v50[0] = var31_20;
                    VertexConsumerImpl.n.u(v50);
                    v51 = new Object[1];
                    v51[0] = var18_11;
                    v52 = new Object[10];
                    v52[9] = var20_12;
                    v52[8] = Float.valueOf(VertexConsumerImpl.l);
                    v52[7] = VertexConsumerImpl.j.a(v51);
                    v52[6] = VertexConsumerImpl.i + (double)this.d[0];
                    v52[5] = VertexConsumerImpl.h + (double)this.c[0];
                    v52[4] = VertexConsumerImpl.g + (double)this.b[0];
                    v52[3] = VertexConsumerImpl.i + (double)this.d[3];
                    v52[2] = VertexConsumerImpl.h + (double)this.c[3];
                    v52[1] = VertexConsumerImpl.g + (double)this.b[3];
                    v52[0] = var31_20;
                    VertexConsumerImpl.n.u(v52);
                }
                this.e = 0;
            }
            
            
            if (ZkmStringPool.a("r", (long)-4089209817881895736L, (long)var4_4) == false) break block34;
        
            v54 = false;
        
            ZkmStringPool.a("r", (boolean)v54, (long)-4186373351041443719L, (long)var4_4);
        }
        return this;
    }

    public VertexConsumer setColor(int n, int n2, int n3, int n4) {
        return this;
    }

    public VertexConsumer setColor(int n) {
        return this;
    }

    public VertexConsumer setUv(float f, float f2) {
        return this;
    }

    public VertexConsumer setUv1(int n, int n2) {
        return this;
    }

    public VertexConsumer setUv2(int n, int n2) {
        return this;
    }

    public VertexConsumer setNormal(float f, float f2, float f3) {
        return this;
    }

    public VertexConsumer setLineWidth(float f) {
        return this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        o = 121991329003458L;
        long l = o ^ 0x70A880865BB3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6739521752728566375L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                p = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new VertexConsumerImpl();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

