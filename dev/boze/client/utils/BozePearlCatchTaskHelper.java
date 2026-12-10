/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.VectorHelper11;
import dev.boze.client.utils.access.ClientAccessor17;
import dev.boze.client.utils.data.ClientData41;
import dev.boze.client.utils.data.ClientData42;
import dev.boze.client.utils.data.CollectionHolder2;
import dev.boze.client.utils.data.DataRecord26;
import dev.boze.client.utils.data.DataRecord4;
import dev.boze.client.utils.state.LongState22;
import dev.boze.client.utils.state.LongState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class BozePearlCatchTaskHelper {
    private static final ExecutorService a;
    private Future b;
    private CollectionHolder2 c;
    private static final long d;
    private static final Map g;

    public CollectionHolder2 a(Object[] objectArray) {
        return this.c;
    }

    public void a(Object[] objectArray) {
        long l;
        CollectionHolder2 collectionHolder2 = (CollectionHolder2)objectArray[0];
        long l2 = (Long)objectArray[1];
        long l3 = (l2 = d ^ l2) ^ 0x50546C23CA26L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7089410211184522766L, (long)l2);
        this.c = collectionHolder2;
        long l4 = l = System.nanoTime();
        CollectionHolder2 collectionHolder22 = collectionHolder2;
        this.b = a.submit(() -> {
            long l2 = d ^ 0x79C67AAF7E12L;
            long l3 = l2 ^ 0x60EE51EBAAF2L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = l4;
            objectArray[0] = collectionHolder22;
            return ZkmStringPool.a("r", (Object)objectArray, (long)3416376230553134101L, (long)l2);
        });
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public ClientData41 a(Object[] var1_1) {
        block15: {
            block14: {
                var2_2 = (Long)var1_1[0];
                var2_2 = BozePearlCatchTaskHelper.d ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-7207412721485694770L, (long)var2_2);
                v0 /* !! */  = this.b;
                if (var4_3 == false) break block14;
                {
                    catch (InterruptedException v1) {
                        throw ZkmStringPool.a("r", (Object)v1, (long)-7300671194567961892L, (long)var2_2);
                    }
                }
                try {
                    if (v0 /* !! */  == null) ** GOTO lbl25
                    v0 /* !! */  = this.b;
                }
                catch (InterruptedException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-7300671194567961892L, (long)var2_2);
                }
            }
            if (var4_3 == false) ** GOTO lbl31
            {
                catch (InterruptedException v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)-7300671194567961892L, (long)var2_2);
                }
            }
            try {
                if (v0 /* !! */ .isDone()) break block15;
lbl25:
                // 2 sources

                return null;
            }
            catch (InterruptedException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)-7300671194567961892L, (long)var2_2);
            }
        }
        try {
            v0 /* !! */  = this.b.get();
lbl31:
            // 2 sources

            var5_4 = (ClientData41)v0 /* !! */ ;
            return var5_4;
        }
        catch (InterruptedException var5_5) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("<UNRESOLVED_ZKM_STRING:dev/boze/client/o3.a>", var5_5);
        }
        catch (ExecutionException var5_6) {
            throw new IllegalStateException("<UNRESOLVED_ZKM_STRING:dev/boze/client/o3.a>", var5_6.getCause());
        }
        finally {
            this.b = null;
            this.c = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block5: {
            BozePearlCatchTaskHelper bozePearlCatchTaskHelper;
            block6: {
                long l = (Long)objectArray[0];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-362521770283312692L, (long)l);
                try {
                    bozePearlCatchTaskHelper = this;
                    if (callSite == false) break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-311594771933695010L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-311594771933695010L, (long)l);
                    }
                }
                {
                    if (bozePearlCatchTaskHelper.b == null) break block6;
                }
                this.b.cancel(true);
            }
            this.b = null;
            bozePearlCatchTaskHelper = this;
        }
        bozePearlCatchTaskHelper.c = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static ClientData41 b(Object[] objectArray) {
        ClientData41 clientData41;
        LongState5 longState5;
        CollectionHolder2 collectionHolder2 = (CollectionHolder2)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (Long)objectArray[2];
        long l3 = l2 = d ^ l2;
        long l4 = l3 ^ 0x24DA2A8D706DL;
        long l5 = l3 ^ 0x58BCD6FC5777L;
        long l6 = l3 ^ 0x26E0614F0502L;
        long l7 = l3 ^ 0x19DAFBB4BDF5L;
        long l8 = l3 ^ 0x72AB23CB424CL;
        long l9 = System.nanoTime();
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3391590786615977298L, (long)l2);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l5;
        objectArray2[0] = collectionHolder2;
        CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray2, (long)-3448896488917795540L, (long)l2);
        CallSite callSite3 = ZkmStringPool.a("r", (long)-3313534891014776211L, (long)l2);
        HashMap hashMap = new HashMap();
        boolean[] blArray = new boolean[1];
        try {
            longState5 = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3309780676639495076L, (long)l2) != false ? new LongState5() : null;
        }
        catch (IllegalStateException illegalStateException) {
            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
        }
        LongState5 longState52 = longState5;
        LongState5 longState53 = null;
        LongState5 longState54 = null;
        Object object = 0.0;
        Object object2 = 0.0;
        try {
            DataRecord26 dataRecord26;
            CallSite callSite4;
            boolean bl;
            CallSite callSite5;
            block31: {
                block30: {
                    block27: {
                        LongState5 longState55;
                        CollectionHolder2 collectionHolder22;
                        block28: {
                            block24: {
                                boolean bl2;
                                LongState5 longState56;
                                Object object3;
                                block25: {
                                    Object[] objectArray3 = new Object[2];
                                    objectArray3[1] = longState52;
                                    objectArray3[0] = l7;
                                    ZkmStringPool.a("r", (Object)objectArray3, (long)-3303350739984804862L, (long)l2);
                                    Object[] objectArray4 = new Object[6];
                                    objectArray4[5] = true;
                                    objectArray4[4] = blArray;
                                    objectArray4[3] = hashMap;
                                    objectArray4[2] = l8;
                                    objectArray4[1] = callSite2;
                                    objectArray4[0] = collectionHolder2;
                                    Object[] objectArray5 = new Object[3];
                                    objectArray5[2] = ZkmStringPool.a("r", (Object)objectArray4, (long)-3284897828647293188L, (long)l2);
                                    objectArray5[1] = l6;
                                    objectArray5[0] = callSite;
                                    callSite5 = ZkmStringPool.a("r", (Object)objectArray5, (long)-3416571077107139000L, (long)l2);
                                    bl = false;
                                    if (callSite5 != null) break block24;
                                    {
                                        catch (IllegalStateException illegalStateException) {
                                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                        }
                                    }
                                    object3 = blArray[0];
                                    if (l2 < 0L || callSite3 != false) break block25;
                                    try {
                                        block32: {
                                            if (!object3) break block24;
                                            break block32;
                                            catch (IllegalStateException illegalStateException) {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                            }
                                        }
                                        object3 = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3309780676639495076L, (long)l2);
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                    }
                                }
                                try {
                                    longState56 = object3 ? new LongState5() : null;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                }
                                longState53 = longState56;
                                Object[] objectArray6 = new Object[2];
                                objectArray6[1] = longState53;
                                objectArray6[0] = l7;
                                ZkmStringPool.a("r", (Object)objectArray6, (long)-3303350739984804862L, (long)l2);
                                long l10 = System.nanoTime();
                                try {
                                    Object[] objectArray7 = new Object[6];
                                    objectArray7[5] = false;
                                    objectArray7[4] = blArray;
                                    objectArray7[3] = hashMap;
                                    objectArray7[2] = l8;
                                    objectArray7[1] = callSite2;
                                    objectArray7[0] = collectionHolder2;
                                    Object[] objectArray8 = new Object[3];
                                    objectArray8[2] = ZkmStringPool.a("r", (Object)objectArray7, (long)-3284897828647293188L, (long)l2);
                                    objectArray8[1] = l6;
                                    objectArray8[0] = callSite;
                                    bl2 = ZkmStringPool.a("r", (Object)objectArray8, (long)-3416571077107139000L, (long)l2) != null;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                }
                                bl = bl2;
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = System.nanoTime() - l10;
                                object = ZkmStringPool.a("r", (Object)objectArray9, (long)-3428555030337376328L, (long)l2);
                            }
                            callSite4 = null;
                            if (callSite5 != null) break block27;
                            {
                                catch (IllegalStateException illegalStateException) {
                                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                }
                            }
                            collectionHolder22 = collectionHolder2;
                            if (l2 < 0L || callSite3 != false) break block28;
                            try {
                                block33: {
                                    if (ZkmStringPool.a("\u00fd", (Object)collectionHolder22, (long)-3401291441772059219L, (long)l2) == null) break block27;
                                    break block33;
                                    catch (IllegalStateException illegalStateException) {
                                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                                    }
                                }
                                collectionHolder22 = collectionHolder2;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                            }
                        }
                        try {
                            longState55 = ZkmStringPool.a("\u00fd", (Object)collectionHolder22, (long)-3309780676639495076L, (long)l2) != false ? new LongState5() : null;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                        }
                        longState54 = longState55;
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = longState54;
                        objectArray10[0] = l7;
                        ZkmStringPool.a("r", (Object)objectArray10, (long)-3303350739984804862L, (long)l2);
                        long l11 = System.nanoTime();
                        Object[] objectArray11 = new Object[2];
                        objectArray11[1] = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3401291441772059219L, (long)l2);
                        objectArray11[0] = l4;
                        callSite4 = ZkmStringPool.a("r", (Object)objectArray11, (long)-3407635074059595649L, (long)l2);
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = System.nanoTime() - l11;
                        object2 = ZkmStringPool.a("r", (Object)objectArray12, (long)-3428555030337376328L, (long)l2);
                    }
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3309780676639495076L, (long)l2) == false) break block30;
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l9 - l;
                        dataRecord26 = new DataRecord26((double)ZkmStringPool.a("r", (Object)objectArray13, (long)-3428555030337376328L, (long)l2), longState52, longState53, longState54, (double)object, (double)object2);
                        break block31;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3334982545445496379L, (long)l2);
                    }
                }
                dataRecord26 = null;
            }
            DataRecord26 dataRecord262 = dataRecord26;
            clientData41 = new ClientData41(collectionHolder2, (DataRecord4)((Object)callSite5), (int)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-3258685281088819468L, (long)l2), (DataRecord4)((Object)callSite4), bl, (double)(System.nanoTime() - l9) / 1000000.0, dataRecord262);
        }
        catch (Throwable throwable) {
            Object[] objectArray14 = new Object[2];
            objectArray14[1] = null;
            objectArray14[0] = l7;
            ZkmStringPool.a("r", (Object)objectArray14, (long)-3303350739984804862L, (long)l2);
            throw throwable;
        }
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = null;
        objectArray15[0] = l7;
        ZkmStringPool.a("r", (Object)objectArray15, (long)-3303350739984804862L, (long)l2);
        return clientData41;
    }

    private static ClientAccessor17 a(Object[] objectArray) {
        CollectionHolder2 collectionHolder2 = (CollectionHolder2)objectArray[0];
        LongState22 longState22 = (LongState22)objectArray[1];
        long l = (Long)objectArray[2];
        Map map = (Map)objectArray[3];
        boolean[] blArray = (boolean[])objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        l = d ^ l;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-4596517858867131787L, (long)l);
        HashMap hashMap = new HashMap();
        CallSite callSite2 = ZkmStringPool.a("r", (Object)new Object[0], (long)-4399620160051773531L, (long)l);
        boolean[] blArray2 = blArray;
        HashMap hashMap2 = hashMap;
        boolean bl2 = bl;
        CallSite callSite3 = callSite;
        Map map2 = map;
        CallSite callSite4 = callSite2;
        LongState22 longState222 = longState22;
        CollectionHolder2 collectionHolder22 = collectionHolder2;
        return (arg_0, arg_1, arg_2, arg_3) -> BozePearlCatchTaskHelper.lambda$timing$0(collectionHolder22, longState222, (LongState5)((Object)callSite4), map2, (VectorHelper11)((Object)callSite3), bl2, hashMap2, blArray2, arg_0, arg_1, arg_2, arg_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int a(Object[] var0) {
        block15: {
            block13: {
                block14: {
                    var1_1 = (CollectionHolder2)var0[0];
                    var3_2 = (Long)var0[1];
                    var2_3 = (LongState22)var0[2];
                    v0 = var3_2 = BozePearlCatchTaskHelper.d ^ var3_2;
                    var5_4 = v0 ^ 12940331874557L;
                    var7_5 = v0 ^ 2514252883281L;
                    var9_6 = v0 ^ 556183360637L;
                    var12_7 = ZkmStringPool.a("\u00fd", (Object)var1_1, (long)7073888882987624555L, (long)var3_2);
                    var11_8 = ZkmStringPool.a("r", (long)6973493900681423016L, (long)var3_2);
                    try {
                        v1 = var2_3;
                        if (var11_8 != false) break block13;
                    }
                    catch (IllegalStateException v2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v2, (long)7166042126337993472L, (long)var3_2);
                        }
                        catch (IllegalStateException v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)7166042126337993472L, (long)var3_2);
                        }
                    }
                    {
                        if (v1 != null) break block14;
                    }
                    v4 = ZkmStringPool.a("\u00fd", (Object)var12_7, (long)7199573418347881247L, (long)var3_2);
                    break block15;
                }
                v1 = var2_3;
            }
            v5 = new Object[3];
            v5[2] = ZkmStringPool.a("\u00fd", (Object)var12_7, (long)6998947349568782555L, (long)var3_2);
            v5[1] = var9_6;
            v5[0] = v1;
            v4 = ZkmStringPool.a("r", (Object)v5, (long)7190266179418719314L, (long)var3_2);
        }
        var13_9 = v4;
        v6 = new Object[4];
        v6[3] = (int)ZkmStringPool.a("\u00fd", (Object)var12_7, (long)7134297834194187884L, (long)var3_2);
        v6[2] = var5_4;
        v6[1] = var13_9;
        v6[0] = ZkmStringPool.a("\u00fd", (Object)var12_7, (long)7120618412789268845L, (long)var3_2);
        var14_10 = ZkmStringPool.a("r", (Object)v6, (long)7339979527755647341L, (long)var3_2);
        for (var15_11 = Math.max(1, (int)(ZkmStringPool.a("\u00fd", (Object)var12_7, (long)6960601817730154671L, (long)var3_2) + true)); var15_11 < var14_10.size(); ++var15_11) {
            try {
                v7 = new Object[4];
                v7[3] = var7_5;
                v7[2] = (Vec3)var14_10.get(var15_11);
                v7[1] = (Vec3)var14_10.get(var15_11 - 1);
                v7[0] = var1_1;
                v8 /* !! */  = (int)ZkmStringPool.a("r", (Object)v7, (long)6926604717080548214L, (long)var3_2);
lbl53:
                // 2 sources

                while (true) {
                    v9 = var11_8;
                    if (var3_2 >= 0L) {
                        if (v9 != false) return v8 /* !! */ ;
                    }
                    ** GOTO lbl65
                    break;
                }
            }
            catch (IllegalStateException v10) {
                try {
                    throw ZkmStringPool.a("r", (Object)v10, (long)7166042126337993472L, (long)var3_2);
                }
                catch (IllegalStateException v11) {
                    throw ZkmStringPool.a("r", (Object)v11, (long)7166042126337993472L, (long)var3_2);
                }
            }
            {
                v9 = var11_8;
lbl65:
                // 2 sources

                if (v9 != false) return v12;
            }
            if (v8 /* !! */  == 0) continue;
            v12 = var15_11;
            return v12;
        }
        ** while (var3_2 <= 0L)
