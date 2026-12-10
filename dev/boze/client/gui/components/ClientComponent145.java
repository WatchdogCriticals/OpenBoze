/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.api.client.module.BaseModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.RgbaHsbaMode;
import dev.boze.client.enums.TopDownBottomUpMode;
import dev.boze.client.enums.TopLeftTopRightMode;
import dev.boze.client.gui.components.ClientComponent146;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.DynamicUniformImpl7;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.access.ClientAccessor29;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent145
implements MinecraftAccessor {
    private static final LinkedList a;
    private static final LinkedHashMap b;
    private static final HashMap c;
    public static FloatState5 d;
    public static FloatState5 e;
    private static UMaskRenderHelper f;
    private static GpuTextureView g;
    public static boolean h;
    private static long i;
    private static final long k;
    private static final Map o;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block13: {
            block12: {
                l = (Long)objectArray[0];
                l = k ^ l;
                callSite = ZkmStringPool.a("r", (long)-2263409071206461594L, (long)l);
                
                bl = Notifications.x.R.a(new Object[0]).intValue();
                if (callSite != null) break block12;
            
                {
                    if (bl <= false) return false;
                }
                bl = Notifications.x.N.a();
            }
            
            if (callSite != null) break block13;
        
            {
                if (!bl) return false;
            }
            bl = Notifications.x.U.a();
        }
        
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    public static int a(Object[] objectArray) {
        return Notifications.x.R.a(new Object[0]);
    }

    public static KeepAddMode a(Object[] objectArray) {
        return (KeepAddMode)Notifications.x.S.a();
    }

    public static float a(Object[] objectArray) {
        return Notifications.x.T.a(new Object[0]).floatValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        ClientAccessor29 clientAccessor29;
        block10: {
            clientAccessor29 = (ClientAccessor29)objectArray[0];
            long l = (Long)objectArray[1];
            long l2 = (l = k ^ l) ^ 0x4AFA362F3A99L;
            CallSite callSite = ZkmStringPool.a("r", (long)89418517081386701L, (long)l);
            try {
                if (ZkmStringPool.a("\u00fd", (Object)Notifications.x, (Object)new Object[0], (long)80969639409100930L, (long)l) == false) {
                    return;
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)249256074611612656L, (long)l);
            }
            try {
                if (Notifications.x.y.a().booleanValue()) break block10;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)249256074611612656L, (long)l);
            }
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (boolean)Notifications.x.ac.a();
                objectArray2[0] = l2;
                clientAccessor29.q(objectArray2);
                return;
            }
            catch (Exception exception) {
                try {
                    return;
                }
                catch (Exception exception2) {
                    throw ZkmStringPool.a("r", (Object)exception2, (long)249256074611612656L, (long)l);
                }
            }
        }
        a.add(clientAccessor29);
        int n = Notifications.x.K.a(new Object[0]);
        while (a.size() > n) {
            a.removeFirst();
        }
    }

    public static void b(Object[] objectArray) {
        boolean bl;
        long l;
        BaseModule baseModule;
        block3: {
            block4: {
                baseModule = (BaseModule)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = (l2 = k ^ l2) ^ 0xE1F021616DCL;
                CallSite callSite = ZkmStringPool.a("r", (long)1227960362254171898L, (long)l2);
                
                bl = Notifications.x.ae.a();
                if (callSite != null) break block3;
                if (bl) break block4;
            
                return;
            }
            bl = baseModule.shouldNotify();
        }
        if (!bl) {
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = new ClientComponent146(baseModule.getTitle(), baseModule.getState());
        ClientComponent145.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = k ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-5444416645862466687L, (long)l);
        
        bl = b.isEmpty();
        if (callSite != null) return bl;
    
        {
            if (!bl) return true;
            if (a.isEmpty()) return false;
        }
        return true;
    }

    public static void c(Object[] objectArray) {
        int n;
        long l;
        block9: {
            block10: {
                CallSite callSite;
                long l2;
                block7: {
                    block8: {
                        l2 = (Long)objectArray[0];
                        long l3 = l2 = k ^ l2;
                        l = l3 ^ 0x2713DCB9690BL;
                        long l4 = l3 ^ 0xE53B702874AL;
                        callSite = ZkmStringPool.a("r", (long)3877794441802635808L, (long)l2);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        n = ClientComponent145.b(objectArray2);
                        if (callSite != null) break block7;
                        if (n != 0) break block8;
                    
                        return;
                    }
                    n = ClientComponent145.a(new Object[0]);
                }
                
                if (callSite != null) break block9;
                if (n <= 0) break block10;
            
                n = 1;
                break block9;
            }
            n = 0;
        }
        h = n;
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            ClientComponent145.d(objectArray3);
        }
        finally {
            h = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] var0) {
        block143: {
            block144: {
                block135: {
                    block134: {
                        block132: {
                            block133: {
                                block146: {
                                    block131: {
                                        block130: {
                                            block145: {
                                                block129: {
                                                    block128: {
                                                        var1_1 = (Long)var0[0];
                                                        v0 = var1_1 = ClientComponent145.k ^ var1_1;
                                                        var3_2 = v0 ^ 95782372883533L;
                                                        var5_3 = v0 ^ 90068346801646L;
                                                        var7_4 = v0 ^ 122622835463016L;
                                                        var9_5 = v0 ^ 126567687170777L;
                                                        var11_6 = v0 ^ 122715917570713L;
                                                        var13_7 = v0 ^ 8794123324091L;
                                                        var16_8 = System.currentTimeMillis();
                                                        var15_9 = ZkmStringPool.a("r", (long)6498873106572981696L, (long)var1_1);
                                                        
                                                        v1 = ClientComponent145.i;
                                                        v2 = 0L;
                                                    
                                                        {
                                                            if (v1 != v2) break block128;
                                                        }
                                                        ClientComponent145.i = var16_8;
                                                    }
                                                    var18_10 = var16_8 - ClientComponent145.i;
                                                    ClientComponent145.i = var16_8;
                                                    var20_11 = Notifications.x.J.a(new Object[0]);
                                                    while (ClientComponent145.b.size() < var20_11) {
                                                        
                                                        
                                                        v5 = ClientComponent145.a.isEmpty();
                                                    
                                                    
                                                        {
                                                            if (v5) break;
                                                        }
                                                        ClientComponent145.b.put((ClientAccessor29)ClientComponent145.a.pop(), var16_8);
                                                    }
                                                    
                                                    
                                                    if (!Notifications.x.V.a().booleanValue()) break block129;
                                                
                                                    v10 = ClientComponent145.b.isEmpty();
                                                
                                                    
                                                    if (v10) break block129;
                                                
                                                    v13 = true;
                                                    break block145;
                                                }
                                                v13 = false;
                                            }
                                            var21_12 = v13;
                                            
                                            v14 = var21_12;
                                        
                                            {
                                                if (!v14) break block130;
                                                ** if (ClientComponent145.d != null) goto lbl82
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                ClientComponent145.d = new FloatState5(RgbaHsbaMode.RGBA);
                                            }
lbl82:
                                            // 2 sources

                                            v19 = new Object[1];
                                            v19[0] = var5_3;
                                            ClientComponent145.d.u(v19);
                                            ClientComponent145.d.b = true;
                                        }
                                        v20 = new Object[1];
                                        v20[0] = var3_2;
                                        
                                        
                                        if (!ClientComponent145.a(v20)) break block131;
                                    
                                        v22 = ClientComponent145.b.isEmpty();
                                    
                                        
                                        if (v22) break block131;
                                    
                                        v25 = true;
                                        break block146;
                                    }
                                    v25 = false;
                                }
                                var22_13 = v25;
                                
                                if (!var22_13) break block132;
                            
                                {
                                    if (ClientComponent145.e != null) break block133;
                                }
                                ClientComponent145.e = new FloatState5(RgbaHsbaMode.RGBA);
                            }
                            v29 = new Object[1];
                            v29[0] = var5_3;
                            ClientComponent145.e.u(v29);
                            ClientComponent145.e.b = true;
                        }
                        
                        v30 = Notifications.x.z.a();
                        v31 = TopLeftTopRightMode.TopRight;
                    
                        {
                            if (v30 == v31) ** GOTO lbl144
                        }
                        
                        if (Notifications.x.z.a() != TopLeftTopRightMode.TopLeft) break block134;
lbl144:
                        // 2 sources

                        v34 = true;
                        break block135;
                    
                    }
                    v34 = false;
                }
                var23_14 = v34;
                
                v36 = Notifications.x.A.a() == TopDownBottomUpMode.BottomUp;
            
                var25_16 = var24_15 = v36;
                
                v38 = var23_14;
            
                {
                    var26_17 = v38 != false ? 10.0 : (double)(ClientComponent145.l.getWindow().getGuiScaledHeight() - 10);
                }
                var28_18 = ClientComponent145.b.entrySet().iterator();
                while (var28_18.hasNext()) {
                    var29_19 = var28_18.next();
                    var30_20 = var16_8 - (Long)var29_19.getValue();
                    
                    
                    if (var30_20 < (long)ClientComponent145.d(new Object[0])) continue;
                
                    var28_18.remove();
                
                    ClientComponent145.c.remove(var29_19.getKey());
                }
                var29_19 = new ArrayList<Map.Entry<K, V>>(ClientComponent145.b.entrySet());
                
                if (var25_16) {
                    Collections.reverse(var29_19);
                }
            
                var30_21 = var26_17;
                var32_22 = Notifications.x.I.a(new Object[0]);
                var34_23 = (float)Notifications.x.E.a(new Object[0]).intValue() * Notifications.x.H.a(new Object[0]).floatValue();
                var36_24 = var29_19.iterator();
                while (var36_24.hasNext()) {
                    block142: {
                        block141: {
                            block140: {
                                block147: {
                                    block139: {
                                        block138: {
                                            block137: {
                                                block136: {
                                                    var37_25 = (Map.Entry)var36_24.next();
                                                    var38_26 = (ClientAccessor29)var37_25.getKey();
                                                    var39_27 = var16_8 - (Long)var37_25.getValue();
                                                    var41_28 = 1.0f;
                                                    
                                                    
                                                    cfr_temp_0 = var39_27 - (long)ClientComponent145.c(new Object[0]);
                                                    v44 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                                
                                                    if (v44 < 0) {
                                                    }
                                                    ** GOTO lbl214
                                                
                                                    var41_28 = (float)var39_27 / (float)ClientComponent145.c(new Object[0]);
                                                    
                                                    break block136;
lbl214:
                                                    // 1 sources

                                                    cfr_temp_1 = var39_27 - (long)(ClientComponent145.b(new Object[0]) + ClientComponent145.c(new Object[0]));
                                                    v47 = cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1);
                                                
                                                    
                                                    if (v47 < 0) break block136;
                                                
                                                    var41_28 = 1.0f - (float)(var39_27 - (long)ClientComponent145.b(new Object[0]) - (long)ClientComponent145.c(new Object[0])) / (float)ClientComponent145.c(new Object[0]);
                                                }
                                                
                                                if (var39_27 < (long)ClientComponent145.c(new Object[0])) {
                                                }
                                                ** GOTO lbl235
                                            
                                                var42_29 = 1.0f;
                                                
                                                break block137;
lbl235:
                                                // 1 sources

                                                cfr_temp_2 = var39_27 - (long)(ClientComponent145.c(new Object[0]) + ClientComponent145.b(new Object[0]));
                                                v51 = cfr_temp_2 == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1);
                                            
                                                var42_29 = v51 < 0 ? 1.0f - (float)(var39_27 - (long)ClientComponent145.c(new Object[0])) / (float)ClientComponent145.b(new Object[0]) : 0.0f;
                                            }
                                            
                                            if (var42_29 < 0.0f) {
                                            }
                                            ** GOTO lbl-1000
                                        
                                            var42_29 = 0.0f;
                                            
                                            break block138;
                                        
lbl-1000:
                                            // 1 sources

                                            {
                                                cfr_temp_3 = var42_29 - 1.0f;
                                                ** if ((cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1)) <= 0) goto lbl259
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                var42_29 = 1.0f;
                                            }
                                        }
                                        var43_30 = var38_26.k(new Object[0]);
                                        
                                        if (var23_14) break block139;
                                    
                                        var45_31 = var30_21 -= var43_30;
                                        break block147;
                                    }
                                    var45_31 = var30_21;
                                }
                                var47_32 = (Double)ClientComponent145.c.get(var38_26);
                                
                                v57 = var47_32;
                            
                                {
                                    if (v57 != null) break block140;
                                }
                                var47_32 = var45_31;
                            }
                            
                            v60 = var32_22;
                        
                            if (!(v60 > 0.0) || var18_10 <= 0L) ** GOTO lbl297
                            var48_33 = var32_22 * 1000.0;
                            var50_34 = Math.min(1.0, (double)var18_10 / var48_33);
                            var47_32 = var47_32 + (var45_31 - var47_32) * var50_34;
                            
                            break block141;
lbl297:
                            // 1 sources

                            v63 = var45_31;
                        
                            var47_32 = v63;
                        }
                        
                        ClientComponent145.c.put(var38_26, var47_32);
                        v65 = new Object[4];
                        v65[3] = (double)var47_32;
                        v65[2] = var7_4;
                        v65[1] = Float.valueOf(var42_29);
                        v65[0] = Float.valueOf(var41_28);
                        var38_26.p(v65);
                        if (!var23_14) break block142;
                    
                        var30_21 += var43_30 + var34_23;
                        continue;
                    }
                    var30_21 -= var34_23;
                }
                
                
                if (!var21_12) break block143;
            
            
                {
                    if (ClientComponent145.b.isEmpty()) break block144;
                }
                
                v71 = Notifications.x.W.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper != false ? ModuleHelper4.l : ModuleHelper4.k;
            
                var36_24 = v71;
                v73 = new Object[1];
                v73[0] = var13_7;
                var36_24.h(v73);
                break block143;
            }
            v74 = new Object[2];
            v74[1] = ClientComponent145.l.gameRenderer.mainRenderTarget();
            v74[0] = var11_6;
            ClientComponent145.d.x(v74);
        }
        
        
        if (var22_13 == false) return;
    
        v76 = ClientComponent145.b.isEmpty();
    
        
        if (!v76) {
            v78 = new Object[1];
            v78[0] = var9_5;
            ClientComponent145.e(v78);
            return;
        }
    
        v81 = new Object[2];
        v81[1] = ClientComponent145.l.gameRenderer.mainRenderTarget();
        v81[0] = var11_6;
        ClientComponent145.e.x(v81);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] var0) {
        block26: {
            block24: {
                block25: {
                    block27: {
                        block22: {
                            block23: {
                                var1_1 = (Long)var0[0];
                                v0 = var1_1 = ClientComponent145.k ^ var1_1;
                                var3_2 = v0 ^ 126172860765915L;
                                var5_3 = v0 ^ 70363801183962L;
                                var7_4 = v0 ^ 88441593716435L;
                                var9_5 = v0 ^ 122211091645023L;
                                var11_6 = v0 ^ 50211534231626L;
                                var13_7 = v0 ^ 59827069464220L;
                                var15_8 = v0 ^ 79667573298190L;
                                var17_9 = v0 ^ 96737113925444L;
                                var19_10 = v0 ^ 21763539052260L;
                                var22_11 = Notifications.x.R.a(new Object[0]);
                                var21_12 = ZkmStringPool.a("r", (long)-719760717517907470L, (long)var1_1);
                                
                                if (var22_11 <= 0) {
                                    return;
                                }
                            
                                var23_13 = (KeepAddMode)Notifications.x.S.a();
                                
                                v2 = ClientComponent145.f;
                                if (var21_12 != null) break block22;
                            
                                {
                                    if (v2 != null) break block23;
                                }
                                ClientComponent145.f = new UMaskRenderHelper(var22_11, 1.0f, var19_10, false);
                                break block27;
                            }
                            v2 = ClientComponent145.f;
                        }
                        v6 = new Object[4];
                        v6[3] = var3_2;
                        v6[2] = false;
                        v6[1] = Float.valueOf(1.0f);
                        v6[0] = var22_11;
                        v2.a(v6);
                    }
                    v7 = new Object[1];
                    v7[0] = var11_6;
                    var24_14 = ClientComponent145.f.a(v7);
                    
                    RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$renderLoadingBarBloom$0(), ()Ljava/lang/String;)(), var24_14, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
                    v8 = new Object[3];
                    v8[2] = var9_5;
                    v8[1] = null;
                    v8[0] = var24_14;
                    ClientComponent145.e.y(v8);
                    if (var21_12 != null) break block24;
                
                    {
                        if (var23_13 != KeepAddMode.Keep) break block25;
                    }
                    v11 = new Object[1];
                    v11[0] = var13_7;
                    ClientComponent145.f(v11);
                    RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$renderLoadingBarBloom$1(), ()Ljava/lang/String;)(), ClientComponent145.g, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
                    v12 = new Object[3];
                    v12[2] = var9_5;
                    v12[1] = null;
                    v12[0] = ClientComponent145.g;
                    ClientComponent145.e.y(v12);
                }
                v13 = new Object[1];
                v13[0] = var7_4;
                ClientComponent145.f.d(v13);
            }
            v14 = new Object[1];
            v14[0] = var11_6;
            var25_15 = ClientComponent145.f.a(v14);
            var26_16 = Notifications.x.T.a(new Object[0]).floatValue();
            var27_17 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(ClientComponent145.l.getWindow().getWidth(), ClientComponent145.l.getWindow().getHeight()));
            var28_18 = UMaskRenderHelper.k.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl7(var26_16));
            
            if (var21_12 != null) break block26;
        
            {
                if (var23_13 != KeepAddMode.Keep) ** GOTO lbl135
            }
            v17 = new Object[4];
            v17[3] = var15_8;
            v17[2] = ClientHelper5.a;
            v17[1] = EspPipelineHelper.L;
            v17[0] = ClientComponent145.l.gameRenderer.mainRenderTarget();
            v18 = new Object[4];
            v18[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v18[2] = var17_9;
            v18[1] = var25_15;
            v18[0] = "u_Texture";
            v19 = new Object[4];
            v19[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            v19[2] = var17_9;
            v19[1] = ClientComponent145.g;
            v19[0] = "u_Mask";
            v20 = new Object[2];
            v20[1] = var27_17;
            v20[0] = "SizeUBO";
            v21 = new Object[2];
            v21[1] = var28_18;
            v21[0] = "BloomUBO";
            v22 = new Object[1];
            v22[0] = var5_3;
            ClientComponent77.d(v17).f(v18).f(v19).e(v20).e(v21).a(v22);
        }
        
        if (var21_12 == null) return;
lbl135:
        // 2 sources

        v23 = new Object[4];
        v23[3] = var15_8;
        v23[2] = ClientHelper5.a;
        v23[1] = EspPipelineHelper.K;
        v23[0] = ClientComponent145.l.gameRenderer.mainRenderTarget();
        v24 = new Object[4];
        v24[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        v24[2] = var17_9;
        v24[1] = var25_15;
        v24[0] = "u_Texture";
        v25 = new Object[2];
        v25[1] = var27_17;
        v25[0] = "SizeUBO";
        v26 = new Object[2];
        v26[1] = var28_18;
        v26[0] = "BloomUBO";
        v27 = new Object[1];
        v27[0] = var5_3;
        ClientComponent77.d(v23).f(v24).e(v25).e(v26).a(v27);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(Object[] objectArray) {
        block27: {
            GpuTextureView gpuTextureView;
            block25: {
                int n;
                int n2;
                block26: {
                    CallSite callSite;
                    long l;
                    block23: {
                        block24: {
                            l = (Long)objectArray[0];
                            l = k ^ l;
                            n2 = ClientComponent145.l.getWindow().getWidth();
                            n = ClientComponent145.l.getWindow().getHeight();
                            callSite = ZkmStringPool.a("r", (long)-2416770687958077051L, (long)l);
                            
                            gpuTextureView = g;
                            if (callSite != null) break block23;
                        
                            {
                                if (gpuTextureView == null) break block24;
                                if (g.getWidth(0) != n2) break block24;
                            }
                            if (g.getHeight(0) == n) break block27;
                        }
                        gpuTextureView = g;
                    }
                    
                    if (callSite != null) break block25;
                
                    {
                        if (gpuTextureView == null) break block26;
                    }
                    g.close();
                }
                gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Bar Bloom Mask", 15, GpuFormat.RGBA8_UNORM, n2, n, 1, 1));
            }
            g = gpuTextureView;
        }
    }

    public static void g(Object[] objectArray) {
        block7: {
            GpuTextureView gpuTextureView;
            block6: {
                CallSite callSite;
                long l;
                block5: {
                    UMaskRenderHelper uMaskRenderHelper;
                    long l2;
                    int n;
                    int n2;
                    block4: {
                        l = (Long)objectArray[0];
                        n2 = (Integer)objectArray[1];
                        n = (Integer)objectArray[2];
                        l2 = (l = k ^ l) ^ 0x596EFA7004ACL;
                        callSite = ZkmStringPool.a("r", (long)8177689682099773068L, (long)l);
                        
                        uMaskRenderHelper = f;
                        if (callSite != null) break block4;
                        if (uMaskRenderHelper == null) break block5;
                    
                        uMaskRenderHelper = f;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l2;
                    objectArray2[1] = n;
                    objectArray2[0] = n2;
                    uMaskRenderHelper.i(objectArray2);
                }
                
                gpuTextureView = g;
                if (callSite != null) break block6;
                if (gpuTextureView == null) break block7;
            
                gpuTextureView = g;
            }
            gpuTextureView.close();
            g = null;
        }
    }

    private static int b(Object[] objectArray) {
        return (int)(Notifications.x.F.a(new Object[0]).floatValue() * 1000.0f);
    }

    private static int c(Object[] objectArray) {
        return (int)(Notifications.x.G.a(new Object[0]).floatValue() * 1000.0f);
    }

    private static int d(Object[] objectArray) {
        return ClientComponent145.b(new Object[0]) + ClientComponent145.c(new Object[0]) * 2;
    }

    private static /* synthetic */ String lambda$renderLoadingBarBloom$1() {
        return "Boze Bar Bloom Mask Clear";
    }

    private static /* synthetic */ String lambda$renderLoadingBarBloom$0() {
        return "Boze Bar Bloom Clear";
    }

    static {
        k = 58018138359531L;
        long l = k ^ 0x74F97A8F6852L;
        o = new HashMap(13);
        ZkmStringPool.a("r", null, (long)7698730101681166758L, (long)l);
        a = new LinkedList();
        b = new LinkedHashMap();
        c = new HashMap();
        f = null;
        g = null;
        h = false;
        i = 0L;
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

