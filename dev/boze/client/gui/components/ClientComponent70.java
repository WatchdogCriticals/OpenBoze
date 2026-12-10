/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.AddressMode
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuSampler
 *  com.mojang.blaze3d.textures.GpuTextureView
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState11;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent70
implements MinecraftAccessor {
    private static final HashMap a;
    private static RenderTarget b;
    private static GpuSampler c;
    private static long d;
    private static final long f;

    public static float a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return a.getOrDefault(string, Float.valueOf(0.0f)).floatValue();
    }

    public static HashMap a(Object[] objectArray) {
        return a;
    }

    private static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = f ^ l;
        
        if (b == null) {
            b = new TextureTarget("Boze Gradient Framebuffer", ClientComponent70.l.getWindow().getWidth(), ClientComponent70.l.getWindow().getHeight(), false, GpuFormat.RGBA8_UNORM);
            d = System.nanoTime();
            c = RenderSystem.getSamplerCache().getSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.NEAREST, FilterMode.NEAREST, false);
        }
    
    }

    public static GpuTextureView a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x348375BEA2A2L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ClientComponent70.a(objectArray2);
        return b.getColorTextureView();
    }

    public static GpuSampler a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x5E52A199AD75L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ClientComponent70.a(objectArray2);
        return c;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        block48: {
            boolean bl2;
            int n;
            Collection collection;
            long l3;
            block47: {
                long l4;
                block46: {
                    boolean bl3;
                    block43: {
                        boolean bl4;
                        ClientComponent79 clientComponent792;
                        Object object;
                        LinkedHashSet linkedHashSet;
                        block45: {
                            block44: {
                                l2 = (Long)objectArray[0];
                                long l5 = l2 = f ^ l2;
                                l4 = l5 ^ 0x74080BD7887FL;
                                l3 = l5 ^ 0xFBCBA55C234L;
                                l = l5 ^ 0x4A7EA6AA5708L;
                                long l6 = l5 ^ 0x3DC064CC62FAL;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l6;
                                ClientComponent70.a(objectArray2);
                                collection = LYr4ZbCryptoHelper.c.values();
                                CallSite callSite = ZkmStringPool.a("r", (long)-2376409773655585786L, (long)l2);
                                
                                if (!(ClientComponent70.l.gui.screen() instanceof ClickGuiScreen)) break block43;
                            
                                linkedHashSet = new LinkedHashSet(collection);
                                object = Colors.x.y;
                                synchronized (object) {
                                    Colors.x.y.values().stream().filter(clientComponent79 -> clientComponent79 instanceof LYr4ZbCryptoHelper).map(clientComponent79 -> (LYr4ZbCryptoHelper)clientComponent79).forEach(linkedHashSet::add);
                                }
                                clientComponent792 = ((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2521187836680510543L, (long)l2))).b;
                                
                                if (!(clientComponent792 instanceof LYr4ZbCryptoHelper)) break block44;
                            
                                object = (LYr4ZbCryptoHelper)clientComponent792;
                                linkedHashSet.add(object);
                            }
                            clientComponent792 = ((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2472878962655365403L, (long)l2))).b;
                            
                            if (!(clientComponent792 instanceof LYr4ZbCryptoHelper)) break block45;
                        
                            object = (LYr4ZbCryptoHelper)clientComponent792;
                            linkedHashSet.add(object);
                        }
                        clientComponent792 = ((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2674501643280457399L, (long)l2))).b;
                        
                        bl4 = clientComponent792 instanceof LYr4ZbCryptoHelper;
                    
                        if (bl4) {
                            object = (LYr4ZbCryptoHelper)clientComponent792;
                            linkedHashSet.add(object);
                        }
                        collection = new ArrayList(linkedHashSet);
                    }
                    n = collection.size();
                    
                    if (n == 0) {
                        return;
                    }
                
                    bl2 = collection.stream().anyMatch(lYr4ZbCryptoHelper -> {
                        boolean bl;
                        block2: {
                            block3: {
                                long l = f ^ 0x4B8CD6AFEE0AL;
                                CallSite callSite = ZkmStringPool.a("r", (long)-1712204506682213570L, (long)l);
                                
                                bl = lYr4ZbCryptoHelper.g;
                                if (callSite == null) break block2;
                                if (bl) break block3;
                            
                                bl = true;
                                break block2;
                            }
                            bl = false;
                        }
                        return bl;
                    });
                    bl = collection.stream().anyMatch(lYr4ZbCryptoHelper -> lYr4ZbCryptoHelper.g);
                    
                    bl3 = bl2;
                
                    {
                        if (!bl3) break block46;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    FloatState5.c.u(objectArray3);
                }
                
                
                if (!bl) break block47;
            
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                FloatState5.d.u(objectArray4);
            
            }
            double d = (double)ClientComponent70.l.getWindow().getGuiScaledHeight() / (double)n;
            float f = 1.0f / (float)n;
            float f2 = f / 2.0f;
            double d2 = 0.0;
            float f3 = f2;
            float f4 = (float)(System.nanoTime() - ClientComponent70.d) / 1.0E9f;
            ClientComponent70.d = System.nanoTime();
            for (LYr4ZbCryptoHelper lYr4ZbCryptoHelper2 : collection) {
                LYr4ZbCryptoHelper lYr4ZbCryptoHelper3;
                FloatState5 floatState5;
                boolean bl5;
                
                bl5 = lYr4ZbCryptoHelper2.g;
            
                {
                    floatState5 = bl5 ? FloatState5.d : FloatState5.c;
                }
                Object[] objectArray5 = new Object[7];
                objectArray5[6] = d;
                objectArray5[5] = (double)ClientComponent70.l.getWindow().getScreenWidth();
                objectArray5[4] = d2;
                objectArray5[3] = 0.0;
                objectArray5[2] = l3;
                objectArray5[1] = lYr4ZbCryptoHelper2;
                objectArray5[0] = floatState5;
                ClientComponent70.c(objectArray5);
                a.put(lYr4ZbCryptoHelper2.f, Float.valueOf(f3));
                d2 += d;
                f3 += f;
                
                lYr4ZbCryptoHelper2.i += lYr4ZbCryptoHelper2.j * f4;
                lYr4ZbCryptoHelper2.i %= 1.0f;
                lYr4ZbCryptoHelper3 = lYr4ZbCryptoHelper2;
            
                {
                    if (!(lYr4ZbCryptoHelper3.i < 0.0f)) continue;
                }
                lYr4ZbCryptoHelper2.i += 1.0f;
            }
            
            
            if (!bl2) break block48;
        
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = b;
            objectArray6[0] = l;
            FloatState5.c.x(objectArray6);
        
        }
        
        if (bl) {
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = b;
            objectArray7[0] = l;
            FloatState5.d.x(objectArray7);
        }
    
        
        if (ZkmStringPool.a("r", (long)-2513241988280809833L, (long)l2) == false) return;
        ZkmStringPool.a("r", (Object)new String[3], (long)-2413819259012312052L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        block59: {
            block58: {
                block60: {
                    block56: {
                        block55: {
                            block54: {
                                var1_1 = (FloatState5)var0[0];
                                var12_2 = (LYr4ZbCryptoHelper)var0[1];
                                var2_3 = (Long)var0[2];
                                var4_4 = (Double)var0[3];
                                var6_5 = (Double)var0[4];
                                var8_6 = (Double)var0[5];
                                var10_7 = (Double)var0[6];
                                v0 = var2_3 = ClientComponent70.f ^ var2_3;
                                var13_8 = v0 ^ 103381683945084L;
                                var15_9 = v0 ^ 21443723264963L;
                                var18_10 = System.currentTimeMillis();
                                var20_11 = (float)(var18_10 - Jo8AebRenderHelper.e) / 1000.0f;
                                var17_12 = ZkmStringPool.a("r", (long)2098437264316419612L, (long)var2_3);
                                var21_13 = var20_11 * var12_2.l * 0.25f % 1.0f;
                                
                                if (!(var21_13 < 0.0f)) break block54;
                            
                                var21_13 += 1.0f;
                            }
                            var22_14 = var12_2.e.size();
                            
                            if (var22_14 == 0) {
                                return;
                            }
                        
                            
                            v3 = var12_2.h;
                        
                            {
                                var23_15 = new IntState5[var22_14 + (v3 != false ? var22_14 - 1 : 1)];
                            }
                            for (var24_16 = 0; var24_16 < var22_14; ++var24_16) {
                                var23_15[var24_16] = (IntState5)var12_2.e.get(var24_16);
                            }
                            var25_17 = var12_2.k;
                            
                            if (var25_17 != 0.0f) break block55;
                        
                            var25_17 = 0.01f;
                        }
                        
                        
                        if (!var12_2.h) break block56;
                    
                        v8 = var22_14 - 2;
                    
                        var26_18 = v8;
                        while (var24_16 < var23_15.length) {
                            
                            var23_15[var24_16] = (IntState5)var12_2.e.get(var26_18--);
                            ++var24_16;
                        
                        }
                        break block60;
                    }
                    var23_15[var22_14] = (IntState5)var12_2.e.get(0);
                    var25_17 *= 1.0f / ((float)var23_15.length - 2.0f) / (1.0f / ((float)var23_15.length - 1.0f));
                }
                var26_19 = new float[var23_15.length];
                var24_16 = 0;
                while (var24_16 < var23_15.length) {
                    block57: {
                        var27_20 = (float)var24_16 / (float)(var23_15.length - 1);
                        
                        var26_19[var24_16] = (var27_20 + var21_13) % 1.0f;
                        v11 = var26_19;
                        v12 = var24_16;
                    
                        {
                            if (!(v11[v12] < 0.0f)) break block57;
                        }
                        v15 = var24_16;
                        var26_19[v15] = var26_19[v15] + 1.0f;
                    }
                    v16 = var24_16++;
                    var26_19[v16] = var26_19[v16] * var25_17;
                }
                var27_21 = var8_6 / (double)(var23_15.length - 1) * (double)var25_17;
                var29_22 = 0;
                var30_23 = var26_19[0];
                for (var24_16 = 1; var24_16 < var26_19.length; ++var24_16) {
                    
                    
                    cfr_temp_0 = var26_19[var24_16] - var30_23;
                    v17 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                
                    if (v17 >= 0) continue;
                
                    var29_22 = var24_16;
                    var30_23 = var26_19[var24_16];
                }
                
                cfr_temp_1 = var26_19[var29_22] - 0.0f;
                v20 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
            
                if (v20 == false) break block59;
                var31_24 = var29_22 - 1;
                var32_26 = var29_22;
                
                v22 = var31_24;
            
                {
                    if (v22 >= 0) break block58;
                }
                var31_24 = var31_24 + (var26_19.length - 1);
            }
            var33_28 = var23_15[var31_24];
            var34_29 = var23_15[var32_26];
            
            
            if (var12_2.g) {
            }
            ** GOTO lbl162
        
            v26 = new Object[8];
            v26[7] = var34_29;
            v26[6] = var33_28;
            v26[5] = var10_7;
            v26[4] = var13_8;
            v26[3] = var27_21;
            v26[2] = var6_5;
            v26[1] = var4_4 + var8_6 * (double)var26_19[var29_22] - var27_21;
            v26[0] = var1_1.h;
            ClientComponent70.e(v26);
        
            
            break block59;
lbl162:
            // 1 sources

            v28 = new Object[8];
            v28[7] = var34_29;
            v28[6] = var33_28;
            v28[5] = var10_7;
            v28[4] = var27_21;
            v28[3] = var15_9;
            v28[2] = var6_5;
            v28[1] = var4_4 + var8_6 * (double)var26_19[var29_22] - var27_21;
            v28[0] = var1_1.h;
            ClientComponent70.d(v28);
        
        }
        var31_25 = 0.0f;
        while ((double)var31_25 < var8_6) {
            for (var24_16 = 0; var24_16 < var23_15.length - 1; ++var24_16) {
                var32_27 = (double)var26_19[var24_16] * var8_6 + (double)var31_25;
                var34_29 = var23_15[var24_16];
                var35_30 = var23_15[var24_16 + 1];
                
                v30 = var12_2.g;
            
                
                if (v30) {
                    v32 = new Object[8];
                    v32[7] = var35_30;
                    v32[6] = var34_29;
                    v32[5] = var10_7;
                    v32[4] = var13_8;
                    v32[3] = var27_21;
                    v32[2] = var6_5;
                    v32[1] = var4_4 + var32_27;
                    v32[0] = var1_1.h;
                    ClientComponent70.e(v32);
                }
                ** GOTO lbl215
            
                
                continue;
lbl215:
                // 1 sources

                v34 = new Object[8];
                v34[7] = var35_30;
                v34[6] = var34_29;
                v34[5] = var10_7;
                v34[4] = var27_21;
                v34[3] = var15_9;
                v34[2] = var6_5;
                v34[1] = var4_4 + var32_27;
                v34[0] = var1_1.h;
                ClientComponent70.d(v34);
                continue;
            
            }
            var31_25 += (float)(var27_21 * (double)(var23_15.length - 1));
        }
    }

    private static void d(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[5];
        IntState5 intState5 = (IntState5)objectArray[6];
        IntState5 intState52 = (IntState5)objectArray[7];
        long l2 = l = f ^ l;
        long l3 = l2 ^ 0x54EEF1B2AEC7L;
        long l4 = l2 ^ 0x4249B6CDF1C5L;
        long l5 = l2 ^ 0x6830F9824C99L;
        long l6 = l2 ^ 0x5A093CAECABAL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        clientComponent63.g(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d2;
        objectArray3[1] = l5;
        objectArray3[0] = d;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l6;
        objectArray4[1] = Float.valueOf(1.0f);
        objectArray4[0] = intState5;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d2 + d4;
        objectArray5[1] = l5;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l6;
        objectArray6[1] = Float.valueOf(1.0f);
        objectArray6[0] = intState5;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d2 + d4;
        objectArray7[1] = l5;
        objectArray7[0] = d + d3;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l6;
        objectArray8[1] = Float.valueOf(1.0f);
        objectArray8[0] = intState52;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d2;
        objectArray9[1] = l5;
        objectArray9[0] = d + d3;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l6;
        objectArray10[1] = Float.valueOf(1.0f);
        objectArray10[0] = intState52;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = clientComponent63.b(objectArray9).e(objectArray10).a(new Object[0]);
        objectArray11[3] = clientComponent63.b(objectArray7).e(objectArray8).a(new Object[0]);
        objectArray11[2] = clientComponent63.b(objectArray5).e(objectArray6).a(new Object[0]);
        objectArray11[1] = l4;
        objectArray11[0] = clientComponent63.b(objectArray3).e(objectArray4).a(new Object[0]);
        clientComponent63.b(objectArray11);
    }

    private static void e(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d4 = (Double)objectArray[5];
        IntState5 intState5 = (IntState5)objectArray[6];
        IntState5 intState52 = (IntState5)objectArray[7];
        long l2 = l = f ^ l;
        long l3 = l2 ^ 0x19685CBC9378L;
        long l4 = l2 ^ 0x1CEE21B6B166L;
        long l5 = l2 ^ 0xFCF1BC3CC7AL;
        long l6 = l2 ^ 0x221F0E90C67L;
        long l7 = l2 ^ 0x25B6548C7126L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = intState5.f;
        objectArray2[2] = l6;
        objectArray2[1] = intState5.e;
        objectArray2[0] = intState5.d;
        float[] fArray = LongState11.a(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = intState52.f;
        objectArray3[2] = l6;
        objectArray3[1] = intState52.e;
        objectArray3[0] = intState52.d;
        float[] fArray2 = LongState11.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        clientComponent63.g(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d2;
        objectArray5[1] = l7;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l4;
        objectArray6[0] = fArray;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d2 + d4;
        objectArray7[1] = l7;
        objectArray7[0] = d;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l4;
        objectArray8[0] = fArray;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d2 + d4;
        objectArray9[1] = l7;
        objectArray9[0] = d + d3;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l4;
        objectArray10[0] = fArray2;
        Object[] objectArray11 = new Object[3];
        objectArray11[2] = d2;
        objectArray11[1] = l7;
        objectArray11[0] = d + d3;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l4;
        objectArray12[0] = fArray2;
        Object[] objectArray13 = new Object[5];
        objectArray13[4] = clientComponent63.b(objectArray11).f(objectArray12).a(new Object[0]);
        objectArray13[3] = clientComponent63.b(objectArray9).f(objectArray10).a(new Object[0]);
        objectArray13[2] = clientComponent63.b(objectArray7).f(objectArray8).a(new Object[0]);
        objectArray13[1] = l5;
        objectArray13[0] = clientComponent63.b(objectArray5).f(objectArray6).a(new Object[0]);
        clientComponent63.b(objectArray13);
    }

    public static void f(Object[] objectArray) {
        block3: {
            RenderTarget renderTarget;
            int n;
            int n2;
            block2: {
                n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                n = (Integer)objectArray[2];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)514619714136167463L, (long)l);
                
                renderTarget = b;
                if (callSite == null) break block2;
                if (renderTarget == null) break block3;
            
                renderTarget = b;
            }
            renderTarget.resize(n2, n);
        }
    }

    static {
        f = 107513788629038L;
        long l = f ^ 0x2A77B4C06254L;
        if (ZkmStringPool.a("r", (long)7233738580723349344L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new String[3], (long)7342636658570866538L, (long)l);
        }
        a = new HashMap();
        d = System.nanoTime();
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

