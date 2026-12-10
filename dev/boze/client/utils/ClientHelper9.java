/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.VectorHelper7;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientHelper9 {
    private static final long a = 73542872843294L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 a(Object[] var0) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block20: {
                            block21: {
                                var6_1 = (Vec3)var0[0];
                                var4_2 = ((Float)var0[1]).floatValue();
                                var5_3 = ((Float)var0[2]).floatValue();
                                var1_4 = (Boolean)var0[3];
                                var2_5 = (Long)var0[4];
                                var2_5 = ClientHelper9.a ^ var2_5;
                                v0 = new Object[2];
                                v0[1] = Float.valueOf(var4_2);
                                v0[0] = Float.valueOf(var5_3);
                                var10_6 = VectorHelper7.a(v0);
                                var11_7 = var5_3 * 0.017453292f;
                                var12_8 = Math.sqrt(var10_6.x * var10_6.x + var10_6.z * var10_6.z);
                                var14_9 = var6_1.horizontalDistance();
                                var16_10 = var10_6.length();
                                var18_11 = Math.cos(var11_7);
                                var18_11 = var18_11 * var18_11 * Math.min(1.0, var16_10 / 0.4);
                                var7_12 = ZkmStringPool.a("r", (long)5935504818250811725L, (long)var2_5);
                                var6_1 = var6_1.add(0.0, 0.08 * (-1.0 + var18_11 * 0.75), 0.0);
                                
                                cfr_temp_0 = var6_1.y - 0.0;
                                v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                if (var7_12 == null) break block20;
                            
                                {
                                    if (v1 >= 0) break block21;
                                    cfr_temp_1 = var12_8 - 0.0;
                                    ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) <= 0) goto lbl38
                                }
lbl-1000:
                                // 1 sources

                                {
                                    var8_13 = var6_1.y * -0.1 * var18_11;
                                    var6_1 = var6_1.add(var10_6.x * var8_13 / var12_8, var8_13, var10_6.z * var8_13 / var12_8);
                                }
                            }
                            v1 = (cfr_temp_2 = var11_7 - 0.0f) == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                        }
                        
                        if (var7_12 == null) break block22;
                    
                        {
                            if (v1 >= 0) break block23;
                            cfr_temp_3 = var12_8 - 0.0;
                            ** if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1)) <= 0) goto lbl57
                        }
lbl-1000:
                        // 1 sources

                        {
                            var8_13 = var14_9 * (double)(-Mth.sin((double)var11_7)) * 0.04;
                            var6_1 = var6_1.add(-var10_6.x * var8_13 / var12_8, var8_13 * 3.2, -var10_6.z * var8_13 / var12_8);
                        }
                    }
                    v1 = (cfr_temp_4 = var12_8 - 0.0) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                }
                
                if (var7_12 == null) break block24;
                if (v1 <= 0) break block25;
            
                var6_1 = var6_1.add((var10_6.x / var12_8 * var14_9 - var6_1.x) * 0.1, 0.0, (var10_6.z / var12_8 * var14_9 - var6_1.z) * 0.1);
            }
            var6_1 = var6_1.multiply(0.9900000095367432, 0.9800000190734863, 0.9900000095367432);
            v1 = (double)var1_4;
        }
        if (v1 == false) return var6_1;
        return var6_1.add(var10_6.x * 0.1 + (var10_6.x * 1.5 - var6_1.x) * 0.5, var10_6.y * 0.1 + (var10_6.y * 1.5 - var6_1.y) * 0.5, var10_6.z * 0.1 + (var10_6.z * 1.5 - var6_1.z) * 0.5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        float f = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        long l2 = (l = a ^ l) ^ 0x115153B2D2F7L;
        float f2 = 0.0f;
        CallSite callSite = ZkmStringPool.a("r", (long)4951274159205818276L, (long)l);
        double d = Double.MAX_VALUE;
        float f3 = -10.0f;
        while (f3 <= 10.0f) {
            block10: {
                block12: {
                    double d2;
                    block11: {
                        Vec3 vec32 = vec3;
                        for (int i = 0; i < (int)b; ++i) {
                            Object[] objectArray2 = new Object[5];
                            objectArray2[4] = l2;
                            objectArray2[3] = bl;
                            objectArray2[2] = Float.valueOf(f3);
                            objectArray2[1] = Float.valueOf(f);
                            objectArray2[0] = vec32;
                            vec32 = ClientHelper9.a(objectArray2);
                            
                            if (callSite != null) {
                                continue;
                            }
                            break block10;
                        
                        }
                        
                        d2 = Math.abs(vec32.y);
                        if (callSite == null) break block11;
                    
                        {
                            if (!(d2 < d)) break block12;
                        }
                        d2 = Math.abs(vec32.y);
                    }
                    d = d2;
                    f2 = f3;
                }
                f3 += 0.1f;
            }
            if (callSite != null) continue;
        }
        return f2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3AA9CCFF1CA1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2439383802274213320L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

