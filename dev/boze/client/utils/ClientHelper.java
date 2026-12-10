/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ClientHelper12;
import dev.boze.client.utils.VectorHelper10;
import dev.boze.client.utils.VectorHelper11;
import dev.boze.client.utils.VectorHelper12;
import dev.boze.client.utils.VectorHelper13;
import dev.boze.client.utils.VectorHelper15;
import dev.boze.client.utils.access.ClientAccessor17;
import dev.boze.client.utils.data.ClientData35;
import dev.boze.client.utils.data.DataRecord27;
import dev.boze.client.utils.data.DataRecord4;
import dev.boze.client.utils.state.LongState22;
import dev.boze.client.utils.state.LongState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientHelper {
    private static final double[] a;
    private static final Vec3 b;
    public static final Comparator c;
    public static final Comparator d;
    private static final long e;
    private static final long i;

    public static DataRecord4 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        VectorHelper11 vectorHelper11 = (VectorHelper11)objectArray[1];
        long l2 = (l = e ^ l) ^ 0x27420D5391B8L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (longState22, longState222, n, n2) -> true;
        objectArray2[1] = l2;
        objectArray2[0] = vectorHelper11;
        return ZkmStringPool.a("r", (Object)objectArray2, (long)4913399806253804274L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static DataRecord4 b(Object[] var0) {
        block40: {
            block41: {
                block43: {
                    block44: {
                        block38: {
                            block39: {
                                block36: {
                                    block37: {
                                        block35: {
                                            block34: {
                                                block42: {
                                                    block32: {
                                                        block33: {
                                                            var2_1 = (VectorHelper11)var0[0];
                                                            var3_2 = (Long)var0[1];
                                                            var1_3 = (ClientAccessor17)var0[2];
                                                            v0 = var3_2 = ClientHelper.e ^ var3_2;
                                                            var5_4 = v0 ^ 94256307205351L;
                                                            var7_5 = v0 ^ 61010657943528L;
                                                            var9_6 = v0 ^ 128012370680255L;
                                                            var11_7 = v0 ^ 68876111386765L;
                                                            var13_8 = v0 ^ 99693319462304L;
                                                            var15_9 = v0 ^ 135223207471336L;
                                                            v1 = ZkmStringPool.a("r", (long)3546073404298105346L, (long)var3_2);
                                                            v2 = new Object[1];
                                                            v2[0] = var9_6;
                                                            ZkmStringPool.a("r", (Object)v2, (long)3459659668087595544L, (long)var3_2);
                                                            var17_10 = v1;
                                                            try {
                                                                v3 = new Object[2];
                                                                v3[1] = var5_4;
                                                                v3[0] = var2_1;
                                                                if (ZkmStringPool.a("r", (Object)v3, (long)3496751192071123428L, (long)var3_2) == false) {
                                                                    return null;
                                                                }
                                                            }
                                                            catch (CancellationException v4) {
                                                                throw ZkmStringPool.a("r", (Object)v4, (long)3497021976608339037L, (long)var3_2);
                                                            }
                                                            var18_11 = ZkmStringPool.a("r", (Object)new Object[0], (long)3746764147494325931L, (long)var3_2);
                                                            var19_12 = System.nanoTime();
                                                            v5 = new Object[2];
                                                            v5[1] = ZkmStringPool.a("\u00fd", (Object)var2_1, (long)3650921391734917416L, (long)var3_2);
                                                            v5[0] = var7_5;
                                                            var21_13 = ZkmStringPool.a("r", (Object)v5, (long)3648785562579340539L, (long)var3_2);
                                                            try {
                                                                v6 = var2_1;
                                                                if (var17_10 == false) break block32;
                                                            }
                                                            catch (CancellationException v7) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v7, (long)3497021976608339037L, (long)var3_2);
                                                                }
                                                                catch (CancellationException v8) {
                                                                    throw ZkmStringPool.a("r", (Object)v8, (long)3497021976608339037L, (long)var3_2);
                                                                }
                                                            }
                                                            {
                                                                if (ZkmStringPool.a("\u00fd", (Object)v6, (long)3529168626087964687L, (long)var3_2) != null) break block33;
                                                            }
                                                            v9 = new Object[4];
                                                            v9[3] = var1_3;
                                                            v9[2] = var21_13;
                                                            v9[1] = var15_9;
                                                            v9[0] = var2_1;
                                                            v10 = ZkmStringPool.a("r", (Object)v9, (long)3622874480233537373L, (long)var3_2);
                                                            break block42;
                                                        }
                                                        v6 = var2_1;
                                                    }
                                                    v11 = new Object[4];
                                                    v11[3] = var1_3;
                                                    v11[2] = var21_13;
                                                    v11[1] = var11_7;
                                                    v11[0] = v6;
                                                    v10 = ZkmStringPool.a("r", (Object)v11, (long)3947924857083571262L, (long)var3_2);
                                                }
                                                var22_14 = v10;
                                                var23_15 = System.nanoTime();
                                                try {
                                                    v12 = var18_11;
                                                    if (var17_10 == false) break block34;
                                                }
                                                catch (CancellationException v13) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v13, (long)3497021976608339037L, (long)var3_2);
                                                    }
                                                    catch (CancellationException v14) {
                                                        throw ZkmStringPool.a("r", (Object)v14, (long)3497021976608339037L, (long)var3_2);
                                                    }
                                                }
                                                {
                                                    if (v12 == null) break block35;
                                                }
                                                var18_11.c += var23_15 - var19_12;
                                                v12 = var18_11;
                                            }
                                            v12.B += (long)var22_14.size();
                                        }
                                        try {
                                            v15 /* !! */  = var22_14.isEmpty();
                                            if (var17_10 == false) break block36;
                                        }
                                        catch (CancellationException v16) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v16, (long)3497021976608339037L, (long)var3_2);
                                            }
                                            catch (CancellationException v17) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v17, (long)3497021976608339037L, (long)var3_2);
                                                }
                                                catch (CancellationException v18) {
                                                    throw ZkmStringPool.a("r", (Object)v18, (long)3497021976608339037L, (long)var3_2);
                                                }
                                            }
                                        }
                                        {
                                            if (v15 /* !! */  == 0) break block37;
                                            if (var18_11 == null) return null;
                                        }
                                        var18_11.b += var23_15 - var19_12;
                                        return null;
                                    }
                                    v15 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)var2_1, (long)3483350594639029610L, (long)var3_2);
                                }
                                var25_16 = v15 /* !! */ ;
                                var33_18 = var26_17 = Math.min(var25_16, 0);
                                var27_19 = var22_14.stream().map((Function<DataRecord27, DataRecord27>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$solve$1(int dev.boze.client.utils.data.DataRecord27 ), (Ldev/boze/client/utils/data/DataRecord27;)Ldev/boze/client/utils/data/DataRecord27;)((int)var33_18)).sorted(Comparator.comparingDouble((ToDoubleFunction<DataRecord27>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, aD(), (Ldev/boze/client/utils/data/DataRecord27;)D)())).limit(ClientHelper.i).toList();
                                var28_20 = System.nanoTime();
                                var35_21 = var26_17;
                                var34_22 = var25_16;
                                var30_23 = var27_19.stream().map((Function<DataRecord27, DataRecord27>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$solve$2(int int dev.boze.client.utils.data.DataRecord27 ), (Ldev/boze/client/utils/data/DataRecord27;)Ldev/boze/client/utils/data/DataRecord27;)((int)var34_22, (int)var35_21)).min(Comparator.comparingDouble((ToDoubleFunction<DataRecord27>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, aD(), (Ldev/boze/client/utils/data/DataRecord27;)D)())).orElse(null);
                                if (var3_2 <= 0L || var18_11 == null) break block43;
                                var31_24 = System.nanoTime();
                                try {
                                    var18_11.d += var28_20 - var23_15;
                                    var18_11.e += var31_24 - var28_20;
                                    var18_11.b += var31_24 - var19_12;
                                    var18_11.L += (long)var22_14.size();
                                    var18_11.M = var26_17;
                                    v19 = var18_11;
                                    v20 = v19;
                                    v21 = v19.N;
                                    v22 = var25_16;
                                    v23 /* !! */  = var17_10;
                                    if (var3_2 > 0L) {
                                        if (v23 /* !! */  == false) break block38;
                                    }
                                    ** GOTO lbl132
                                }
                                catch (CancellationException v24) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v24, (long)3497021976608339037L, (long)var3_2);
                                    }
                                    catch (CancellationException v25) {
                                        throw ZkmStringPool.a("r", (Object)v25, (long)3497021976608339037L, (long)var3_2);
                                    }
                                }
                                {
                                    v23 /* !! */  = (CallSite)var26_17;
lbl132:
                                    // 2 sources

                                    if (v22 > v23 /* !! */ ) break block39;
                                }
                                v26 = 0L;
                                break block44;
                            }
                            v22 = var27_19.size();
                        }
                        v26 = v22;
                    }
                    v20.N = v21 + v26;
                    var18_11.O = var25_16;
                }
                try {
                    v27 = var30_23;
                    if (var17_10 == false) break block40;
                }
                catch (CancellationException v28) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v28, (long)3497021976608339037L, (long)var3_2);
                    }
                    catch (CancellationException v29) {
                        throw ZkmStringPool.a("r", (Object)v29, (long)3497021976608339037L, (long)var3_2);
                    }
                }
                {
                    if (v27 != null) break block41;
                }
                return null;
            }
            v27 = var30_23;
        }
        v30 = new Object[2];
        v30[1] = var13_8;
        v30[0] = v27;
        v31 = ZkmStringPool.a("r", (Object)v30, (long)3505557857491427713L, (long)var3_2);
        return v31;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static VectorHelper15 a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        LongState22 longState22;
        long l5;
        VectorHelper11 vectorHelper11;
        block16: {
            long l6;
            block17: {
                VectorHelper11 vectorHelper112;
                CallSite callSite2;
                block15: {
                    vectorHelper11 = (VectorHelper11)objectArray[0];
                    l5 = (Long)objectArray[1];
                    longState22 = (LongState22)objectArray[2];
                    long l7 = l5 = e ^ l5;
                    long l8 = l7 ^ 0x11A9709D3684L;
                    l4 = l7 ^ 0x2522CBF00A04L;
                    l6 = l7 ^ 0x736D97B05D8BL;
                    l3 = l7 ^ 0x10768A23CE66L;
                    l2 = l7 ^ 0x40A6CFC8B6DFL;
                    l = l7 ^ 0x615A0EA1850EL;
                    callSite2 = ZkmStringPool.a("r", (long)8193650922224957915L, (long)l5);
                    try {
                        vectorHelper112 = vectorHelper11;
                        if (callSite2 != false) break block15;
                    }
                    catch (CancellationException cancellationException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)8278934314093196862L, (long)l5);
                        }
                        catch (CancellationException cancellationException2) {
                            throw ZkmStringPool.a("r", (Object)cancellationException2, (long)8278934314093196862L, (long)l5);
                        }
                    }
                    {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l8;
                        objectArray2[0] = vectorHelper112;
                        if (ZkmStringPool.a("r", (Object)objectArray2, (long)8279217820323738503L, (long)l5) == false) return null;
                    }
                    vectorHelper112 = vectorHelper11;
                }
                try {
                    callSite = ZkmStringPool.a("\u00fd", (Object)vectorHelper112, (long)8257741594032435820L, (long)l5);
                    if (callSite2 != false) break block16;
                }
                catch (CancellationException cancellationException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)cancellationException, (long)8278934314093196862L, (long)l5);
                    }
                    catch (CancellationException cancellationException3) {
                        throw ZkmStringPool.a("r", (Object)cancellationException3, (long)8278934314093196862L, (long)l5);
                    }
                }
                {
                    if (callSite != null) break block17;
                    return null;
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8127283983883193163L, (long)l5);
            objectArray3[0] = l6;
            callSite = ZkmStringPool.a("r", (Object)objectArray3, (long)8124585209073356440L, (long)l5);
        }
        CallSite callSite3 = callSite;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = (int)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8246512922701244191L, (long)l5);
        objectArray4[2] = l2;
        objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8257741594032435820L, (long)l5);
        objectArray4[0] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8332474474806120478L, (long)l5);
        CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray4, (long)8085660108106328540L, (long)l5);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8312326014833172695L, (long)l5);
        objectArray5[1] = l;
        objectArray5[0] = longState22;
        CallSite callSite5 = ZkmStringPool.a("r", (Object)objectArray5, (long)8267365531032425761L, (long)l5);
        Object[] objectArray6 = new Object[6];
        objectArray6[5] = (int)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8246512922701244191L, (long)l5);
        objectArray6[4] = (int)(ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8208487216335524316L, (long)l5) + true);
        objectArray6[3] = callSite5;
        objectArray6[2] = l3;
        objectArray6[1] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)8224385704127073640L, (long)l5);
        objectArray6[0] = callSite4;
        CallSite callSite6 = ZkmStringPool.a("r", (Object)objectArray6, (long)8099175995622523203L, (long)l5);
        try {
            if (l5 >= 0L && callSite6 == null) {
                return null;
            }
        }
        catch (CancellationException cancellationException) {
            throw ZkmStringPool.a("r", (Object)cancellationException, (long)8278934314093196862L, (long)l5);
        }
        try {
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = callSite6;
            objectArray7[2] = callSite3;
            objectArray7[1] = vectorHelper11;
            objectArray7[0] = l4;
            if (ZkmStringPool.a("r", (Object)objectArray7, (long)8326205530994291518L, (long)l5) == false) return null;
            CallSite callSite7 = callSite6;
            return callSite7;
        }
        catch (CancellationException cancellationException) {
            throw ZkmStringPool.a("r", (Object)cancellationException, (long)8278934314093196862L, (long)l5);
        }
    }

    public static VectorHelper15 b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        Vec3 vec33 = (Vec3)objectArray[3];
        Vec3 vec34 = (Vec3)objectArray[4];
        int n = (Integer)objectArray[5];
        int n2 = (Integer)objectArray[6];
        long l2 = l = e ^ l;
        long l3 = l2 ^ 0x6042C493CFC1L;
        long l4 = l2 ^ 0x30928178B778L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n2;
        objectArray2[2] = l4;
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = n2;
        objectArray3[4] = n + 1;
        objectArray3[3] = vec34;
        objectArray3[2] = l3;
        objectArray3[1] = vec33;
        objectArray3[0] = ZkmStringPool.a("r", (Object)objectArray2, (long)8183455258270853243L, (long)l);
        return ZkmStringPool.a("r", (Object)objectArray3, (long)8196970907617689828L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] var0) {
        block14: {
            block15: {
                block13: {
                    var4_1 = (Long)var0[0];
                    var2_2 = (VectorHelper11)var0[1];
                    var1_3 = (Vec3)var0[2];
                    var3_4 = (VectorHelper15)var0[3];
                    var4_1 = ClientHelper.e ^ var4_1;
                    v0 = new Object[3];
                    v0[2] = ZkmStringPool.a("\u00fd", (Object)var3_4, (long)-6949992160779263015L, (long)var4_1);
                    v0[1] = var1_3;
                    v0[0] = ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7148082037414485686L, (long)var4_1);
                    var7_5 = ZkmStringPool.a("r", (Object)v0, (long)-7001020041444660670L, (long)var4_1);
                    var6_6 = ZkmStringPool.a("r", (long)-7095866845459136846L, (long)var4_1);
                    try {
                        cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)var7_5, (long)-7193784980105704820L, (long)var4_1) - ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7063270057809707179L, (long)var4_1);
                        v1 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                        if (var6_6 == false) break block13;
                    }
                    catch (CancellationException v2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v2, (long)-7190086142242268947L, (long)var4_1);
                        }
                        catch (CancellationException v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-7190086142242268947L, (long)var4_1);
                        }
                    }
                    {
                        if (v1 > 0) break block14;
                    }
                    cfr_temp_1 = ZkmStringPool.a("\u00fd", (Object)var7_5, (long)-6939383529850602521L, (long)var4_1) - ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7198504174379681998L, (long)var4_1);
                    v1 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                }
                try {
                    v4 = var6_6;
                    if (var4_1 > 0L) {
                        if (v4 == false) break block15;
                    }
                    ** GOTO lbl44
                }
                catch (CancellationException v5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-7190086142242268947L, (long)var4_1);
                    }
                    catch (CancellationException v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-7190086142242268947L, (long)var4_1);
                    }
                }
                {
                    if (v1 < 0) break block14;
                }
                cfr_temp_2 = ZkmStringPool.a("\u00fd", (Object)var7_5, (long)-6939383529850602521L, (long)var4_1) - ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7318574362532210835L, (long)var4_1);
                v1 = cfr_temp_2 == 0 ? 0 : (cfr_temp_2 < 0 ? -1 : 1);
            }
            try {
                v4 = var6_6;
lbl44:
                // 2 sources

                if (v4 == false) return (boolean)v1;
                if (v1 > 0) break block14;
            }
            catch (CancellationException v7) {
                throw ZkmStringPool.a("r", (Object)v7, (long)-7190086142242268947L, (long)var4_1);
            }
            v1 = (reference)true;
            return (boolean)v1;
        }
        v1 = (reference)false;
        return (boolean)v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(Object[] var0) {
        block90: {
            block89: {
                block88: {
                    block87: {
                        block86: {
                            block85: {
                                block84: {
                                    block83: {
                                        block82: {
                                            block81: {
                                                block80: {
                                                    block79: {
                                                        block78: {
                                                            block77: {
                                                                var1_1 = (VectorHelper11)var0[0];
                                                                var2_2 = (Long)var0[1];
                                                                var2_2 = ClientHelper.e ^ var2_2;
                                                                var4_3 = ZkmStringPool.a("r", (long)-6843678986220699086L, (long)var2_2);
                                                                try {
                                                                    v0 = var1_1;
                                                                    if (var4_3 == false) break block77;
                                                                    if (v0 == null) return false;
                                                                }
                                                                catch (CancellationException v1) {
                                                                    throw ZkmStringPool.a("r", (Object)v1, (long)-6865849558096812947L, (long)var2_2);
                                                                }
                                                                v0 = var1_1;
                                                            }
                                                            try {
                                                                v2 = ZkmStringPool.a("\u00fd", (Object)v0, (long)-6777405401700187571L, (long)var2_2);
                                                                v3 = var4_3;
                                                                if (var2_2 > 0L) {
                                                                    if (v3 == false) break block78;
                                                                }
                                                                ** GOTO lbl32
                                                            }
                                                            catch (CancellationException v4) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v4, (long)-6865849558096812947L, (long)var2_2);
                                                                }
                                                                catch (CancellationException v5) {
                                                                    throw ZkmStringPool.a("r", (Object)v5, (long)-6865849558096812947L, (long)var2_2);
                                                                }
                                                            }
                                                            {
                                                                if (v2 == null) return false;
                                                            }
                                                            v2 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6773109815825382405L, (long)var2_2);
                                                        }
                                                        try {
                                                            v3 = var4_3;
lbl32:
                                                            // 2 sources

                                                            if (var2_2 > 0L) {
                                                                if (v3 == false) break block79;
                                                            }
                                                            ** GOTO lbl46
                                                        }
                                                        catch (CancellationException v6) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v6, (long)-6865849558096812947L, (long)var2_2);
                                                            }
                                                            catch (CancellationException v7) {
                                                                throw ZkmStringPool.a("r", (Object)v7, (long)-6865849558096812947L, (long)var2_2);
                                                            }
                                                        }
                                                        {
                                                            if (v2 == null) return false;
                                                        }
                                                        v2 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6885484963567280325L, (long)var2_2);
                                                    }
                                                    try {
                                                        v3 = var4_3;
lbl46:
                                                        // 2 sources

                                                        if (var2_2 >= 0L) {
                                                            if (v3 == false) break block80;
                                                        }
                                                        ** GOTO lbl60
                                                    }
                                                    catch (CancellationException v8) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v8, (long)-6865849558096812947L, (long)var2_2);
                                                        }
                                                        catch (CancellationException v9) {
                                                            throw ZkmStringPool.a("r", (Object)v9, (long)-6865849558096812947L, (long)var2_2);
                                                        }
                                                    }
                                                    {
                                                        if (v2 == null) return false;
                                                    }
                                                    v2 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6843108954674662780L, (long)var2_2);
                                                }
                                                try {
                                                    v3 = var4_3;
lbl60:
                                                    // 2 sources

                                                    if (v3 == false) break block81;
                                                }
                                                catch (CancellationException v10) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v10, (long)-6865849558096812947L, (long)var2_2);
                                                    }
                                                    catch (CancellationException v11) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v11, (long)-6865849558096812947L, (long)var2_2);
                                                        }
                                                        catch (CancellationException v12) {
                                                            throw ZkmStringPool.a("r", (Object)v12, (long)-6865849558096812947L, (long)var2_2);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (v2 == null) return false;
                                                    v13 = var1_1;
                                                    v14 = var4_3;
                                                    if (var2_2 < 0L) ** GOTO lbl83
                                                    if (v14 == false) break block82;
                                                }
                                                v2 = ZkmStringPool.a("\u00fd", (Object)v13, (long)-6895893070061888054L, (long)var2_2);
                                            }
                                            if (v2 == null) return false;
                                            v13 = var1_1;
                                        }
                                        try {
                                            if (var2_2 < 0L) break block83;
                                            v14 = var4_3;
lbl83:
                                            // 2 sources

                                            if (v14 == false) break block83;
                                        }
                                        catch (CancellationException v15) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v15, (long)-6865849558096812947L, (long)var2_2);
                                            }
                                            catch (CancellationException v16) {
                                                throw ZkmStringPool.a("r", (Object)v16, (long)-6865849558096812947L, (long)var2_2);
                                            }
                                        }
                                        {
                                            if (ZkmStringPool.a("\u00fd", (Object)v13, (long)-6729823254034736872L, (long)var2_2) == null) return false;
                                        }
                                        v13 = var1_1;
                                    }
                                    try {
                                        v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v13, (long)-6649191620525735025L, (long)var2_2);
                                        v18 = var4_3;
                                        if (var2_2 >= 0L) {
                                            if (v18 == false) break block84;
                                        }
                                        ** GOTO lbl110
                                    }
                                    catch (CancellationException v19) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v19, (long)-6865849558096812947L, (long)var2_2);
                                        }
                                        catch (CancellationException v20) {
                                            throw ZkmStringPool.a("r", (Object)v20, (long)-6865849558096812947L, (long)var2_2);
                                        }
                                    }
                                    {
                                        if (v17 /* !! */  < 0) return false;
                                    }
                                    v17 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6907876283942013620L, (long)var2_2);
                                }
                                try {
                                    v18 = var4_3;
lbl110:
                                    // 2 sources

                                    if (var2_2 >= 0L) {
                                        if (v18 == false) break block85;
                                    }
                                    ** GOTO lbl125
                                }
                                catch (CancellationException v21) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v21, (long)-6865849558096812947L, (long)var2_2);
                                    }
                                    catch (CancellationException v22) {
                                        throw ZkmStringPool.a("r", (Object)v22, (long)-6865849558096812947L, (long)var2_2);
                                    }
                                }
                                {
                                    if (v17 /* !! */  < 2) return false;
                                }
                                cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6874197154122724430L, (long)var2_2) - 0.25;
                                v17 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                            }
                            try {
                                v18 = var4_3;
lbl125:
                                // 2 sources

                                if (var2_2 > 0L) {
                                    if (v18 == false) break block86;
                                }
                                ** GOTO lbl140
                            }
                            catch (CancellationException v23) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v23, (long)-6865849558096812947L, (long)var2_2);
                                }
                                catch (CancellationException v24) {
                                    throw ZkmStringPool.a("r", (Object)v24, (long)-6865849558096812947L, (long)var2_2);
                                }
                            }
                            {
                                if (v17 /* !! */  < 0) return false;
                            }
                            cfr_temp_1 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6417902220069458963L, (long)var2_2) - ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6874197154122724430L, (long)var2_2);
                            v17 /* !! */  = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                        }
                        try {
                            v18 = var4_3;
lbl140:
                            // 2 sources

                            if (var2_2 > 0L) {
                                if (v18 == false) break block87;
                            }
                            ** GOTO lbl155
                        }
                        catch (CancellationException v25) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v25, (long)-6865849558096812947L, (long)var2_2);
                            }
                            catch (CancellationException v26) {
                                throw ZkmStringPool.a("r", (Object)v26, (long)-6865849558096812947L, (long)var2_2);
                            }
                        }
                        {
                            if (v17 /* !! */  < 0) return false;
                        }
                        cfr_temp_2 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6811116344118590507L, (long)var2_2) - 0.0;
                        v17 /* !! */  = cfr_temp_2 == 0 ? 0 : (cfr_temp_2 > 0 ? 1 : -1);
                    }
                    try {
                        v18 = var4_3;
lbl155:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v18 == false) break block88;
                        }
                        ** GOTO lbl169
                    }
                    catch (CancellationException v27) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v27, (long)-6865849558096812947L, (long)var2_2);
                        }
                        catch (CancellationException v28) {
                            throw ZkmStringPool.a("r", (Object)v28, (long)-6865849558096812947L, (long)var2_2);
                        }
                    }
                    {
                        if (v17 /* !! */  < 0) return false;
                    }
                    v17 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6888492950582561446L, (long)var2_2);
                }
                try {
                    v18 = var4_3;
lbl169:
                    // 2 sources

                    if (var2_2 > 0L) {
                        if (v18 == false) break block89;
                    }
                    ** GOTO lbl183
                }
                catch (CancellationException v29) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v29, (long)-6865849558096812947L, (long)var2_2);
                    }
                    catch (CancellationException v30) {
                        throw ZkmStringPool.a("r", (Object)v30, (long)-6865849558096812947L, (long)var2_2);
                    }
                }
                {
                    if (v17 /* !! */  < 0) return false;
                }
                v17 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6691328316540821743L, (long)var2_2);
            }
            try {
                v18 = var4_3;
lbl183:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v18 == false) break block90;
                }
                ** GOTO lbl198
            }
            catch (CancellationException v31) {
                try {
                    throw ZkmStringPool.a("r", (Object)v31, (long)-6865849558096812947L, (long)var2_2);
                }
                catch (CancellationException v32) {
                    throw ZkmStringPool.a("r", (Object)v32, (long)-6865849558096812947L, (long)var2_2);
                }
            }
            {
                if (v17 /* !! */  < 0) return false;
            }
            cfr_temp_3 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)-6672137617674715699L, (long)var2_2) - 0.0;
            v17 /* !! */  = cfr_temp_3 == 0 ? 0 : (cfr_temp_3 > 0 ? 1 : -1);
        }
        try {
            v18 = var4_3;
lbl198:
            // 2 sources

            if (v18 == false) return (boolean)v17 /* !! */ ;
            if (v17 /* !! */  < 0) return false;
            return (boolean)1;
        }
        catch (CancellationException v33) {
            throw ZkmStringPool.a("r", (Object)v33, (long)-6865849558096812947L, (long)var2_2);
        }
    }

    private static LongState22 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        VectorHelper11 vectorHelper11 = (VectorHelper11)objectArray[1];
        LongState22 longState22 = (LongState22)objectArray[2];
        l = e ^ l;
        return ZkmStringPool.a("\u00fd", (Object)longState22, (Object)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)5853281419532774614L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)5965206422434401378L, (long)l), (long)5835043042695855227L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List a(Object[] objectArray) {
        CallSite callSite;
        block39: {
            VectorHelper11 vectorHelper11 = (VectorHelper11)objectArray[0];
            long l = (Long)objectArray[1];
            Vec3 vec3 = (Vec3)objectArray[2];
            ClientAccessor17 clientAccessor17 = (ClientAccessor17)objectArray[3];
            long l2 = l = e ^ l;
            long l3 = l2 ^ 0x6FB0ACF54977L;
            long l4 = l2 ^ 0x480E2961DC03L;
            long l5 = l2 ^ 0x2A288B3F5311L;
            long l6 = l2 ^ 0x4A12CEDF80FFL;
            long l7 = l2 ^ 0x2BE96E4F5580L;
            long l8 = l2 ^ 0x27BEB720BAE7L;
            long l9 = l2 ^ 0x555B632280BL;
            long l10 = l2 ^ 0x5B32234E3883L;
            long l11 = l2 ^ 0x7ACEE2270B52L;
            ClientHelper12 clientHelper12 = new ClientHelper12();
            CallSite callSite2 = ZkmStringPool.a("r", (long)-213514723641467331L, (long)l);
            try {
                if (ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-20692572921585792L, (long)l) != false) {
                    return List.of();
                }
            }
            catch (CancellationException cancellationException) {
                throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
            }
            CallSite callSite3 = ZkmStringPool.a("r", (Object)new Object[0], (long)-17889465271893356L, (long)l);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l4;
            objectArray2[1] = (double)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-183202275571916838L, (long)l);
            objectArray2[0] = vec3;
            CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray2, (long)-235906939467117077L, (long)l);
            block28: for (int i = 2; i <= ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-275453658622056125L, (long)l); ++i) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l7;
                ZkmStringPool.a("r", (Object)objectArray3, (long)-271216915379802585L, (long)l);
                do {
                    CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-269104868673175099L, (long)l);
                    HashSet<CallSite> hashSet = new HashSet<CallSite>();
                    double[] dArray = a;
                    int n = dArray.length;
                    int n2 = 0;
                    block30: while (true) {
                        int n3 = n2;
                        Object object = n;
                        block31: while (n3 < object) {
                            CallSite callSite6;
                            block40: {
                                double d = dArray[n2];
                                Object[] objectArray4 = new Object[3];
                                objectArray4[2] = d;
                                objectArray4[1] = l8;
                                objectArray4[0] = i;
                                CallSite callSite7 = ZkmStringPool.a("r", (Object)objectArray4, (long)-229096921292656506L, (long)l);
                                callSite = callSite4;
                                if (callSite2 == false) break block39;
                                Iterator iterator = callSite.iterator();
                                block32: while (true) {
                                    boolean bl = iterator.hasNext();
                                    block33: while (bl) {
                                        CallSite callSite8;
                                        CallSite callSite9;
                                        Vec3 vec32;
                                        block41: {
                                            Vec3 vec33 = (Vec3)iterator.next();
                                            vec32 = callSite5.add(vec33);
                                            Object[] objectArray5 = new Object[5];
                                            objectArray5[4] = callSite7;
                                            objectArray5[3] = vec32;
                                            objectArray5[2] = vec3;
                                            objectArray5[1] = l6;
                                            objectArray5[0] = vectorHelper11;
                                            callSite9 = ZkmStringPool.a("r", (Object)objectArray5, (long)-168595548487238924L, (long)l);
                                            try {
                                                callSite6 = callSite2;
                                                if (l <= 0L) continue block30;
                                                if (callSite6 == false) break block40;
                                            }
                                            catch (CancellationException cancellationException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                }
                                                catch (CancellationException cancellationException2) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)cancellationException2, (long)-236239479426795422L, (long)l);
                                                    }
                                                    catch (CancellationException cancellationException3) {
                                                        throw ZkmStringPool.a("r", (Object)cancellationException3, (long)-236239479426795422L, (long)l);
                                                    }
                                                }
                                            }
                                            {
                                                if (callSite3 == null) break block41;
                                            }
                                            ++((LongState5)((Object)callSite3)).f;
                                            ((LongState5)((Object)callSite3)).g += (long)callSite9.size();
                                        }
                                        Iterator iterator2 = callSite9.iterator();
                                        block34: while (true) {
                                            Object object2 = iterator2.hasNext();
                                            while (object2) {
                                                block46: {
                                                    block47: {
                                                        CallSite callSite10;
                                                        CallSite callSite11;
                                                        block48: {
                                                            long l12;
                                                            block44: {
                                                                block45: {
                                                                    double d2;
                                                                    block43: {
                                                                        double d3;
                                                                        block42: {
                                                                            d2 = (Double)iterator2.next();
                                                                            double d4 = d2 - (ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-245765751665207363L, (long)l) - 1.5);
                                                                            n3 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                                                            object = callSite2;
                                                                            if (l <= 0L) continue block31;
                                                                            if (object == 0) continue block33;
                                                                            try {
                                                                                object = callSite2;
                                                                                if (l < 0L) continue block31;
                                                                                if (object == 0) break block42;
                                                                                if (n3 < 0) continue block34;
                                                                            }
                                                                            catch (CancellationException cancellationException) {
                                                                                throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                                            }
                                                                            double d5 = d2 - (ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-369250454890350622L, (long)l) + 1.5);
                                                                            d3 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                                                        }
                                                                        if (d3 > 0) continue block34;
                                                                        try {
                                                                            if (callSite3 == null) break block43;
                                                                        }
                                                                        catch (CancellationException cancellationException) {
                                                                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                                        }
                                                                        ++((LongState5)((Object)callSite3)).h;
                                                                    }
                                                                    Vec3 vec34 = vec32.add(vec3.scale(d2));
                                                                    Vec3 vec35 = vec34.subtract((Vec3)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-144397797488943550L, (long)l)).subtract((Vec3)ZkmStringPool.a("\u00fd", (Object)callSite7, (long)-235764178886760814L, (long)l)).scale(1.0 / ZkmStringPool.a("\u00fd", (Object)callSite7, (long)-362478648301700786L, (long)l));
                                                                    Vec3 vec36 = vec35.subtract((Vec3)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-140108809001623564L, (long)l));
                                                                    try {
                                                                        if (Math.abs(vec36.length() - 1.5) > 1.0E-6) {
                                                                            continue block34;
                                                                        }
                                                                    }
                                                                    catch (CancellationException cancellationException) {
                                                                        throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                                    }
                                                                    Object[] objectArray6 = new Object[3];
                                                                    objectArray6[2] = ZkmStringPool.a("r", (Object)new Object[]{vec36}, (long)-211402312893024798L, (long)l);
                                                                    objectArray6[1] = vectorHelper11;
                                                                    objectArray6[0] = l3;
                                                                    callSite11 = ZkmStringPool.a("r", (Object)objectArray6, (long)-235051772667628980L, (long)l);
                                                                    try {
                                                                        if (l > 0L && hashSet.add(callSite11)) break block44;
                                                                    }
                                                                    catch (CancellationException cancellationException) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                                        }
                                                                        catch (CancellationException cancellationException4) {
                                                                            throw ZkmStringPool.a("r", (Object)cancellationException4, (long)-236239479426795422L, (long)l);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (l <= 0L) break block45;
                                                                        if (callSite3 == null) continue block34;
                                                                    }
                                                                    ++((LongState5)((Object)callSite3)).m;
                                                                }
                                                                object2 = callSite2;
                                                                if (l <= 0L) continue;
                                                                if (object2) continue block34;
                                                            }
                                                            Object[] objectArray7 = new Object[3];
                                                            objectArray7[2] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-140108809001623564L, (long)l);
                                                            objectArray7[1] = l11;
                                                            objectArray7[0] = callSite11;
                                                            CallSite callSite12 = ZkmStringPool.a("r", (Object)objectArray7, (long)-223052765570950275L, (long)l);
                                                            try {
                                                                l12 = callSite3 != null ? System.nanoTime() : 0L;
                                                            }
                                                            catch (CancellationException cancellationException) {
                                                                throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                            }
                                                            long l13 = l12;
                                                            Object[] objectArray8 = new Object[4];
                                                            objectArray8[3] = (int)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-275453658622056125L, (long)l);
                                                            objectArray8[2] = l10;
                                                            objectArray8[1] = callSite12;
                                                            objectArray8[0] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-144397797488943550L, (long)l);
                                                            callSite10 = ZkmStringPool.a("r", (Object)objectArray8, (long)-114258414841895040L, (long)l);
                                                            try {
                                                                callSite8 = callSite2;
                                                                if (l <= 0L) break block46;
                                                                if (callSite8 == false) break block47;
                                                            }
                                                            catch (CancellationException cancellationException) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)cancellationException, (long)-236239479426795422L, (long)l);
                                                                }
                                                                catch (CancellationException cancellationException5) {
                                                                    throw ZkmStringPool.a("r", (Object)cancellationException5, (long)-236239479426795422L, (long)l);
                                                                }
                                                            }
                                                            {
                                                                if (callSite3 == null) break block48;
                                                            }
                                                            ++((LongState5)((Object)callSite3)).j;
                                                            ((LongState5)((Object)callSite3)).k += System.nanoTime() - l13;
                                                            ((LongState5)((Object)callSite3)).i.add(callSite11);
                                                        }
                                                        Object[] objectArray9 = new Object[8];
                                                        objectArray9[7] = clientAccessor17;
                                                        objectArray9[6] = clientHelper12;
                                                        objectArray9[5] = i;
                                                        objectArray9[4] = callSite10;
                                                        objectArray9[3] = callSite11;
                                                        objectArray9[2] = vec3;
                                                        objectArray9[1] = l9;
                                                        objectArray9[0] = vectorHelper11;
                                                        ZkmStringPool.a("r", (Object)objectArray9, (long)-369222836186585242L, (long)l);
                                                    }
                                                    callSite8 = callSite2;
                                                }
                                                if (l < 0L) continue block32;
                                                if (callSite8 == false) break block34;
                                                continue block34;
                                            }
                                            break;
                                        }
                                        callSite8 = callSite2;
                                        if (callSite8 != false) continue block32;
                                    }
                                    break;
                                }
                                if (l >= 0L) {
                                    ++n2;
                                }
                            }
                            callSite6 = callSite2;
                            if (callSite6 != false) continue block30;
                        }
                        break;
                    }
                    if (callSite2 != false) continue block28;
                } while (l <= 0L);
            }
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l5;
            callSite = ZkmStringPool.a("\u00fd", (Object)clientHelper12, (Object)objectArray10, (long)-282712868659511597L, (long)l);
        }
        return callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List b(Object[] objectArray) {
        CallSite callSite;
        block13: {
            ClientHelper12 clientHelper12;
            int n;
            VectorHelper11 vectorHelper11 = (VectorHelper11)objectArray[0];
            long l = (Long)objectArray[1];
            Vec3 vec3 = (Vec3)objectArray[2];
            ClientAccessor17 clientAccessor17 = (ClientAccessor17)objectArray[3];
            long l2 = l = e ^ l;
            long l3 = l2 ^ 0x6E70E8276374L;
            long l4 = l2 ^ 0x6FB10D5765E5L;
            long l5 = l2 ^ 0x410DD52A186EL;
            long l6 = l2 ^ 0x1F6A405608E6L;
            long l7 = l2 ^ 0x1E45A771F92EL;
            ClientHelper12 clientHelper122 = new ClientHelper12();
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (int)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3726693493337745114L, (long)l);
            objectArray2[2] = l6;
            objectArray2[1] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3701892961775399851L, (long)l);
            objectArray2[0] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3631103410586341849L, (long)l);
            CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray2, (long)-3598562143715731483L, (long)l);
            CallSite callSite3 = ZkmStringPool.a("r", (long)-3491154105200834590L, (long)l);
            int n2 = n = Math.max(1, (int)(ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3471368840282296347L, (long)l) + true));
            block8: while (n2 <= ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3726693493337745114L, (long)l)) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                ZkmStringPool.a("r", (Object)objectArray3, (long)-3721884245989417406L, (long)l);
                clientHelper12 = callSite2.get(n2 - 1);
                do {
                    CallSite callSite4;
                    block14: {
                        block15: {
                            block16: {
                                Vec3 vec32 = (Vec3)clientHelper12;
                                callSite = callSite2;
                                Object object = callSite3;
                                if (l > 0L) {
                                    if (object != false) break block13;
                                    object = n2;
                                }
                                Vec3 vec33 = (Vec3)callSite.get((int)object);
                                CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3736097817791270496L, (long)l);
                                Object[] objectArray4 = new Object[5];
                                objectArray4[4] = vec33;
                                objectArray4[3] = vec32;
                                objectArray4[2] = vec3;
                                objectArray4[1] = l7;
                                Object[] objectArray5 = objectArray4;
                                objectArray4[0] = callSite5;
                                long l8 = -3512600177418031206L;
                                long l9 = l;
                                if (l > 0L) {
                                    if (ZkmStringPool.a("r", (Object)objectArray5, (long)l8, (long)l9) > ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)-3670320617847640129L, (long)l) + 0.75) {
                                        CallSite callSite6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-3484319396725820687L, (long)l);
                                        try {
                                            callSite4 = callSite3;
                                            if (l < 0L) break block14;
                                            if (callSite4 != false) break block15;
                                        }
                                        catch (CancellationException cancellationException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)cancellationException, (long)-3684523759276947449L, (long)l);
                                            }
                                            catch (CancellationException cancellationException2) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)cancellationException2, (long)-3684523759276947449L, (long)l);
                                                }
                                                catch (CancellationException cancellationException3) {
                                                    throw ZkmStringPool.a("r", (Object)cancellationException3, (long)-3684523759276947449L, (long)l);
                                                }
                                            }
                                        }
                                        {
                                            if (callSite6 == null) break block16;
                                            ++((LongState5)((Object)callSite6)).l;
                                            if (callSite3 == false) break block16;
                                        }
                                    }
                                    Object[] objectArray6 = new Object[8];
                                    objectArray6[7] = clientAccessor17;
                                    objectArray6[6] = clientHelper122;
                                    objectArray6[5] = n2;
                                    objectArray6[4] = callSite2;
                                    objectArray6[3] = null;
                                    objectArray6[2] = vec3;
                                    objectArray6[1] = l5;
                                    objectArray5 = objectArray6;
                                    objectArray6[0] = vectorHelper11;
                                    l8 = -3853667785729452285L;
                                    l9 = l;
                                }
                                ZkmStringPool.a("r", (Object)objectArray5, (long)l8, (long)l9);
                            }
                            ++n2;
                        }
                        callSite4 = callSite3;
                    }
                    if (callSite4 == false) continue block8;
                    clientHelper12 = clientHelper122;
                } while (l < 0L);
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l3;
            callSite = ZkmStringPool.a("\u00fd", (Object)clientHelper12, (Object)objectArray7, (long)-3713536215593120074L, (long)l);
        }
        return callSite;
    }

    private static int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        VectorHelper11 vectorHelper11 = (VectorHelper11)objectArray[1];
        long l2 = (l = e ^ l) ^ 0x31C789934E50L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7138956458472200336L, (long)l);
        objectArray2[0] = l2;
        Vec3 vec3 = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7044944501425429570L, (long)l).add(ZkmStringPool.a("r", (Object)objectArray2, (long)7141320986042228035L, (long)l).scale((double)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7451048989408782949L, (long)l)));
        double d = vec3.distanceTo((Vec3)ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7059851544558608051L, (long)l));
        int n = Math.max(4, (int)Math.ceil(d / 3.0));
        return Math.min((int)(ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7037504874663490756L, (long)l) - ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7075477206387950087L, (long)l) - true), Math.min(0, n));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] var0) {
        block84: {
            block109: {
                block89: {
                    block82: {
                        block83: {
                            var4_1 = (VectorHelper11)var0[0];
                            var5_2 = (Long)var0[1];
                            var7_3 = (Vec3)var0[2];
                            var1_4 = (LongState22)var0[3];
                            var3_5 = (List)var0[4];
                            var9_6 = (Integer)var0[5];
                            var8_7 = (ClientHelper12)var0[6];
                            var2_8 = (ClientAccessor17)var0[7];
                            v0 = var5_2 = ClientHelper.e ^ var5_2;
                            var10_9 = v0 ^ 85581875148777L;
                            var12_10 = v0 ^ 99786902814180L;
                            var14_11 = v0 ^ 48170575236326L;
                            var16_12 = v0 ^ 12939107801436L;
                            var18_13 = v0 ^ 101615782049164L;
                            var20_14 = v0 ^ 114059582908598L;
                            var22_15 = v0 ^ 36536631713055L;
                            v1 = new Object[2];
                            v1[1] = var4_1;
                            v1[0] = var18_13;
                            var25_16 = Math.min((int)ZkmStringPool.a("r", (Object)v1, (long)3661539484440185616L, (long)var5_2), var9_6 - ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3704874914988610396L, (long)var5_2) - 1);
                            var26_17 = (Vec3)var3_5.get(var9_6 - 1);
                            var27_18 = (Vec3)var3_5.get(var9_6);
                            var24_19 = ZkmStringPool.a("r", (long)3590865684213207777L, (long)var5_2);
                            var28_20 = ZkmStringPool.a("r", (Object)new Object[]{var9_6}, (long)3710206153199343839L, (long)var5_2);
                            try {
                                v2 = var1_4;
                                if (var24_19 == false) break block82;
                                if (v2 == null) break block83;
                            }
                            catch (CancellationException v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)3487076233902322878L, (long)var5_2);
                            }
                            v2 = var1_4;
                            break block82;
                        }
                        v2 = ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3478857631393795498L, (long)var5_2);
                    }
                    var30_21 = v2;
                    var31_22 = ZkmStringPool.a("r", (Object)new Object[0], (long)3682908264428506696L, (long)var5_2);
                    try {
                        v4 = var31_22 != null ? System.nanoTime() : 0L;
                    }
                    catch (CancellationException v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)3487076233902322878L, (long)var5_2);
                    }
                    var32_23 = v4;
                    v6 = new Object[3];
                    v6[2] = var22_15;
                    v6[1] = 0.15625 + var28_20;
                    v6[0] = 0.15625 + var28_20;
                    var34_24 = ZkmStringPool.a("r", (Object)v6, (long)3472243611477366878L, (long)var5_2);
                    var35_25 = Math.max(0, (int)ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3742683915387391938L, (long)var5_2));
                    block72: while (var35_25 <= var25_16) {
                        v7 = new Object[1];
                        v7[0] = var16_12;
                        ZkmStringPool.a("r", (Object)v7, (long)3521904565862949627L, (long)var5_2);
                        do {
                            block108: {
                                block110: {
                                    block88: {
                                        block87: {
                                            block85: {
                                                block86: {
                                                    var36_26 = ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3704874914988610396L, (long)var5_2) + var35_25 + true;
                                                    try {
                                                        v8 = var24_19;
                                                        if (var5_2 >= 0L) {
                                                            if (v8 == false) break block84;
                                                        }
                                                        ** GOTO lbl75
                                                    }
                                                    catch (CancellationException v9) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v9, (long)3487076233902322878L, (long)var5_2);
                                                        }
                                                        catch (CancellationException v10) {
                                                            throw ZkmStringPool.a("r", (Object)v10, (long)3487076233902322878L, (long)var5_2);
                                                        }
                                                    }
                                                    {
                                                        v8 = var36_26;
lbl75:
                                                        // 2 sources

                                                        if (var5_2 < 0L) break block85;
                                                        v11 /* !! */  = var9_6;
                                                        if (var24_19 == false) break block86;
                                                    }
                                                    if (v8 > v11 /* !! */  && var5_2 >= 0L) break block110;
                                                    v12 = var9_6;
                                                    v11 /* !! */  = (int)var36_26;
                                                }
                                                v8 = v12 - v11 /* !! */ ;
                                            }
                                            var37_27 = v8;
                                            var38_28 = ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3504601505295421416L, (long)var5_2).add(ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3592583605898699351L, (long)var5_2).scale(var35_25));
                                            try {
                                                v13 = var31_22 != null ? System.nanoTime() : 0L;
                                            }
                                            catch (CancellationException v14) {
                                                throw ZkmStringPool.a("r", (Object)v14, (long)3487076233902322878L, (long)var5_2);
                                            }
                                            var39_29 = v13;
                                            v15 = new Object[8];
                                            v15[7] = var34_24;
                                            v15[6] = var38_28;
                                            v15[5] = (int)var37_27;
                                            v15[4] = (double)var28_20;
                                            v15[3] = var27_18;
                                            v15[2] = var26_17;
                                            v15[1] = var4_1;
                                            v15[0] = var10_9;
                                            var41_30 = ZkmStringPool.a("r", (Object)v15, (long)3466055804425760930L, (long)var5_2);
                                            try {
                                                v16 = var31_22;
                                                if (var24_19 == false) break block87;
                                            }
                                            catch (CancellationException v17) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v17, (long)3487076233902322878L, (long)var5_2);
                                                }
                                                catch (CancellationException v18) {
                                                    throw ZkmStringPool.a("r", (Object)v18, (long)3487076233902322878L, (long)var5_2);
                                                }
                                            }
                                            {
                                                if (v16 == null) break block88;
                                            }
                                            ++var31_22.o;
                                            ++var31_22.p;
                                            var31_22.q += System.nanoTime() - var39_29;
                                            v16 = var31_22;
                                        }
                                        v16.r += (long)var41_30.size();
                                    }
                                    var42_31 = var41_30.iterator();
                                    block74: while (true) {
                                        v19 /* !! */  = var42_31.hasNext();
                                        while (v19 /* !! */ ) {
                                            block107: {
                                                block106: {
                                                    block104: {
                                                        block105: {
                                                            block100: {
                                                                block101: {
                                                                    block102: {
                                                                        block103: {
                                                                            block99: {
                                                                                block98: {
                                                                                    block95: {
                                                                                        block96: {
                                                                                            block97: {
                                                                                                block94: {
                                                                                                    block93: {
                                                                                                        block92: {
                                                                                                            block90: {
                                                                                                                block91: {
                                                                                                                    var43_32 = (VectorHelper13)var42_31.next();
                                                                                                                    try {
                                                                                                                        v20 = var31_22;
                                                                                                                        v21 = var24_19;
                                                                                                                        if (var5_2 >= 0L && var5_2 > 0L) {
                                                                                                                            if (v21 == false) break block89;
                                                                                                                        }
                                                                                                                        ** GOTO lbl353
                                                                                                                    }
                                                                                                                    catch (CancellationException v22) {
                                                                                                                        try {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v22, (long)3487076233902322878L, (long)var5_2);
                                                                                                                        }
                                                                                                                        catch (CancellationException v23) {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v23, (long)3487076233902322878L, (long)var5_2);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    {
                                                                                                                        var44_33 = v20 != null ? System.nanoTime() : 0L;
                                                                                                                    }
                                                                                                                    var46_34 = ZkmStringPool.a("\u00fd", (Object)var2_8, (Object)var1_4, (Object)ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3738001695388023337L, (long)var5_2), (int)var35_25, (int)var9_6, (long)3663187995323253814L, (long)var5_2);
                                                                                                                    if (var31_22 != null) {
                                                                                                                        var47_35 = System.nanoTime();
                                                                                                                        ++var31_22.s;
                                                                                                                        var31_22.t += var47_35 - var44_33;
                                                                                                                        var44_33 = var47_35;
                                                                                                                        try {
                                                                                                                            v24 = var46_34;
                                                                                                                            if (var24_19 == false) break block90;
                                                                                                                        }
                                                                                                                        catch (CancellationException v25) {
                                                                                                                            try {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v25, (long)3487076233902322878L, (long)var5_2);
                                                                                                                            }
                                                                                                                            catch (CancellationException v26) {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v26, (long)3487076233902322878L, (long)var5_2);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        {
                                                                                                                            if (v24 != false) break block91;
                                                                                                                        }
                                                                                                                        ++var31_22.u;
                                                                                                                    }
                                                                                                                }
                                                                                                                v24 = var46_34;
                                                                                                            }
                                                                                                            if (v24 == false) continue block74;
                                                                                                            try {
                                                                                                                v27 = new Object[6];
                                                                                                                v27[5] = var9_6 - 1;
                                                                                                                v27[4] = (int)var36_26;
                                                                                                                v27[3] = ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3625451027808399824L, (long)var5_2);
                                                                                                                v27[2] = var14_11;
                                                                                                                v27[1] = var38_28;
                                                                                                                v27[0] = var3_5;
                                                                                                                v28 = ZkmStringPool.a("r", (Object)v27, (long)3667678394194510787L, (long)var5_2) != null;
                                                                                                            }
                                                                                                            catch (CancellationException v29) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v29, (long)3487076233902322878L, (long)var5_2);
                                                                                                            }
                                                                                                            var47_36 = v28;
                                                                                                            try {
                                                                                                                v30 = var31_22;
                                                                                                                if (var5_2 < 0L || var24_19 == false) break block92;
                                                                                                                if (v30 == null) break block93;
                                                                                                            }
                                                                                                            catch (CancellationException v31) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v31, (long)3487076233902322878L, (long)var5_2);
                                                                                                            }
                                                                                                            v30 = var31_22;
                                                                                                        }
                                                                                                        try {
                                                                                                            v30.v += System.nanoTime() - var44_33;
                                                                                                            v32 = var47_36;
                                                                                                            if (var24_19 == false) break block94;
                                                                                                        }
                                                                                                        catch (CancellationException v33) {
                                                                                                            try {
                                                                                                                throw ZkmStringPool.a("r", (Object)v33, (long)3487076233902322878L, (long)var5_2);
                                                                                                            }
                                                                                                            catch (CancellationException v34) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v34, (long)3487076233902322878L, (long)var5_2);
                                                                                                            }
                                                                                                        }
                                                                                                        {
                                                                                                            if (!v32) break block93;
                                                                                                        }
                                                                                                        ++var31_22.w;
                                                                                                    }
                                                                                                    v32 = var47_36;
                                                                                                }
                                                                                                if (v32) continue block74;
                                                                                                v35 = new Object[3];
                                                                                                v35[2] = (double)var28_20;
                                                                                                v35[1] = var20_14;
                                                                                                v35[0] = ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3737471512173779537L, (long)var5_2);
                                                                                                var48_37 = ZkmStringPool.a("r", (Object)v35, (long)3624820960523392766L, (long)var5_2);
                                                                                                var49_38 = ZkmStringPool.a("\u00fd", (Object)var48_37, (Object)var26_17, (Object)var27_18, (long)3721460560808254509L, (long)var5_2);
                                                                                                try {
                                                                                                    if (var5_2 > 0L && ZkmStringPool.a("\u00fd", (Object)var49_38, (long)3683389867932865155L, (long)var5_2) != false) break block95;
                                                                                                }
                                                                                                catch (CancellationException v36) {
                                                                                                    try {
                                                                                                        throw ZkmStringPool.a("r", (Object)v36, (long)3487076233902322878L, (long)var5_2);
                                                                                                    }
                                                                                                    catch (CancellationException v37) {
                                                                                                        throw ZkmStringPool.a("r", (Object)v37, (long)3487076233902322878L, (long)var5_2);
                                                                                                    }
                                                                                                }
                                                                                                {
                                                                                                    if (var5_2 <= 0L) break block96;
                                                                                                    v38 = var31_22;
                                                                                                    if (var24_19 == false) break block97;
                                                                                                }
                                                                                                if (v38 == null) continue block74;
                                                                                                v38 = var31_22;
                                                                                            }
                                                                                            ++v38.x;
                                                                                        }
                                                                                        v19 /* !! */  = var24_19;
                                                                                        if (var5_2 < 0L) continue;
                                                                                        if (v19 /* !! */ ) continue block74;
                                                                                    }
                                                                                    var50_39 = ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3503750627401108761L, (long)var5_2);
                                                                                    v39 = new Object[3];
                                                                                    v39[2] = ZkmStringPool.a("\u00fd", (Object)var49_38, (long)3510369284984834999L, (long)var5_2);
                                                                                    v39[1] = var7_3;
                                                                                    v39[0] = var50_39;
                                                                                    var51_40 = ZkmStringPool.a("r", (Object)v39, (long)3640134171265353233L, (long)var5_2);
                                                                                    try {
                                                                                        cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3738375344773289908L, (long)var5_2) - ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3479872337470954337L, (long)var5_2);
                                                                                        v40 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                                                                        v41 = var24_19;
                                                                                        if (var5_2 > 0L) {
                                                                                            if (v41 == false) break block98;
                                                                                        }
                                                                                        ** GOTO lbl252
                                                                                    }
                                                                                    catch (CancellationException v42) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v42, (long)3487076233902322878L, (long)var5_2);
                                                                                        }
                                                                                        catch (CancellationException v43) {
                                                                                            throw ZkmStringPool.a("r", (Object)v43, (long)3487076233902322878L, (long)var5_2);
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        if (v40 < 0) ** GOTO lbl-1000
                                                                                    }
                                                                                    cfr_temp_1 = ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3738375344773289908L, (long)var5_2) - ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3908007953029413694L, (long)var5_2);
                                                                                    v40 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                                                                                }
                                                                                try {
                                                                                    if (var5_2 < 0L) break block99;
                                                                                    v41 = var24_19;
lbl252:
                                                                                    // 2 sources

                                                                                    if (v41 == false) break block99;
                                                                                }
                                                                                catch (CancellationException v44) {
                                                                                    try {
                                                                                        throw ZkmStringPool.a("r", (Object)v44, (long)3487076233902322878L, (long)var5_2);
                                                                                    }
                                                                                    catch (CancellationException v45) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v45, (long)3487076233902322878L, (long)var5_2);
                                                                                        }
                                                                                        catch (CancellationException v46) {
                                                                                            throw ZkmStringPool.a("r", (Object)v46, (long)3487076233902322878L, (long)var5_2);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                {
                                                                                    if (v40 > 0) ** GOTO lbl-1000
                                                                                    v47 = ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3493017940323133151L, (long)var5_2);
                                                                                    if (var24_19 == false) break block100;
                                                                                }
                                                                                cfr_temp_2 = v47 - ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3578394323976049414L, (long)var5_2);
                                                                                v40 = cfr_temp_2 == 0 ? 0 : (cfr_temp_2 > 0 ? 1 : -1);
                                                                            }
                                                                            try {
                                                                                if (v40 <= 0) break block101;
                                                                            }
                                                                            catch (CancellationException v48) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v48, (long)3487076233902322878L, (long)var5_2);
                                                                                }
                                                                                catch (CancellationException v49) {
                                                                                    throw ZkmStringPool.a("r", (Object)v49, (long)3487076233902322878L, (long)var5_2);
                                                                                }
                                                                            }
