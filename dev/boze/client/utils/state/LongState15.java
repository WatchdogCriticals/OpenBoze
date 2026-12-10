/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.math.BigDecimal;
import java.math.RoundingMode;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LongState15 {
    private static final long a = 102898744771462L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] var0) {
        block24: {
            block22: {
                block23: {
                    var1_1 = (Long)var0[0];
                    var3_2 = (Double)var0[1];
                    var5_3 = (Double)var0[2];
                    var1_1 = LongState15.a ^ var1_1;
                    var7_4 = ZkmStringPool.a("r", (long)-7733798359629803586L, (long)var1_1);
                    
                    cfr_temp_0 = var5_3 - 0.5;
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var7_4 == null) break block22;
                
                    {
                        if (v0 >= 0) break block23;
                        cfr_temp_1 = var3_2 + var5_3 - Math.ceil(var3_2);
                        ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) < 0) goto lbl27
                    }
lbl26:
                    // 1 sources

                    return Math.ceil(var3_2);
                }
                
                cfr_temp_2 = var5_3 - 0.5;
                v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
            
            }
            
            if (v0 >= 0) break block24;
        
            {
                v9 = var3_2 - var5_3;
                v10 = Math.floor(var3_2);
                if (var7_4 == null) return v9 * v10;
                if (!(v9 <= v10)) break block24;
                return Math.floor(var3_2);
            }
        }
        v9 = var5_3;
        v10 = Math.round(var3_2 * (1.0 / var5_3));
        return v9 * v10;
    }

    public static float a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        int n = (Integer)objectArray[1];
        BigDecimal bigDecimal = new BigDecimal(f);
        bigDecimal = bigDecimal.setScale(n, RoundingMode.HALF_UP);
        return bigDecimal.floatValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float b(Object[] var0) {
        block24: {
            block22: {
                block23: {
                    var4_1 = ((Float)var0[0]).floatValue();
                    var1_2 = ((Float)var0[1]).floatValue();
                    var2_3 = (Long)var0[2];
                    var2_3 = LongState15.a ^ var2_3;
                    var5_4 = ZkmStringPool.a("r", (long)8849296522680967645L, (long)var2_3);
                    
                    cfr_temp_0 = (double)var1_2 - 0.5;
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var5_4 == null) break block22;
                
                    {
                        if (v0 >= 0) break block23;
                        cfr_temp_1 = (double)(var4_1 + var1_2) - Math.ceil(var4_1);
                        ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) < 0) goto lbl27
                    }
lbl26:
                    // 1 sources

                    return (float)Math.ceil(var4_1);
                }
                
                cfr_temp_2 = (double)var1_2 - 0.5;
                v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
            
            }
            
            if (v0 >= 0) break block24;
        
            {
                v9 = var4_1 - var1_2;
                if (var5_4 == null) return v9;
                if (!((double)v9 <= Math.floor(var4_1))) break block24;
                return (float)Math.floor(var4_1);
            }
        }
        v9 = var1_2 * (float)Math.round(var4_1 * (1.0f / var1_2));
        return v9;
    }
}

