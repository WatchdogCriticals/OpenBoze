/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ClientHelper;
import dev.boze.client.utils.ClientHelper18;
import dev.boze.client.utils.data.DataRecord27;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientHelper12 {
    private final Map a = new HashMap();
    private static final long b = 67049163997359L;
    private static final Map e = new HashMap(13);
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block39: {
            block40: {
                block35: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (DataRecord27)var1_1[1];
                    var5_4 = (var2_2 = ClientHelper12.b ^ var2_2) ^ 22476109223119L;
                    var8_5 = (long)ZkmStringPool.a("\u00fd", (Object)var4_3, (long)5541333936728453670L, (long)var2_2) << 0 ^ (long)ZkmStringPool.a("\u00fd", (Object)var4_3, (long)5482963496045180749L, (long)var2_2) & ClientHelper12.f;
                    var10_6 = this.a.computeIfAbsent(var8_5, (Function<Long, ClientHelper18>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$add$0(java.lang.Long ), (Ljava/lang/Long;)Ldev/boze/client/utils/ClientHelper18;)());
                    var7_7 = ZkmStringPool.a("r", (long)5520911125582213034L, (long)var2_2);
                    var11_8 = var10_6.a;
                    block26: for (ClientHelper18 v0 : var11_8) {
                        do {
                            block37: {
                                block38: {
                                    block36: {
                                        var13_10 = (DataRecord27)v0 /* !! */ ;
                                        
                                        v1 = Objects.equals(ZkmStringPool.a("\u00fd", (Object)var13_10, (long)5617805735477271322L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)var4_3, (long)5617805735477271322L, (long)var2_2));
                                        v2 = var7_7;
                                        if (var2_2 > 0L) {
                                            if (v2 == false) break block35;
                                        }
                                        ** GOTO lbl45
                                    
                                        {
                                            if (var7_7 == false) break block36;
                                            if (var2_2 < 0L) break block37;
                                            if (v1 == 0) break block38;
                                        }
                                        v6 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var13_10, (long)5693355980002287128L, (long)var2_2), (Object)ZkmStringPool.a("\u00fd", (Object)var4_3, (long)5693355980002287128L, (long)var2_2), (long)5644955324900363154L, (long)var2_2);
                                    }
                                    if (v6 != false) {
                                        return;
                                    }
                                }
                                v7 = var7_7;
                            }
                            if (v7 != false) continue block26;
                            v0 /* !! */  = var10_6;
                        } while (var2_2 <= 0L);
                    }
                    v1 = v0 /* !! */ .b;
                }
                
                v2 = var7_7;
lbl45:
                // 2 sources

                if (v2 == false) break block39;
            
                {
                    if (v1 == false) break block40;
                    v1 = ClientHelper.c.compare(var4_3, (DataRecord27)var11_8.get(5));
                    if (var7_7 == false) break block39;
                }
                if (var2_2 <= 0L) ** GOTO lbl79
                if (v1 < 0) break block40;
                v1 = ClientHelper.d.compare(var4_3, (DataRecord27)var11_8.get(0));
                v13 /* !! */  = var7_7;
                if (var2_2 > 0L) {
                    if (v13 /* !! */ ) {
                        if (v1 >= 0) {
                            return;
                        } else {
                            ** GOTO lbl74
                        }
                    } else {
                        ** GOTO lbl73
                    }
                }
                ** GOTO lbl88
lbl73:
                // 2 sources

                break block39;
            }
            
            var11_8.add(var4_3);
            v1 = var7_7;
lbl79:
            // 2 sources

            if (var2_2 > 0L) {
                if (v1 == 0) return;
                v1 = var11_8.size();
            }
        
        }
        
        v13 /* !! */  = false;