lbl-1000:
                                                                            // 3 sources

                                                                            {
                                                                                if (var5_2 <= 0L) break block102;
                                                                                v50 = var31_22;
                                                                                if (var24_19 == false) break block103;
                                                                            }
                                                                            if (v50 == null) continue block74;
                                                                            v50 = var31_22;
                                                                        }
                                                                        ++v50.y;
                                                                    }
                                                                    v19 /* !! */  = var24_19;
                                                                    if (var5_2 < 0L) continue;
                                                                    if (v19 /* !! */ ) continue block74;
                                                                }
                                                                v47 = ZkmStringPool.a("\u00fd", (Object)var48_37, (Object)var26_17, (Object)var27_18, (long)3575880419435738648L, (long)var5_2);
                                                            }
                                                            var52_41 = v47;
                                                            var54_42 = ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3493017940323133151L, (long)var5_2) * 4.0 + (double)var35_25 * 0.35 + (double)var9_6 * 0.02 + Math.max(0.0, 0.25 - var52_41) * 40.0;
                                                            try {
                                                                v51 = ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3655977461424048465L, (long)var5_2);
                                                                if (var5_2 < 0L) break block104;
                                                                v52 = 0.0;
                                                                if (var24_19 == false) break block105;
                                                            }
                                                            catch (CancellationException v53) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v53, (long)3487076233902322878L, (long)var5_2);
                                                                }
                                                                catch (CancellationException v54) {
                                                                    throw ZkmStringPool.a("r", (Object)v54, (long)3487076233902322878L, (long)var5_2);
                                                                }
                                                            }
                                                            {
                                                                if (!(v51 > v52)) break block104;
                                                            }
                                                            v55 = var54_42;
                                                            v52 = Math.abs((double)(ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3738375344773289908L, (long)var5_2) - ZkmStringPool.a("\u00fd", (Object)var4_1, (long)3655977461424048465L, (long)var5_2))) * 0.75;
                                                        }
                                                        v51 = var54_42 = v55 + v52;
                                                    }
                                                    if (var30_21 != null) {
                                                        var54_42 += ZkmStringPool.a("\u00fd", (Object)var30_21, (Object)ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3738001695388023337L, (long)var5_2), (long)3708532736982257511L, (long)var5_2) * 0.05;
                                                    }
                                                    try {
                                                        v56 = var31_22 != null ? System.nanoTime() : 0L;
                                                    }
                                                    catch (CancellationException v57) {
                                                        throw ZkmStringPool.a("r", (Object)v57, (long)3487076233902322878L, (long)var5_2);
                                                    }
                                                    var56_43 = v56;
                                                    try {
                                                        v58 = new Object[2];
                                                        v58[1] = new DataRecord27(var1_4, (LongState22)ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3738001695388023337L, (long)var5_2), var35_25, var9_6, (int)var37_27, (int)var36_26, (Vec3)ZkmStringPool.a("\u00fd", (Object)var49_38, (long)3510369284984834999L, (long)var5_2), (Vec3)ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3737471512173779537L, (long)var5_2), (double)ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3493017940323133151L, (long)var5_2), (double)ZkmStringPool.a("\u00fd", (Object)var51_40, (long)3738375344773289908L, (long)var5_2), (double)var52_41, (double)var54_42, var3_5, var38_28, (Vec3)ZkmStringPool.a("\u00fd", (Object)var43_32, (long)3625451027808399824L, (long)var5_2), var4_1, 0.0, Infinity);
                                                        v58[0] = var12_10;
                                                        ZkmStringPool.a("\u00fd", (Object)var8_7, (Object)v58, (long)3589060163527363491L, (long)var5_2);
                                                        v59 = var31_22;
                                                        if (var24_19 == false) break block106;
                                                    }
                                                    catch (CancellationException v60) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v60, (long)3487076233902322878L, (long)var5_2);
                                                        }
                                                        catch (CancellationException v61) {
                                                            throw ZkmStringPool.a("r", (Object)v61, (long)3487076233902322878L, (long)var5_2);
                                                        }
                                                    }
                                                    {
                                                        if (v59 == null) break block107;
                                                    }
                                                    ++var31_22.z;
                                                    v59 = var31_22;
                                                }
                                                v59.A += System.nanoTime() - var56_43;
                                            }
                                            v62 = var24_19;
                                            if (var5_2 >= 0L) {
                                                if (v62 == false) break block74;
                                                continue block74;
                                            }
                                            break block108;
                                        }
                                        break;
                                    }
                                }
                                ++var35_25;
                                v62 = var24_19;
                            }
                            if (v62 != false) continue block72;
                        } while (var5_2 < 0L);
                    }
                    v20 = var31_22;
                }
                try {
                    v21 = var24_19;
lbl353:
                    // 2 sources

                    if (v21 == false) break block109;
                    if (v20 == null) break block84;
                }
                catch (CancellationException v63) {
                    throw ZkmStringPool.a("r", (Object)v63, (long)3487076233902322878L, (long)var5_2);
                }
                v20 = var31_22;
            }
            v20.n += System.nanoTime() - var32_23;
        }
    }

    /*
     * Exception decompiling
     */
    private static List c(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double a(Object[] objectArray) {
        double d;
        Vec3 vec3;
        Vec3 vec32;
        block7: {
            double d2;
            double d3;
            block5: {
                double d4;
                block6: {
                    Vec3 vec33 = (Vec3)objectArray[0];
                    long l = (Long)objectArray[1];
                    vec32 = (Vec3)objectArray[2];
                    Vec3 vec34 = (Vec3)objectArray[3];
                    l = e ^ l;
                    d4 = vec32.dot(vec32);
                    CallSite callSite = ZkmStringPool.a("r", (long)2971496628519133522L, (long)l);
                    vec3 = vec34.subtract(vec33);
                    try {
                        d3 = d4;
                        d2 = 1.0E-18;
                        if (callSite != false) break block5;
                    }
                    catch (CancellationException cancellationException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)3057377415928180407L, (long)l);
                        }
                        catch (CancellationException cancellationException2) {
                            throw ZkmStringPool.a("r", (Object)cancellationException2, (long)3057377415928180407L, (long)l);
                        }
                    }
                    {
                        if (!(d3 <= d2)) break block6;
                    }
                    d = 0.0;
                    break block7;
                }
                d3 = 0.0;
                d2 = Math.min(1.0, vec3.dot(vec32) / d4);
            }
            d = Math.max(d3, d2);
        }
        double d5 = d;
        return vec3.subtract(vec32.scale(d5)).lengthSqr();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        l = e ^ l;
        ArrayList<Vec3> arrayList = new ArrayList<Vec3>(0);
        arrayList.add(Vec3.ZERO);
        arrayList.add(new Vec3(d * 0.5, 0.0, 0.0));
        CallSite callSite = ZkmStringPool.a("r", (long)-8431426927268085101L, (long)l);
        arrayList.add(new Vec3(-d * 0.5, 0.0, 0.0));
        CallSite callSite2 = callSite;
        arrayList.add(new Vec3(0.0, d2 * 0.5, 0.0));
        arrayList.add(new Vec3(0.0, -d2 * 0.5, 0.0));
        arrayList.add(new Vec3(0.0, 0.0, d * 0.5));
        arrayList.add(new Vec3(0.0, 0.0, -d * 0.5));
        double[] dArray = new double[]{-d, 0.0, d};
        double[] dArray2 = new double[]{-d2, 0.0, d2};
        double[] dArray3 = dArray;
        int n = dArray3.length;
        int n2 = 0;
        block14: while (true) {
            Object object = n2;
            block15: while (object < n) {
                double d3 = dArray3[n2];
                double[] dArray4 = dArray2;
                int n3 = dArray4.length;
                int n4 = 0;
                block16: while (true) {
                    Object object2 = n4;
                    block17: while (object2 < n3) {
                        double d4 = dArray4[n4];
                        double[] dArray5 = dArray;
                        int n5 = dArray5.length;
                        object = 0;
                        CallSite callSite3 = callSite2;
                        block18: while (callSite3 == false) {
                            for (Object object3 = v7800116; object3 < n5; ++object3) {
                                double d5;
                                block20: {
                                    d5 = dArray5[object3];
                                    double d6 = Math.abs(d3) - 1.0E-12;
                                    object2 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                    if (callSite2 != false) continue block17;
                                    try {
                                        callSite3 = callSite2;
                                        if (l <= 0L) continue block18;
                                        if (callSite3 != false) continue;
                                    }
                                    catch (CancellationException cancellationException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)-8526280433865732746L, (long)l);
                                        }
                                        catch (CancellationException cancellationException2) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)cancellationException2, (long)-8526280433865732746L, (long)l);
                                            }
                                            catch (CancellationException cancellationException3) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)cancellationException3, (long)-8526280433865732746L, (long)l);
                                                }
                                                catch (CancellationException cancellationException4) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)cancellationException4, (long)-8526280433865732746L, (long)l);
                                                    }
                                                    catch (CancellationException cancellationException5) {
                                                        throw ZkmStringPool.a("r", (Object)cancellationException5, (long)-8526280433865732746L, (long)l);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (object2 >= 0) break block20;
                                        double d7 = Math.abs(d4) - 1.0E-12;
                                        if ((d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1)) < 0 && Math.abs(d5) < 1.0E-12 && l > 0L) continue;
                                    }
                                }
                                arrayList.add(new Vec3(d3, d4, d5));
                            }
                            ++n4;
                            object2 = callSite2;
                            if (l <= 0L) continue block17;
                            if (object2 == 0) continue block16;
                        }
                        continue block15;
                    }
                    break;
                }
                {
                    ++n2;
                    object = callSite2;
                    if (l < 0L) continue block15;
                    if (object == 0) continue block14;
                    break;
                }
            }
            break;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List e(Object[] var0) {
        block65: {
            block66: {
                block63: {
                    block64: {
                        block62: {
                            block61: {
                                block60: {
                                    block59: {
                                        block58: {
                                            block57: {
                                                block54: {
                                                    block55: {
                                                        block56: {
                                                            block52: {
                                                                block53: {
                                                                    var1_1 = (Long)var0[0];
                                                                    var3_2 = (Double)var0[1];
                                                                    var5_3 = (Double)var0[2];
                                                                    var7_4 = (Double)var0[3];
                                                                    var1_1 = ClientHelper.e ^ var1_1;
                                                                    var9_5 = ZkmStringPool.a("r", (long)-9074634999106789084L, (long)var1_1);
                                                                    try {
                                                                        v0 = var3_2;
                                                                        v1 = 1.0E-18;
                                                                        if (var9_5 == false) break block52;
                                                                    }
                                                                    catch (CancellationException v2) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v2, (long)-8961688816008640645L, (long)var1_1);
                                                                        }
                                                                        catch (CancellationException v3) {
                                                                            throw ZkmStringPool.a("r", (Object)v3, (long)-8961688816008640645L, (long)var1_1);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (!(v0 <= v1)) break block53;
                                                                        return List.of();
                                                                    }
                                                                }
                                                                v0 = var5_3 * var5_3;
                                                                v1 = 4.0 * var3_2 * var7_4;
                                                            }
                                                            var10_6 = v0 - v1;
                                                            try {
                                                                v4 = var10_6;
                                                                if (var1_1 <= 0L) break block54;
                                                                v5 = -1.0E-10;
                                                                if (var9_5 == false) break block55;
                                                            }
                                                            catch (CancellationException v6) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v6, (long)-8961688816008640645L, (long)var1_1);
                                                                }
                                                                catch (CancellationException v7) {
                                                                    throw ZkmStringPool.a("r", (Object)v7, (long)-8961688816008640645L, (long)var1_1);
                                                                }
                                                            }
                                                            {
                                                                if (!(v4 < v5)) break block56;
                                                                return List.of();
                                                            }
                                                        }
                                                        v8 = 0.0;
                                                        v5 = var10_6;
                                                    }
                                                    var10_6 = Math.max(v8, v5);
                                                    v4 = Math.sqrt(var10_6);
                                                }
                                                var12_7 = v4;
                                                var14_8 = (-var5_3 - var12_7) / (2.0 * var3_2);
                                                var16_9 = (-var5_3 + var12_7) / (2.0 * var3_2);
                                                try {
                                                    cfr_temp_0 = var14_8 - 1.0E-8;
                                                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                    v10 = var9_5;
                                                    if (var1_1 > 0L) {
                                                        if (v10 == false) break block57;
                                                    }
                                                    ** GOTO lbl67
                                                }
                                                catch (CancellationException v11) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v11, (long)-8961688816008640645L, (long)var1_1);
                                                    }
                                                    catch (CancellationException v12) {
                                                        throw ZkmStringPool.a("r", (Object)v12, (long)-8961688816008640645L, (long)var1_1);
                                                    }
                                                }
                                                {
                                                    if (v9 <= 0) break block58;
                                                }
                                                cfr_temp_1 = var14_8 - 0.99999999;
                                                v9 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                            }
                                            try {
                                                v10 = var9_5;
lbl67:
                                                // 2 sources

                                                if (v10 == false) break block59;
                                                if (v9 >= 0) break block58;
                                            }
                                            catch (CancellationException v13) {
                                                throw ZkmStringPool.a("r", (Object)v13, (long)-8961688816008640645L, (long)var1_1);
                                            }
                                            v9 = (double)true;
                                            break block59;
                                        }
                                        v9 = (double)false;
                                    }
                                    var18_10 = v9;
                                    try {
                                        cfr_temp_2 = var16_9 - 1.0E-8;
                                        v14 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        v15 = var9_5;
                                        if (var1_1 >= 0L) {
                                            if (v15 == false) break block60;
                                        }
                                        ** GOTO lbl97
                                    }
                                    catch (CancellationException v16) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v16, (long)-8961688816008640645L, (long)var1_1);
                                        }
                                        catch (CancellationException v17) {
                                            throw ZkmStringPool.a("r", (Object)v17, (long)-8961688816008640645L, (long)var1_1);
                                        }
                                    }
                                    {
                                        if (v14 <= 0) break block61;
                                    }
                                    cfr_temp_3 = var16_9 - 0.99999999;
                                    v14 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                }
                                try {
                                    v15 = var9_5;
lbl97:
                                    // 2 sources

                                    if (v15 == false) break block62;
                                    if (v14 >= 0) break block61;
                                }
                                catch (CancellationException v18) {
                                    throw ZkmStringPool.a("r", (Object)v18, (long)-8961688816008640645L, (long)var1_1);
                                }
                                v14 = (double)true;
                                break block62;
                            }
                            v14 = (double)false;
                        }
                        var19_11 = v14;
                        try {
                            v19 = var18_10;
                            if (var9_5 == false) break block63;
                        }
                        catch (CancellationException v20) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v20, (long)-8961688816008640645L, (long)var1_1);
                            }
                            catch (CancellationException v21) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v21, (long)-8961688816008640645L, (long)var1_1);
                                }
                                catch (CancellationException v22) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v22, (long)-8961688816008640645L, (long)var1_1);
                                    }
                                    catch (CancellationException v23) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v23, (long)-8961688816008640645L, (long)var1_1);
                                        }
                                        catch (CancellationException v24) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v24, (long)-8961688816008640645L, (long)var1_1);
                                            }
                                            catch (CancellationException v25) {
                                                throw ZkmStringPool.a("r", (Object)v25, (long)-8961688816008640645L, (long)var1_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (v19 == false) break block64;
                            if (var19_11 == false) break block64;
                        }
                        cfr_temp_4 = Math.abs(var14_8 - var16_9) - 1.0E-9;
                        v19 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        v26 = var9_5;
                        if (var1_1 < 0L) ** GOTO lbl145
                        if (v26 != false) {
                            if (v19 > 0) {
                                return List.of(Double.valueOf(var14_8), Double.valueOf(var16_9));
                            } else {
                                ** GOTO lbl139
                            }
                        }
                        break block63;
                    }
                    v19 = var18_10;
                }
                try {
                    if (var1_1 < 0L) break block65;
                    v26 = var9_5;
lbl145:
                    // 2 sources

                    if (v26 == false) break block65;
                }
                catch (CancellationException v27) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v27, (long)-8961688816008640645L, (long)var1_1);
                    }
                    catch (CancellationException v28) {
                        throw ZkmStringPool.a("r", (Object)v28, (long)-8961688816008640645L, (long)var1_1);
                    }
                }
                {
                    if (v19 == false) break block66;
                    return List.of(Double.valueOf(var14_8));
                }
            }
            v19 = var19_11;
        }
        try {
            if (v19 == false) return List.of();
            return List.of(Double.valueOf(var16_9));
        }
        catch (CancellationException v29) {
            throw ZkmStringPool.a("r", (Object)v29, (long)-8961688816008640645L, (long)var1_1);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List f(Object[] var0) {
        block41: {
            block42: {
                block39: {
                    block40: {
                        block38: {
                            block37: {
                                var2_1 = (VectorHelper11)var0[0];
                                var4_2 = (Long)var0[1];
                                var1_3 = (Vec3)var0[2];
                                var6_4 = (Vec3)var0[3];
                                var3_5 = (VectorHelper10)var0[4];
                                var4_2 = ClientHelper.e ^ var4_2;
                                var8_6 = ZkmStringPool.a("\u00fd", (Object)var3_5, (long)-7002999574610682522L, (long)var4_2);
                                var10_7 = var6_4.subtract((Vec3)ZkmStringPool.a("\u00fd", (Object)var2_1, (long)-7361536435949864342L, (long)var4_2)).subtract((Vec3)ZkmStringPool.a("\u00fd", (Object)var3_5, (long)-7452882540798475590L, (long)var4_2)).scale(1.0 / var8_6).subtract((Vec3)ZkmStringPool.a("\u00fd", (Object)var2_1, (long)-7339085439241782308L, (long)var4_2));
                                var11_8 = var1_3.scale(1.0 / var8_6);
                                var12_9 = var11_8.dot(var11_8);
                                var14_10 = 2.0 * var10_7.dot(var11_8);
                                var16_11 = var10_7.dot(var10_7) - 2.25;
                                var7_12 = ZkmStringPool.a("r", (long)-7223273642689440849L, (long)var4_2);
                                var18_13 = var14_10 * var14_10 - 4.0 * var12_9 * var16_11;
                                try {
                                    cfr_temp_0 = var18_13 - -1.0E-10;
                                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var7_12 != false) break block37;
                                }
                                catch (CancellationException v1) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v1, (long)-7453217571742294966L, (long)var4_2);
                                    }
                                    catch (CancellationException v2) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v2, (long)-7453217571742294966L, (long)var4_2);
                                        }
                                        catch (CancellationException v3) {
                                            throw ZkmStringPool.a("r", (Object)v3, (long)-7453217571742294966L, (long)var4_2);
                                        }
                                    }
                                }
                                {
                                    if (v0 < 0) return List.of();
                                    v4 = var12_9;
                                    if (var4_2 < 0L) break block38;
                                    cfr_temp_1 = v4 - 1.0E-18;
                                    v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                }
                            }
                            try {
                                if (v0 <= 0) {
                                    return List.of();
                                }
                            }
                            catch (CancellationException v5) {
                                throw ZkmStringPool.a("r", (Object)v5, (long)-7453217571742294966L, (long)var4_2);
                            }
                            var18_13 = Math.max(0.0, var18_13);
                            v4 = Math.sqrt(var18_13);
                        }
                        var20_14 = v4;
                        var22_15 = (-var14_10 + var20_14) / (2.0 * var12_9);
                        var24_16 = (-var14_10 - var20_14) / (2.0 * var12_9);
                        try {
                            cfr_temp_2 = var22_15 - 0.0;
                            v6 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                            if (var7_12 != false) break block39;
                        }
                        catch (CancellationException v7) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v7, (long)-7453217571742294966L, (long)var4_2);
                            }
                            catch (CancellationException v8) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v8, (long)-7453217571742294966L, (long)var4_2);
                                }
                                catch (CancellationException v9) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)-7453217571742294966L, (long)var4_2);
                                    }
                                    catch (CancellationException v10) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v10, (long)-7453217571742294966L, (long)var4_2);
                                        }
                                        catch (CancellationException v11) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v11, (long)-7453217571742294966L, (long)var4_2);
                                            }
                                            catch (CancellationException v12) {
                                                throw ZkmStringPool.a("r", (Object)v12, (long)-7453217571742294966L, (long)var4_2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (v6 <= 0) break block40;
                            cfr_temp_3 = var24_16 - 0.0;
                            if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1)) <= 0) break block40;
                        }
                        cfr_temp_4 = Math.abs(var22_15 - var24_16) - 1.0E-9;
                        v6 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        v13 = var7_12;
                        if (var4_2 < 0L) ** GOTO lbl85
                        if (v13 == false) {
                            if (v6 > 0) {
                                return List.of(Double.valueOf(var22_15), Double.valueOf(var24_16));
                            } else {
                                ** GOTO lbl80
                            }
                        }
                        break block39;
                    }
                    v6 = (cfr_temp_5 = var22_15 - 0.0) == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                }
                try {
                    v13 = var7_12;
lbl85:
                    // 2 sources

                    if (v13 != false) break block41;
                }
                catch (CancellationException v14) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-7453217571742294966L, (long)var4_2);
                    }
                    catch (CancellationException v15) {
                        throw ZkmStringPool.a("r", (Object)v15, (long)-7453217571742294966L, (long)var4_2);
                    }
                }
                {
                    if (v6 <= 0) break block42;
                    return List.of(Double.valueOf(var22_15));
                }
            }
            try {
                v16 = var24_16;
                if (var7_12 != false) return List.of(Double.valueOf(v16));
                cfr_temp_6 = v16 - 0.0;
                v6 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
            }
            catch (CancellationException v17) {
                throw ZkmStringPool.a("r", (Object)v17, (long)-7453217571742294966L, (long)var4_2);
            }
        }
        if (v6 <= 0) return List.of();
        v16 = var24_16;
        return List.of(Double.valueOf(v16));
    }

    /*
     * Exception decompiling
     */
    private static List g(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    private static VectorHelper10 a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        long l2 = (l = e ^ l) ^ 0x711E991AB920L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = n - 1;
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-6756424412134772576L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = n;
        CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray3, (long)-6756424412134772576L, (long)l);
        reference var10_7 = ZkmStringPool.a("\u00fd", (Object)callSite, (long)-6798663539505802655L, (long)l) * (1.0 - d) + ZkmStringPool.a("\u00fd", (Object)callSite2, (long)-6798663539505802655L, (long)l) * d;
        Vec3 vec3 = ZkmStringPool.a("\u00fd", (Object)callSite, (long)-6818105157783937351L, (long)l).scale(1.0 - d).add(ZkmStringPool.a("\u00fd", (Object)callSite2, (long)-6818105157783937351L, (long)l).scale(d));
        return new VectorHelper10((double)var10_7, vec3);
    }

    private static VectorHelper12 a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = e ^ l;
        try {
            if (n <= 0) {
                return new VectorHelper12(0.0, Vec3.ZERO);
            }
        }
        catch (CancellationException cancellationException) {
            throw ZkmStringPool.a("r", (Object)cancellationException, (long)-36059781501437019L, (long)l);
        }
        double d = 0.99f;
        double d2 = Math.pow(d, n);
        double d3 = d * (1.0 - d2) / (1.0 - d);
        double d4 = d / (1.0 - d) * ((double)n - d3);
        return new VectorHelper12(d3, new Vec3(0.0, -0.03 * d4, 0.0));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static DataRecord27 a(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        int n;
        DataRecord27 dataRecord27;
        long l2;
        block10: {
            CallSite callSite3;
            block8: {
                block9: {
                    l2 = (Long)objectArray[0];
                    dataRecord27 = (DataRecord27)objectArray[1];
                    n = (Integer)objectArray[2];
                    l = (l2 = e ^ l2) ^ 0x74F6E8727C96L;
                    CallSite callSite4 = ZkmStringPool.a("r", (long)-6822307523330932122L, (long)l2);
                    try {
                        if (n <= 0) {
                            return ZkmStringPool.a("\u00fd", (Object)dataRecord27, (double)1.0, (double)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6821176822357538140L, (long)l2), (long)-6688455055309229911L, (long)l2);
                        }
                    }
                    catch (CancellationException cancellationException) {
                        throw ZkmStringPool.a("r", (Object)cancellationException, (long)-6853476459571452871L, (long)l2);
                    }
                    callSite2 = ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6635682255419847572L, (long)l2);
                    try {
                        callSite3 = callSite2;
                        if (callSite4 == false) break block8;
                    }
                    catch (CancellationException cancellationException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)-6853476459571452871L, (long)l2);
                        }
                        catch (CancellationException cancellationException2) {
                            throw ZkmStringPool.a("r", (Object)cancellationException2, (long)-6853476459571452871L, (long)l2);
                        }
                    }
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)callSite3, (long)-6872979394274942869L, (long)l2) != null) break block9;
                    }
                    callSite = ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6901194048855296298L, (long)l2);
                    break block10;
                }
                callSite3 = callSite2;
            }
            callSite = ZkmStringPool.a("\u00fd", (Object)callSite3, (long)-6668806717083225329L, (long)l2);
        }
        CallSite callSite5 = callSite;
        int n2 = Math.min((int)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)-6884211273946729192L, (long)l2), (int)(ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6833445224540086294L, (long)l2) + 2));
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = n;
        objectArray2[6] = n2;
        objectArray2[5] = l;
        objectArray2[4] = (int)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6861698096234517558L, (long)l2);
        objectArray2[3] = ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6759202667241038844L, (long)l2);
        objectArray2[2] = ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6715252940504353836L, (long)l2);
        objectArray2[1] = callSite5;
        objectArray2[0] = callSite2;
        CallSite callSite6 = ZkmStringPool.a("r", (Object)objectArray2, (long)-6764612010146516266L, (long)l2);
        double d = 1.0 - callSite6;
        return ZkmStringPool.a("\u00fd", (Object)dataRecord27, (double)callSite6, (double)(ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)-6821176822357538140L, (long)l2) + d * 10.0 + d * d * 40.0), (long)-6688455055309229911L, (long)l2);
    }

    private static double b(Object[] objectArray) {
        VectorHelper11 vectorHelper11 = (VectorHelper11)objectArray[0];
        LongState22 longState22 = (LongState22)objectArray[1];
        LongState22 longState222 = (LongState22)objectArray[2];
        Vec3 vec3 = (Vec3)objectArray[3];
        int n = (Integer)objectArray[4];
        long l = (Long)objectArray[5];
        int n2 = (Integer)objectArray[6];
        int n3 = (Integer)objectArray[7];
        long l2 = (l = e ^ l) ^ 0x45305EF4B3A0L;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = 0;
        objectArray2[7] = n3;
        objectArray2[6] = n2;
        objectArray2[5] = n;
        objectArray2[4] = l2;
        objectArray2[3] = vec3;
        objectArray2[2] = longState222;
        objectArray2[1] = longState22;
        objectArray2[0] = vectorHelper11;
        return (double)ZkmStringPool.a("r", (Object)objectArray2, (long)4214937800768341534L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double c(Object[] var0) {
        block18: {
            block17: {
                var8_1 = (VectorHelper11)var0[0];
                var9_2 = (LongState22)var0[1];
                var6_3 = (LongState22)var0[2];
                var7_4 = (Vec3)var0[3];
                var4_5 = (Long)var0[4];
                var10_6 = (Integer)var0[5];
                var3_7 = (Integer)var0[6];
                var1_8 = (Integer)var0[7];
                var2_9 = (Integer)var0[8];
                v0 = var4_5 = ClientHelper.e ^ var4_5;
                var11_10 = v0 ^ 129574380557819L;
                var13_11 = v0 ^ 58797122524981L;
                var15_12 = v0 ^ 109086160601274L;
                var17_13 = v0 ^ 195492959063L;
                var19_14 = v0 ^ 35349940389613L;
                var21_15 = v0 ^ 68350365194631L;
                var23_16 = v0 ^ 89050805611502L;
                v1 = new Object[2];
                v1[1] = ZkmStringPool.a("\u00fd", (Object)var8_1, (long)7924358294196344442L, (long)var4_5);
                v1[0] = var15_12;
                var29_17 = ZkmStringPool.a("r", (Object)v1, (long)7922187336301925289L, (long)var4_5);
                var30_18 = ZkmStringPool.a("r", (Object)new Object[0], (long)7831049947109904889L, (long)var4_5);
                var28_19 = ZkmStringPool.a("r", (long)7954617749280673104L, (long)var4_5);
                try {
                    v2 = var30_18;
                    if (var28_19 == false) break block17;
                    if (v2 == null) break block18;
                }
                catch (CancellationException v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)8058556831774747407L, (long)var4_5);
                }
                v2 = var30_18;
            }
            v2.P += (long)var1_8;
        }
        var31_20 = 0;
        var32_21 = 0;
        while (var32_21 < var1_8) {
            block21: {
                block22: {
                    block23: {
                        block24: {
                            block19: {
                                block20: {
                                    try {
                                        v4 = new Object[1];
                                        v4[0] = var19_14;
                                        ZkmStringPool.a("r", (Object)v4, (long)8021327002300136778L, (long)var4_5);
lbl47:
                                        // 2 sources

                                        while (true) {
                                            v5 = var9_2;
                                            if (var28_19 == false) break block19;
                                            break;
                                        }
                                    }
                                    catch (CancellationException v6) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v6, (long)8058556831774747407L, (long)var4_5);
                                        }
                                        catch (CancellationException v7) {
                                            throw ZkmStringPool.a("r", (Object)v7, (long)8058556831774747407L, (long)var4_5);
                                        }
                                    }
                                    {
                                        if (v5 != null) break block20;
                                    }
                                    v8 = ZkmStringPool.a("\u00fd", (Object)var8_1, (long)8045808696291192669L, (long)var4_5);
                                    break block24;
                                }
                                v5 = var9_2;
                            }
                            v9 = new Object[3];
                            v9[2] = var11_10;
                            v9[1] = 0;
                            v9[0] = var2_9 + var32_21;
                            var25_22 = ZkmStringPool.a("r", (Object)v9, (long)8019966640299350811L, (long)var4_5);
                            var26_23 = ZkmStringPool.a("\u00fd", (Object)var8_1, (long)7882196584608468121L, (long)var4_5);
                            var27_24 = v5;
                            v10 = new Object[4];
                            v10[3] = var25_22;
                            v10[2] = var26_23;
                            v10[1] = var27_24;
                            v10[0] = var21_15;
                            v8 = ZkmStringPool.a("r", (Object)v10, (long)7956667105142540622L, (long)var4_5);
                        }
                        var33_25 = v8;
                        v11 = new Object[4];
                        v11[3] = var3_7;
                        v11[2] = var23_16;
                        v11[1] = var33_25;
                        v11[0] = ZkmStringPool.a("\u00fd", (Object)var8_1, (long)7967981787634601263L, (long)var4_5);
                        var34_26 = ZkmStringPool.a("r", (Object)v11, (long)7856275959380669677L, (long)var4_5);
                        v12 = new Object[3];
                        v12[2] = var11_10;
                        v12[1] = 1;
                        v12[0] = var2_9 + var32_21;
                        v13 = new Object[4];
                        v13[3] = ZkmStringPool.a("r", (Object)v12, (long)8019966640299350811L, (long)var4_5);
                        v13[2] = ZkmStringPool.a("\u00fd", (Object)var8_1, (long)7956242211932519910L, (long)var4_5);
                        v13[1] = var6_3;
                        v13[0] = var21_15;
                        var35_27 = ZkmStringPool.a("r", (Object)v13, (long)7956667105142540622L, (long)var4_5);
                        v14 = new Object[6];
                        v14[5] = var3_7;
                        v14[4] = var10_6;
                        v14[3] = var35_27;
                        v14[2] = var17_13;
                        v14[1] = var7_4;
                        v14[0] = var34_26;
                        var36_28 = ZkmStringPool.a("r", (Object)v14, (long)7878799003395660914L, (long)var4_5);
                        try {
                            v15 = var28_19;
                            if (var4_5 < 0L) break block21;
                            if (v15 == false) break block22;
                        }
                        catch (CancellationException v16) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v16, (long)8058556831774747407L, (long)var4_5);
                            }
                            catch (CancellationException v17) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v17, (long)8058556831774747407L, (long)var4_5);
                                }
                                catch (CancellationException v18) {
                                    throw ZkmStringPool.a("r", (Object)v18, (long)8058556831774747407L, (long)var4_5);
                                }
                            }
                        }
                        {
                            if (var36_28 == null) break block23;
                            v19 = new Object[4];
                            v19[3] = var36_28;
                            v19[2] = var29_17;
                            v19[1] = var8_1;
                            v19[0] = var13_11;
                            if (ZkmStringPool.a("r", (Object)v19, (long)7979691946088377871L, (long)var4_5) == false) break block23;
                        }
                        ++var31_20;
                    }
                    ++var32_21;
                }
                v15 = var28_19;
            }
            if (v15 != false) continue;
        }
        ** while (var4_5 <= 0L)
