/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LongState11 {
    private static final long a = 72159226358402L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float[] a(Object[] var0) {
        block36: {
            block37: {
                block35: {
                    block34: {
                        block33: {
                            block32: {
                                var2_1 = (Integer)var0[0];
                                var5_2 = (Integer)var0[1];
                                var3_3 = (Long)var0[2];
                                var1_4 = (Integer)var0[3];
                                var3_3 = LongState11.a ^ var3_3;
                                var13_5 = new float[3];
                                var6_6 = ZkmStringPool.a("r", (long)-4201875850341926271L, (long)var3_3);
                                
                                v0 = var2_1;
                            
                                {
                                    var14_7 = v0 > var5_2 ? var2_1 : var5_2;
                                }
                                
                                if (var1_4 <= var14_7) break block32;
                            
                                var14_7 = var1_4;
                            }
                            
                            v4 = var2_1;
                            v5 = var5_2;
                        
                            var15_8 = v4 < v5 ? var2_1 : var5_2;
                            
                            if (var1_4 >= var15_8) break block33;
                        
                            var15_8 = var1_4;
                        }
                        var11_9 = (double)var14_7 / 255.0;
                        
                        v8 = var14_7;
                    
                        {
                            if (v8 == 0) break block34;
                        }
                        var9_10 = (double)(var14_7 - var15_8) / (double)var14_7;
                        
                        break block35;
                    
                    }
                    var9_10 = 0.0;
                }
                
                if (var9_10 == 0.0) {
                }
                ** GOTO lbl69
            
                var7_11 = 0.0;
                
                break block36;
lbl69:
                // 1 sources

                v14 = var14_7 - var2_1;
            
                var16_12 = (double)v14 / (double)(var14_7 - var15_8);
                var18_13 = (double)(var14_7 - var5_2) / (double)(var14_7 - var15_8);
                var20_14 = (double)(var14_7 - var1_4) / (double)(var14_7 - var15_8);
                
                if (var2_1 == var14_7) {
                }
                ** GOTO lbl85
            
                var7_11 = var20_14 - var18_13;
                
                break block37;
lbl85:
                // 1 sources

                v17 = var5_2;
                v18 = var14_7;
            
                var7_11 = v17 == v18 ? 2.0 + var16_12 - var20_14 : 4.0 + var18_13 - var16_12;
            }
            var7_11 /= 6.0;
            
            if (!(var7_11 < 0.0)) break block36;
        
            var7_11 += 1.0;
        }
        var13_5[0] = (float)var7_11;
        var13_5[1] = (float)var9_10;
        var13_5[2] = (float)var11_9;
        return var13_5;
    }

    public static int[] a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        block15: {
            long l;
            block14: {
                double d6;
                block13: {
                    l = (Long)objectArray[0];
                    d6 = (Double)objectArray[1];
                    d5 = (Double)objectArray[2];
                    d4 = (Double)objectArray[3];
                    l = a ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)780805993571055099L, (long)l);
                    
                    if (!(d5 <= 0.0)) break block13;
                
                    double d7 = d4;
                    double d8 = d4;
                    double d9 = d4;
                    return new int[]{(int)(d7 * 255.0), (int)(d8 * 255.0), (int)(d9 * 255.0)};
                }
                d3 = d6;
                
                if (!(d3 >= 360.0)) break block14;
            
                d3 = 0.0;
            }
            
            if (!(d3 < 0.0)) break block15;
        
            d3 = 359.0;
        }
        int n = (int)(d3 /= 60.0);
        double d10 = d3 - (double)n;
        double d11 = d4 * (1.0 - d5);
        double d12 = d4 * (1.0 - d5 * d10);
        double d13 = d4 * (1.0 - d5 * (1.0 - d10));
        return new int[]{(int)(d2 * 255.0), (int)(d * 255.0), (int)((switch (n) {
            case 0 -> {
                d2 = d4;
                d = d13;
                yield d11;
            }
            case 1 -> {
                d2 = d12;
                d = d4;
                yield d11;
            }
            case 2 -> {
                d2 = d11;
                d = d4;
                yield d13;
            }
            case 3 -> {
                d2 = d11;
                d = d12;
                yield d4;
            }
            case 4 -> {
                d2 = d13;
                d = d11;
                yield d4;
            }
            default -> {
                d2 = d4;
                d = d11;
                yield d12;
            }
        }) * 255.0)};
    }
}