lbl70:
        // 1 sources

        return 0;
    }

    /*
     * Exception decompiling
     */
    private static boolean a(Object[] var0) {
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static LongState22 a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        CollectionHolder2 collectionHolder2;
        block12: {
            CallSite callSite2;
            block11: {
                block10: {
                    CollectionHolder2 collectionHolder22;
                    CallSite callSite3;
                    block9: {
                        collectionHolder2 = (CollectionHolder2)objectArray[0];
                        l2 = (Long)objectArray[1];
                        l = (l2 = d ^ l2) ^ 0x45A43E38FD2AL;
                        callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3094314567056269490L, (long)l2), (long)-3129595155816994436L, (long)l2);
                        callSite3 = ZkmStringPool.a("r", (long)-3097559497137719753L, (long)l2);
                        try {
                            collectionHolder22 = collectionHolder2;
                            if (callSite3 == false) break block9;
                        }
                        catch (IllegalStateException illegalStateException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3145856257024795611L, (long)l2);
                            }
                            catch (IllegalStateException illegalStateException2) {
                                throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-3145856257024795611L, (long)l2);
                            }
                        }
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)collectionHolder22, (long)-3067579221208016814L, (long)l2) != false) break block10;
                        }
                        collectionHolder22 = collectionHolder2;
                    }
                    try {
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)collectionHolder22, (long)-3160823585066857925L, (long)l2);
                        if (callSite3 == false) break block11;
                        if (callSite2 != null) break block12;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3145856257024795611L, (long)l2);
                    }
                }
                callSite2 = callSite;
            }
            return callSite2;
        }
        int n = 0;
        while (true) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = (double)ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3156326327368872746L, (long)l2);
            objectArray2[0] = (int)ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3143345392154345739L, (long)l2);
            if (n < ZkmStringPool.a("r", (Object)objectArray2, (long)-3002457901773578669L, (long)l2)) {
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = (double)ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3156326327368872746L, (long)l2);
                objectArray3[4] = l;
                objectArray3[3] = (double)ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3159924693757254751L, (long)l2);
                objectArray3[2] = (double)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3094314567056269490L, (long)l2), (long)-2926545791108560440L, (long)l2);
                objectArray3[1] = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)-3160823585066857925L, (long)l2);
                objectArray3[0] = callSite;
                callSite = ZkmStringPool.a("r", (Object)objectArray3, (long)-2931597376576598911L, (long)l2);
                ++n;
                continue;
            }
            if (l2 > 0L) break;
        }
        return callSite;
    }

    private static int b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        double d = (Double)objectArray[1];
        return (int)Math.floor((double)n * 50.0 / Math.max(1.0, Math.min(50.0, d)));
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int c(Object[] var0) {
        var9_1 = (LongState22)var0[0];
        var10_2 = (LongState22)var0[1];
        var1_3 = (Double)var0[2];
        var3_4 = (Double)var0[3];
        var5_5 = (Long)var0[4];
        var7_6 = (Double)var0[5];
        var11_7 = (var5_5 = BozePearlCatchTaskHelper.d ^ var5_5) ^ 66259049085731L;
        var14_8 = Math.max(0.5, 0.25 * var1_3 + 0.01);
        var16_9 = 0;
        var13_10 = ZkmStringPool.a("r", (long)5983660938024874046L, (long)var5_5);
        block8: while (true) {
            block10: {
                block11: {
                    block12: {
                        v0 = new Object[2];
                        v0[1] = var7_6;
                        v0[0] = 0;
                        if (var16_9 > ZkmStringPool.a("r", (Object)v0, (long)5790601718225246298L, (long)var5_5)) ** GOTO lbl61
                        v1 = var9_1;
                        if (var5_5 <= 0L) break block10;
                        v2 = var10_2;
                        if (var13_10 == false) break block11;
                        try {
                            cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v2, (long)5884006081453977016L, (long)var5_5) - var14_8;
                            v3 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                        }
                        catch (IllegalStateException v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)5935416112315718188L, (long)var5_5);
                        }
                        if (v3 > 0) break block12;
                        return (int)Math.ceil((double)var16_9 * Math.max(1.0, Math.min(50.0, var7_6)) / 50.0);
                        {
                            catch (IllegalStateException v5) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)5935416112315718188L, (long)var5_5);
                                }
                                catch (IllegalStateException v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)5935416112315718188L, (long)var5_5);
                                }
                            }
                        }
                    }
                    v7 = var9_1;
                    v2 = var10_2;
                }
                v8 = new Object[6];
                v8[5] = var7_6;
                v8[4] = var11_7;
                v8[3] = var3_4;
                v8[2] = var1_3;
                v8[1] = v2;
                v8[0] = v7;
                v1 = ZkmStringPool.a("r", (Object)v8, (long)5861899256780212872L, (long)var5_5);
            }
            var9_1 = v1;
            ++var16_9;
            v9 /* !! */  = (int)var13_10;
            do {
                if (v9 /* !! */  != 0) continue block8;
lbl61:
                // 2 sources

                v9 /* !! */  = 6732;
            } while (var5_5 < 0L);
            break;
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static LongState22 b(Object[] objectArray) {
        double d;
        Object object;
        long l;
        double d2;
        LongState22 longState22;
        LongState22 longState222;
        block5: {
            CallSite callSite;
            double d3;
            double d4;
            block6: {
                longState222 = (LongState22)objectArray[0];
                longState22 = (LongState22)objectArray[1];
                d2 = (Double)objectArray[2];
                d4 = (Double)objectArray[3];
                l = (Long)objectArray[4];
                d3 = (Double)objectArray[5];
                l = BozePearlCatchTaskHelper.d ^ l;
                callSite = ZkmStringPool.a("\u00fd", (Object)longState222, (Object)longState22, (long)8654858319643231244L, (long)l);
                CallSite callSite2 = ZkmStringPool.a("r", (long)8844560018305735050L, (long)l);
                try {
                    object = callSite;
                    d = 2.0 * d2;
                    if (callSite2 == false) break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)8929193387460096920L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)8929193387460096920L, (long)l);
                    }
                }
                if (!(object <= d)) break block6;
                return longState22;
            }
            object = 1.0;
            d = Math.max(d2 / callSite, d4 * Math.max(1.0, Math.min(50.0, d3)) * 0.005);
        }
        double d5 = Math.min((double)object, d);
        double d6 = Mth.wrapDegrees((double)(ZkmStringPool.a("\u00fd", (Object)longState22, (long)8793231112184784045L, (long)l) - ZkmStringPool.a("\u00fd", (Object)longState222, (long)8793231112184784045L, (long)l)));
        return ZkmStringPool.a("\u00fd", (Object)new LongState22((double)(ZkmStringPool.a("\u00fd", (Object)longState222, (long)8793231112184784045L, (long)l) + d6 * d5), (double)(ZkmStringPool.a("\u00fd", (Object)longState222, (long)8755572091960758482L, (long)l) + (ZkmStringPool.a("\u00fd", (Object)longState22, (long)8755572091960758482L, (long)l) - ZkmStringPool.a("\u00fd", (Object)longState222, (long)8755572091960758482L, (long)l)) * d5)), (Object)longState222, (double)d2, (long)8857797026781337196L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$timing$0(CollectionHolder2 collectionHolder2, LongState22 longState222, LongState5 longState5, Map map, VectorHelper11 vectorHelper11, boolean bl, Map map2, boolean[] blArray, LongState22 longState223, LongState22 longState224, int n, int n2) {
        block76: {
            CallSite callSite;
            long l;
            block75: {
                LongState5 longState52;
                long l2;
                long l3;
                long l4;
                block73: {
                    block74: {
                        int n3;
                        block72: {
                            long l5;
                            block70: {
                                block71: {
                                    LongState5 longState53;
                                    CollectionHolder2 collectionHolder22;
                                    boolean bl2;
                                    block69: {
                                        Object object;
                                        CallSite callSite2;
                                        int n4;
                                        block68: {
                                            long l6;
                                            ClientData42 clientData422;
                                            block66: {
                                                block77: {
                                                    block67: {
                                                        LongState5 longState54;
                                                        LongState22 longState225;
                                                        long l7 = l = d ^ 0x6ECEDDE33A1CL;
                                                        l4 = l7 ^ 0x642D29396BFFL;
                                                        l3 = l7 ^ 0x66E533039AD3L;
                                                        CallSite callSite3 = ZkmStringPool.a("r", (long)7820620971851403196L, (long)l);
                                                        try {
                                                            longState225 = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)7847218513295794649L, (long)l) != false ? longState223 : longState222;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                                        }
                                                        LongState22 longState226 = longState225;
                                                        clientData422 = new ClientData42(longState226, longState224);
                                                        l6 = 0L;
                                                        try {
                                                            longState54 = longState5;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                                            }
                                                            catch (IllegalStateException illegalStateException2) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)7916346542854989230L, (long)l);
                                                                }
                                                                catch (IllegalStateException illegalStateException3) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)illegalStateException3, (long)7916346542854989230L, (long)l);
                                                                    }
                                                                    catch (IllegalStateException illegalStateException4) {
                                                                        throw ZkmStringPool.a("r", (Object)illegalStateException4, (long)7916346542854989230L, (long)l);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (longState54 == null) break block66;
                                                            if (!map.containsKey(clientData422)) break block67;
                                                        }
                                                        ++longState5.D;
                                                        break block77;
                                                    }
                                                    ++longState5.C;
                                                }
                                                l6 = System.nanoTime();
                                            }
                                            CollectionHolder2 collectionHolder23 = collectionHolder2;
                                            VectorHelper11 vectorHelper112 = vectorHelper11;
                                            n4 = map.computeIfAbsent(clientData422, clientData42 -> {
                                                long l = d ^ 0x2DF633948EA5L;
                                                long l2 = l ^ 0x22548EF2D9ACL;
                                                Object[] objectArray = new Object[6];
                                                objectArray[5] = (double)ZkmStringPool.a("\u00fd", (Object)collectionHolder23, (long)-2810222462147821084L, (long)l);
                                                objectArray[4] = l2;
                                                objectArray[3] = (double)ZkmStringPool.a("\u00fd", (Object)collectionHolder23, (long)-2803528866919797101L, (long)l);
                                                objectArray[2] = (double)ZkmStringPool.a("\u00fd", (Object)vectorHelper112, (long)-2715461148267559686L, (long)l);
                                                objectArray[1] = ZkmStringPool.a("\u00fd", (Object)clientData42, (long)-2314896294218233831L, (long)l);
                                                objectArray[0] = ZkmStringPool.a("\u00fd", (Object)clientData42, (long)-2695615681877440395L, (long)l);
                                                return (int)ZkmStringPool.a("r", (Object)objectArray, (long)-2657109642280741666L, (long)l);
                                            });
                                            try {
                                                if (longState5 == null) break block68;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                            }
                                            longState5.E += System.nanoTime() - l6;
                                        }
                                        try {
                                            callSite2 = ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)7847218513295794649L, (long)l);
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                            }
                                            catch (IllegalStateException illegalStateException5) {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException5, (long)7916346542854989230L, (long)l);
                                            }
                                        }
                                        {
                                            object = callSite2 != false ? n4 : (Object)(ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)7920625989352998782L, (long)l) + n4);
                                        }
                                        try {
                                            if (object <= n) break block69;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                            }
                                            catch (IllegalStateException illegalStateException6) {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException6, (long)7916346542854989230L, (long)l);
                                            }
                                        }
                                        {
                                            if (longState5 == null) return false;
                                        }
                                        ++longState5.F;
                                        return false;
                                    }
                                    try {
                                        bl2 = bl;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                        }
                                        catch (IllegalStateException illegalStateException7) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException7, (long)7916346542854989230L, (long)l);
                                            }
                                            catch (IllegalStateException illegalStateException8) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)illegalStateException8, (long)7916346542854989230L, (long)l);
                                                }
                                                catch (IllegalStateException illegalStateException9) {
                                                    throw ZkmStringPool.a("r", (Object)illegalStateException9, (long)7916346542854989230L, (long)l);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (!bl2) return true;
                                        collectionHolder22 = collectionHolder2;
                                    }
                                    if (ZkmStringPool.a("\u00fd", (Object)collectionHolder22, (long)8052076499602558393L, (long)l).isEmpty()) {
                                        try {
                                            if (ZkmStringPool.a("\u00fd", (Object)collectionHolder2, (long)7991862871679907544L, (long)l) == null) {
                                                return true;
                                            }
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                        }
                                    }
                                    l5 = 0L;
                                    try {
                                        longState53 = longState5;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                                        }
                                        catch (IllegalStateException illegalStateException10) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException10, (long)7916346542854989230L, (long)l);
                                            }
                                            catch (IllegalStateException illegalStateException11) {
                                                throw ZkmStringPool.a("r", (Object)illegalStateException11, (long)7916346542854989230L, (long)l);
                                            }
                                        }
                                    }
                                    {
                                        if (longState53 == null) break block70;
                                        if (map2.containsKey(longState223)) break block71;
                                    }
                                    ++longState5.G;
                                }
                                l5 = System.nanoTime();
                            }
                            n3 = map2.computeIfAbsent(longState223, longState22 -> {
                                long l = d ^ 0x6D3D7FDA5D22L;
                                long l2 = l ^ 0x5246B3D53B07L;
                                Object[] objectArray = new Object[3];
                                objectArray[2] = longState22;
                                objectArray[1] = l2;
                                objectArray[0] = collectionHolder2;
                                return (int)ZkmStringPool.a("r", (Object)objectArray, (long)744567008191757916L, (long)l);
                            });
                            try {
                                if (longState5 == null) break block72;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                            }
                            longState5.H += System.nanoTime() - l5;
                        }
                        try {
                            if (n3 > n2) break block73;
                        }
                        catch (IllegalStateException illegalStateException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                            }
                            catch (IllegalStateException illegalStateException12) {
                                throw ZkmStringPool.a("r", (Object)illegalStateException12, (long)7916346542854989230L, (long)l);
                            }
                        }
                        {
                            if (longState5 == null) break block74;
                        }
                        ++longState5.K;
                    }
                    blArray[0] = true;
                    return false;
                }
                Vec3 vec3 = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7926305133840405173L, (long)l).add(ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7820034317181828874L, (long)l).scale(n));
                Object[] objectArray = new Object[3];
                objectArray[2] = ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7820034317181828874L, (long)l);
                objectArray[1] = l3;
                objectArray[0] = longState224;
                Vec3 vec32 = vec3.add(ZkmStringPool.a("r", (Object)objectArray, (long)7883149391452506876L, (long)l).scale(n2 - ZkmStringPool.a("\u00fd", (Object)vectorHelper11, (long)7941922146578697729L, (long)l) - n - 1));
                try {
                    l2 = longState5 != null ? System.nanoTime() : 0L;
                }
                catch (IllegalStateException illegalStateException) {
                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                }
                long l8 = l2;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l4;
                objectArray2[2] = vec32;
                objectArray2[1] = vec3;
                objectArray2[0] = collectionHolder2;
                callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)7966401748967267800L, (long)l);
                try {
                    longState52 = longState5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException13) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException13, (long)7916346542854989230L, (long)l);
                    }
                }
                {
                    if (longState52 == null) break block75;
                }
                ++longState5.I;
                longState5.J += System.nanoTime() - l8;
            }
            try {
                if (callSite == false) {
                    return true;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
            }
            try {
                if (longState5 == null) break block76;
            }
            catch (IllegalStateException illegalStateException) {
                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7916346542854989230L, (long)l);
            }
            ++longState5.K;
        }
        blArray[0] = true;
        return false;
    }

    static {
        d = 61372363920023L;
        g = new HashMap(13);
        a = Executors.newSingleThreadExecutor(Thread.ofPlatform().daemon().name("Boze-PearlCatch").factory());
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