lbl136:
        // 1 sources

        return (double)var31_20 / (double)var1_8;
    }

    private static List h(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = (l = e ^ l) ^ 0xFC11F063B86L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n;
        objectArray2[2] = l2;
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        return ZkmStringPool.a("r", (Object)objectArray2, (long)2785437303083338262L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static VectorHelper15 c(Object[] objectArray) {
        CallSite callSite;
        int n;
        int n2;
        CallSite callSite2;
        int n3;
        long l;
        int n4;
        Vec3 vec3;
        long l2;
        Vec3 vec32;
        List list;
        block17: {
            list = (List)objectArray[0];
            vec32 = (Vec3)objectArray[1];
            l2 = (Long)objectArray[2];
            vec3 = (Vec3)objectArray[3];
            n4 = (Integer)objectArray[4];
            int n5 = (Integer)objectArray[5];
            l = (l2 = e ^ l2) ^ 0x690B407B4087L;
            n3 = Math.min(n5, list.size() - 1);
            callSite2 = ZkmStringPool.a("r", (long)6477407611271281360L, (long)l2);
            try {
                n2 = n4;
                n = 1;
                if (callSite2 == false) break block17;
            }
            catch (CancellationException cancellationException) {
                try {
                    throw ZkmStringPool.a("r", (Object)cancellationException, (long)6365165085515783311L, (long)l2);
                }
                catch (CancellationException cancellationException2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)cancellationException2, (long)6365165085515783311L, (long)l2);
                    }
                    catch (CancellationException cancellationException3) {
                        throw ZkmStringPool.a("r", (Object)cancellationException3, (long)6365165085515783311L, (long)l2);
                    }
                }
            }
            {
                if (n2 < n) return null;
                n2 = n3;
            }
            n = n4;
        }
        try {
            if (n2 < n) {
                return null;
            }
        }
        catch (CancellationException cancellationException) {
            throw ZkmStringPool.a("r", (Object)cancellationException, (long)6365165085515783311L, (long)l2);
        }
        int n6 = n4;
        do {
            block18: {
                block19: {
                    if (n6 > n3) return null;
                    int n7 = n6 - n4;
                    Vec3 vec33 = vec32.add(vec3.scale((double)n7));
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = (double)ZkmStringPool.a("r", (Object)new Object[]{n6}, (long)6578706141880856814L, (long)l2);
                    objectArray2[1] = l;
                    objectArray2[0] = vec33;
                    CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)objectArray2, (long)6520365372589506255L, (long)l2), (Object)((Vec3)list.get(n6 - 1)), (Object)((Vec3)list.get(n6)), (long)6598976450346185756L, (long)l2);
                    try {
                        callSite = callSite2;
                        if (l2 <= 0L) continue;
                        if (callSite == false) break block18;
                    }
                    catch (CancellationException cancellationException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)cancellationException, (long)6365165085515783311L, (long)l2);
                        }
                        catch (CancellationException cancellationException4) {
                            throw ZkmStringPool.a("r", (Object)cancellationException4, (long)6365165085515783311L, (long)l2);
                        }
                    }
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)callSite3, (long)6570480440572787378L, (long)l2) == false) break block19;
                        return new VectorHelper15(n6, (Vec3)ZkmStringPool.a("\u00fd", (Object)callSite3, (long)6378883726228710278L, (long)l2));
                    }
                }
                ++n6;
            }
            callSite = callSite2;
        } while (callSite != false);
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] var0) {
        block23: {
            var7_1 = (Vec3)var0[0];
            var2_2 = (Vec3)var0[1];
            var3_3 = (Vec3)var0[2];
            var4_4 = (Vec3)var0[3];
            var5_5 = (Long)var0[4];
            var1_6 = (Integer)var0[5];
            v0 = var5_5 = ClientHelper.e ^ var5_5;
            var8_7 = v0 ^ 38054928734719L;
            var10_8 = v0 ^ 17348192150770L;
            var12_9 = ZkmStringPool.a("r", (long)-4786982071407763803L, (long)var5_5);
            try {
                v1 = var1_6;
                if (var12_9 == false) return (boolean)v1;
            }
            catch (CancellationException v2) {
                try {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-4890630848655853318L, (long)var5_5);
                }
                catch (CancellationException v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)-4890630848655853318L, (long)var5_5);
                }
            }
            {
                if (v1 >= 1) break block23;
            }
            return (boolean)0;
        }
        var13_10 /* !! */  = var7_1;
        var14_11 = 1;
        while (true) {
            if (var14_11 > var1_6) {
                return false;
            }
            v4 = new Object[4];
            v4[3] = var14_11;
            v4[2] = var8_7;
            v4[1] = var2_2;
            v4[0] = var7_1;
            var15_12 = ZkmStringPool.a("r", (Object)v4, (long)-4805152744687527277L, (long)var5_5);
            var16_13 = ZkmStringPool.a("r", (Object)new Object[]{var14_11}, (long)-4667659212861287269L, (long)var5_5);
            var18_14 = var3_3.add(var4_4.scale((double)(var14_11 - 1)));
            var19_15 = var3_3.add(var4_4.scale((double)var14_11));
            try {
                v5 = new Object[3];
                v5[2] = (double)var16_13;
                v5[1] = var10_8;
                v5[0] = var18_14;
                v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)v5, (long)-4753097443013584198L, (long)var5_5), (Object)var13_10 /* !! */ , (Object)var15_12, (long)-4620375656043999127L, (long)var5_5), (long)-4658287812014907705L, (long)var5_5);
                v7 = var12_9;
                if (var5_5 > 0L) {
                    if (v7 == false) return v6 /* !! */ ;
                }
                ** GOTO lbl68
            }
            catch (CancellationException v8) {
                try {
                    throw ZkmStringPool.a("r", (Object)v8, (long)-4890630848655853318L, (long)var5_5);
                }
                catch (CancellationException v9) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v9, (long)-4890630848655853318L, (long)var5_5);
                    }
                    catch (CancellationException v10) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v10, (long)-4890630848655853318L, (long)var5_5);
                        }
                        catch (CancellationException v11) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v11, (long)-4890630848655853318L, (long)var5_5);
                            }
                            catch (CancellationException v12) {
                                throw ZkmStringPool.a("r", (Object)v12, (long)-4890630848655853318L, (long)var5_5);
                            }
                        }
                    }
                }
            }
            {
                v7 = var12_9;
lbl68:
                // 2 sources

                if (v7 == false) return v6 /* !! */ ;
                if (var5_5 < 0L) return v6 /* !! */ ;
                if (v6 /* !! */  != false) return true;
            }
            if (var5_5 < 0L) continue;
            v13 = new Object[3];
            v13[2] = (double)var16_13;
            v13[1] = var10_8;
            v13[0] = var19_15;
            if (ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)v13, (long)-4753097443013584198L, (long)var5_5), (Object)var13_10 /* !! */ , (Object)var15_12, (long)-4620375656043999127L, (long)var5_5), (long)-4658287812014907705L, (long)var5_5) != false) {
                return true;
            }
            var13_10 /* !! */  = var15_12;
            ++var14_11;
        }
    }

    private static DataRecord4 c(Object[] objectArray) {
        DataRecord27 dataRecord27 = (DataRecord27)objectArray[0];
        long l = (Long)objectArray[1];
        l = e ^ l;
        return new DataRecord4((LongState22)((Object)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5271765512509022149L, (long)l)), (LongState22)((Object)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5466731515635751623L, (long)l)), (int)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5244442314791973778L, (long)l), (int)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5204370730929829625L, (long)l), (int)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5351609745828227027L, (long)l), (Vec3)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5371035681628287393L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5323219065998767363L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5203352100923083006L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5213003376299314634L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)dataRecord27, (long)5269172161074173110L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static double d(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        Vec3 vec33 = (Vec3)objectArray[3];
        Vec3 vec34 = (Vec3)objectArray[4];
        long l2 = (l = e ^ l) ^ 0x31A27B804272L;
        Vec3 vec35 = vec34.subtract(vec33);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = vec33;
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l2;
        objectArray3[2] = vec34;
        objectArray3[1] = vec32;
        objectArray3[0] = vec3;
        double d = Math.min((double)ZkmStringPool.a("r", (Object)objectArray2, (long)-3241507161007474753L, (long)l), (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-3241507161007474753L, (long)l));
        int n = 1;
        CallSite callSite = ZkmStringPool.a("r", (long)-3416809241922440287L, (long)l);
        while (true) {
            double d2;
            if (n < 0) {
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l2;
                objectArray4[2] = vec33.add(vec35.scale((double)n / 16.0));
                objectArray4[1] = vec32;
                objectArray4[0] = vec3;
                d2 = Math.min(d, (double)ZkmStringPool.a("r", (Object)objectArray4, (long)-3241507161007474753L, (long)l));
            } else {
                d2 = d;
                if (l >= 0L) {
                    d2 = Math.sqrt(d2);
                    return d2;
                }
            }
            if (callSite == false) return d2;
            d = d2;
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double e(Object[] objectArray) {
        double d;
        Vec3 vec3;
        Vec3 vec32;
        block5: {
            double d2;
            Vec3 vec33 = (Vec3)objectArray[0];
            vec32 = (Vec3)objectArray[1];
            Vec3 vec34 = (Vec3)objectArray[2];
            long l = (Long)objectArray[3];
            l = e ^ l;
            vec3 = vec34.subtract(vec33);
            d = vec3.dot(vec32);
            CallSite callSite = ZkmStringPool.a("r", (long)8417441220534090942L, (long)l);
            try {
                d2 = d;
                if (callSite != false) return d2;
            }
            catch (CancellationException cancellationException) {
                try {
                    throw ZkmStringPool.a("r", (Object)cancellationException, (long)8611408940149650267L, (long)l);
                }
                catch (CancellationException cancellationException2) {
                    throw ZkmStringPool.a("r", (Object)cancellationException2, (long)8611408940149650267L, (long)l);
                }
            }
            {
                if (!(d2 <= 0.0)) break block5;
            }
            d2 = vec3.dot(vec3);
            return d2;
        }
        Vec3 vec35 = vec3.subtract(vec32.scale(d));
        return vec35.dot(vec35);
    }

    private static ClientData35 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = (Vec3)objectArray[2];
        Vec3 vec34 = vec33.subtract(vec3);
        double d = vec34.dot(vec32);
        Vec3 vec35 = vec3.add(vec32.scale(Math.max(0.0, d)));
        return new ClientData35(vec33.distanceTo(vec35), d);
    }

    private static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = e ^ l;
        try {
            if (Thread.currentThread().isInterrupted()) {
                throw new CancellationException();
            }
        }
        catch (CancellationException cancellationException) {
            throw ZkmStringPool.a("r", (Object)cancellationException, (long)5615913834759391541L, (long)l);
        }
    }

    private static /* synthetic */ DataRecord27 lambda$solve$2(int n, int n2, DataRecord27 dataRecord27) {
        Object object;
        block3: {
            long l;
            long l2;
            block2: {
                l2 = e ^ 0xF1A6256D119L;
                l = l2 ^ 0x702767087448L;
                try {
                    if (n > n2) break block2;
                    object = dataRecord27;
                    break block3;
                }
                catch (CancellationException cancellationException) {
                    throw ZkmStringPool.a("r", (Object)cancellationException, (long)3493907274238555302L, (long)l2);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = n;
            objectArray[1] = dataRecord27;
            objectArray[0] = l;
            object = ZkmStringPool.a("r", (Object)objectArray, (long)3526074651923986068L, (long)l2);
        }
        return object;
    }

    private static /* synthetic */ DataRecord27 lambda$solve$1(int n, DataRecord27 dataRecord27) {
        long l = e ^ 0x6FE14486C1C3L;
        long l2 = l ^ 0x10DC41D86492L;
        Object[] objectArray = new Object[3];
        objectArray[2] = n;
        objectArray[1] = dataRecord27;
        objectArray[0] = l2;
        return ZkmStringPool.a("r", (Object)objectArray, (long)2320834635000456782L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = 41198510269655L;
        long l = e ^ 0x37E1391ED757L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7381223311968845676L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                i = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new double[]{0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1.0};
                b = new Vec3(0.0, 0.0062500000000000056, 0.0);
                c = Comparator.comparingDouble(DataRecord27::az);
                d = Comparator.comparingDouble(DataRecord27::ay).reversed().thenComparingDouble(DataRecord27::az);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