lbl88:
        // 2 sources

        if (v1 <= v13 /* !! */ ) {
            return;
        }
    
        v16 = new Object[2];
        v16[1] = var10_6;
        v16[0] = var5_4;
        ZkmStringPool.a("r", (Object)v16, (long)5631517719942695108L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Object[] var0) {
        block33: {
            block32: {
                block29: {
                    var2_1 = (Long)var0[0];
                    var1_2 = (ClientHelper18)var0[1];
                    var4_3 = (var2_1 = ClientHelper12.b ^ var2_1) ^ 36273664288600L;
                    var7_4 = var1_2.a;
                    var6_5 = ZkmStringPool.a("r", (long)-7422460085339702326L, (long)var2_1);
                    var8_6 = new ArrayList<E>(var7_4);
                    var8_6.sort(ClientHelper.c);
                    var9_7 = new ArrayList<DataRecord27>(0);
                    var10_8 = 0;
                    block21: while (var10_8 < 0) {
                        
                        v0 = var10_8;
                        if (var2_1 < 0L) ** GOTO lbl30
                        if (var6_5 != false) {
                        }
                        ** GOTO lbl28
                    
                        {
                            if (v0 >= var8_6.size()) ** GOTO lbl31
                        }
                        v3 = var9_7;
                        do {
                            v3.add((DataRecord27)var8_6.get(var10_8));
lbl28:
                            // 2 sources

                            ++var10_8;
                            v0 = (int)var6_5;
lbl30:
                            // 2 sources

                            if (v0 != 0) continue block21;
lbl31:
                            // 3 sources

                            v3 = new ArrayList<DataRecord27>(var7_4.size());
                        } while (var2_1 < 0L);
                    }
                    var10_9 = v3;
                    block23: for (ArrayList<E> v4 : var7_4) {
                        do {
                            block31: {
                                block30: {
                                    var12_12 = (DataRecord27)v4;
                                    
                                    v5 = new Object[3];
                                    v5[2] = var4_3;
                                    v5[1] = var12_12;
                                    v5[0] = var9_7;
                                    v6 /* !! */  = (int)ZkmStringPool.a("r", (Object)v5, (long)-7206922972351144394L, (long)var2_1);
                                    v7 = var6_5;
                                    if (var2_1 > 0L) {
                                        if (v7 == false) break block29;
                                    }
                                    ** GOTO lbl58
                                
                                    {
                                        v7 = var6_5;
lbl58:
                                        // 2 sources

                                        if (v7 == false) break block30;
                                        if (var2_1 < 0L) break block31;
                                        if (v6 /* !! */  != 0) break block30;
                                    }
                                    var10_9.add(var12_12);
                                }
                                v11 = var6_5;
                            }
                            if (v11 != false) continue block23;
                            v4 = var10_9;
                        } while (var2_1 <= 0L);
                    }
                    v4.sort(ClientHelper.d);
                    v6 /* !! */  = var11_11 = 0;
                }
                while (var11_11 < var10_9.size()) {
                    
                    v12 = var9_7.size();
                    v13 = var6_5;
                    if (var2_1 > 0L) {
                        if (v13 == false) break block32;
                    }
                    ** GOTO lbl88
                
                    {
                        v13 = var6_5;
lbl88:
                        // 2 sources

                        if (v13 == false) break block32;
                        if (v12 >= 0) break;
                    }
                    var9_7.add((DataRecord27)var10_9.get(var11_11));
                    ++var11_11;
                    if (var6_5 != false) continue;
                    if (var2_1 <= 0L) break block33;
                }
                var7_4.clear();
                v12 = (int)var7_4.addAll(var9_7);
            }
            var1_2.b = true;
        }
    }

    private static boolean a(Object[] objectArray) {
        List list = (List)objectArray[0];
        DataRecord27 dataRecord27 = (DataRecord27)objectArray[1];
        long l = (Long)objectArray[2];
        l = b ^ l;
        Iterator iterator = list.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)4542165986942000189L, (long)l);
        while (iterator.hasNext()) {
            DataRecord27 dataRecord272 = (DataRecord27)iterator.next();
            
            if (dataRecord272 == dataRecord27) {
                return true;
            }
        
            if (callSite != false) continue;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List a(Object[] objectArray) {
        ArrayList arrayList;
        long l = (Long)objectArray[0];
        l = b ^ l;
        ArrayList arrayList2 = new ArrayList();
        Iterator iterator = this.a.values().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-1416453149905476551L, (long)l);
        block2: while (iterator.hasNext()) {
            ClientHelper18 clientHelper18 = (ClientHelper18)iterator.next();
            
            do {
                if (l > 0L) {
                    arrayList = arrayList2;
                    if (callSite != false) return arrayList;
                    arrayList.addAll(clientHelper18.a);
                }
                if (callSite == false) continue block2;
            } while (l <= 0L);
            break;
        
        }
        arrayList = arrayList2;
        return arrayList;
    }

    private static /* synthetic */ ClientHelper18 lambda$add$0(Long l) {
        return new ClientHelper18();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x44D98ED20CA4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3232942309344850742L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

