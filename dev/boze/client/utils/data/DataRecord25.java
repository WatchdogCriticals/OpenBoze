/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.VectorHelper14;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class DataRecord25
extends Record {
    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;
    private static final long g = 10683944724674L;
    private static final Map j = new HashMap(13);

    public DataRecord25(double d, double d2, double d3, double d4, double d5, double d6) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
    }

    public DataRecord25 a(double d) {
        return new DataRecord25(this.a - d, this.b - d, this.c - d, this.d + d, this.e + d, this.f + d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Vec3 vec3, Vec3 vec32) {
        long l = g ^ 0x590D4E86181DL;
        double d = vec32.x - vec3.x;
        CallSite callSite = ZkmStringPool.a("r", (long)-802655634913699864L, (long)l);
        double d2 = vec32.y - vec3.y;
        double d3 = vec32.z - vec3.z;
        double[] dArray = new double[]{vec3.x - this.a, this.d - vec3.x, vec3.y - this.b, this.e - vec3.y, vec3.z - this.c, this.f - vec3.z};
        double[] dArray2 = new double[]{d, -d, d2, -d2, d3, -d3};
        double d4 = Math.max((double)ZkmStringPool.a("r", (Object)dArray, (Object)dArray2, (double)0.0, (long)-857860849193867477L, (long)l), (double)ZkmStringPool.a("r", (Object)dArray, (Object)dArray2, (double)1.0, (long)-857860849193867477L, (long)l));
        int i = 0;
        while (i < dArray.length) {
            for (int j = i + 1; j < dArray.length; ++j) {
                double d5;
                double d9 = dArray2[i] - dArray2[j];
                
                double d6 = Math.abs(d9) - 1.0E-15;
                d5 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
            
                if (d5 <= 0) continue;
                double d52 = (dArray[j] - dArray[i]) / d9;
                
                
                if (d52 < 0.0) continue;
            
            
                {
                    if (d52 > 1.0) continue;
                }
                d4 = Math.max(d4, (double)ZkmStringPool.a("r", (Object)dArray, (Object)dArray2, (double)d52, (long)-857860849193867477L, (long)l));
            }
            ++i;
        }
        return Math.max(0.0, d4);
    }

    private static double a(double[] dArray, double[] dArray2, double d) {
        double d2;
        block2: {
            long l = g ^ 0x4C8C551B3E6CL;
            double d3 = Double.POSITIVE_INFINITY;
            CallSite callSite = ZkmStringPool.a("r", (long)-3436904567003506653L, (long)l);
            for (int i = 0; i < dArray.length; ++i) {
                d2 = Math.min(d3, dArray[i] + dArray2[i] * d);
                if (callSite == false) {
                    d3 = d2;
                    continue;
                }
                break block2;
            }
            d2 = d3;
        }
        return d2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public VectorHelper14 a(Vec3 var1_1, Vec3 var2_2) {
        block35: {
            block34: {
                block33: {
                    block32: {
                        block31: {
                            block30: {
                                var3_3 = DataRecord25.g ^ 65786099975814L;
                                var6_4 = var2_2.x - var1_1.x;
                                var8_5 = var2_2.y - var1_1.y;
                                var10_6 = var2_2.z - var1_1.z;
                                var5_7 = ZkmStringPool.a("r", (long)3046410457638766963L, (long)var3_3);
                                var12_8 /* !! */  = 1.0;
                                var14_9 = null;
                                
                                if (!(var6_4 > 1.0E-7)) break block30;
                            
                                var15_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)var1_1, (double)var6_4, (double)var8_5, (double)var10_6, (double)this.a, (int)0, (double)var12_8 /* !! */ , (long)3288414115469065601L, (long)var3_3);
                                
                                if (ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2921799228224850193L, (long)var3_3) == false) break block31;
                            
                                var12_8 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2891746023542864225L, (long)var3_3);
                                var14_9 = ZkmStringPool.a("\u00fd", (Object)var15_10, (long)3108892488900120613L, (long)var3_3);
                                break block31;
                            }
                            if (var6_4 < -1.0E-7) {
                                var15_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)var1_1, (double)var6_4, (double)var8_5, (double)var10_6, (double)this.d, (int)0, (double)var12_8 /* !! */ , (long)3288414115469065601L, (long)var3_3);
                                
                                if (ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2921799228224850193L, (long)var3_3) == false) break block31;
                            
                                var12_8 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2891746023542864225L, (long)var3_3);
                                var14_9 = ZkmStringPool.a("\u00fd", (Object)var15_10, (long)3108892488900120613L, (long)var3_3);
                            }
                        }
                        
                        if (var8_5 > 1.0E-7) {
                        }
                        ** GOTO lbl50
                    
                        var15_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)var1_1, (double)var8_5, (double)var10_6, (double)var6_4, (double)this.b, (int)1, (double)var12_8 /* !! */ , (long)3288414115469065601L, (long)var3_3);
                        
                        if (ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2921799228224850193L, (long)var3_3) == false) break block32;
                    
                        var12_8 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2891746023542864225L, (long)var3_3);
                        var14_9 = ZkmStringPool.a("\u00fd", (Object)var15_10, (long)3108892488900120613L, (long)var3_3);
                    }
                    
                    break block33;
lbl50:
                    // 1 sources

                    cfr_temp_0 = var8_5 - -1.0E-7;
                    v5 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                
                    
                    if (v5 >= 0) break block33;
                
                    var15_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)var1_1, (double)var8_5, (double)var10_6, (double)var6_4, (double)this.e, (int)1, (double)var12_8 /* !! */ , (long)3288414115469065601L, (long)var3_3);
                    
                    if (ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2921799228224850193L, (long)var3_3) == false) break block33;
                
                    var12_8 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2891746023542864225L, (long)var3_3);
                    var14_9 = ZkmStringPool.a("\u00fd", (Object)var15_10, (long)3108892488900120613L, (long)var3_3);
                }
                
                if (var10_6 > 1.0E-7) {
                }
                ** GOTO lbl86
            
                var15_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)var1_1, (double)var10_6, (double)var6_4, (double)var8_5, (double)this.c, (int)2, (double)var12_8 /* !! */ , (long)3288414115469065601L, (long)var3_3);
                
                if (ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2921799228224850193L, (long)var3_3) == false) break block34;
            
                var12_8 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2891746023542864225L, (long)var3_3);
                var14_9 = ZkmStringPool.a("\u00fd", (Object)var15_10, (long)3108892488900120613L, (long)var3_3);
            }
            
            break block35;
lbl86:
            // 1 sources

            cfr_temp_1 = var10_6 - -1.0E-7;
            v11 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
        
            if (v11 < 0) {
                var15_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)var1_1, (double)var10_6, (double)var6_4, (double)var8_5, (double)this.f, (int)2, (double)var12_8 /* !! */ , (long)3288414115469065601L, (long)var3_3);
                
                if (ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2921799228224850193L, (long)var3_3) == false) break block35;
            
                var12_8 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)var15_10, (long)2891746023542864225L, (long)var3_3);
                var14_9 = ZkmStringPool.a("\u00fd", (Object)var15_10, (long)3108892488900120613L, (long)var3_3);
            }
        }
        
        v14 = var14_9 == null ? VectorHelper14.a : new VectorHelper14(true, var12_8 /* !! */ , (Vec3)var14_9);
    
        return v14;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private VectorHelper14 a(Vec3 var1_1, double var2_2, double var4_3, double var6_4, double var8_5, int var10_6, double var11_7) {
        block33: {
            var13_8 = DataRecord25.g ^ 76173520335828L;
            var15_9 = ZkmStringPool.a("r", (long)2239829126407535649L, (long)var13_8);
            
            if (var10_6 == 0) {
            }
            ** GOTO lbl18
        
            var16_10 = var1_1.x;
            var18_11 = var1_1.y;
            var20_12 = var1_1.z;
            var22_13 = this.b;
            var24_14 = this.e;
            var26_15 = this.c;
            var28_16 = this.f;
            
            break block33;
lbl18:
            // 1 sources

            v1 = var10_6;
        
            if (v1 == 1) {
                var16_10 = var1_1.y;
                var18_11 = var1_1.z;
                var20_12 = var1_1.x;
                var22_13 = this.c;
                var24_14 = this.f;
                var26_15 = this.a;
                var28_16 = this.d;
            } else {
                var16_10 = var1_1.z;
                var18_11 = var1_1.x;
                var20_12 = var1_1.y;
                var22_13 = this.a;
                var24_14 = this.d;
                var26_15 = this.b;
                var28_16 = this.e;
            }
        }
        var30_17 = (var8_5 - var16_10) / var2_2;
        
        cfr_temp_0 = 0.0 - var30_17;
        v3 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
    
        {
            if (v3 >= 0) return VectorHelper14.a;
            cfr_temp_1 = var30_17 - var11_7;
            v7 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
        }
        
        if (v7 >= 0) {
            return VectorHelper14.a;
        }
    
        var32_18 = var18_11 + var30_17 * var4_3;
        var34_19 = var20_12 + var30_17 * var6_4;
        
        cfr_temp_2 = var22_13 - 1.0E-7 - var32_18;
        v9 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
    
        {
            if (v9 >= 0) return VectorHelper14.a;
        }
        
        
        cfr_temp_3 = var32_18 - (var24_14 + 1.0E-7);
        if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1)) >= 0) return VectorHelper14.a;
    
        cfr_temp_4 = var26_15 - 1.0E-7 - var34_19;
        v13 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
    
        
        
        if (v13 >= 0) return VectorHelper14.a;
    
        cfr_temp_5 = var34_19 - (var28_16 + 1.0E-7);
        v16 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
    
        
        if (v16 < 0) return new VectorHelper14(true, var30_17, var1_1.add(ZkmStringPool.a("r", (int)var10_6, (double)var2_2, (double)var4_3, (double)var6_4, (long)2104674287393999930L, (long)var13_8).scale(var30_17)));
        return VectorHelper14.a;
    
    }

    /*
     * Exception decompiling
     */
    private static Vec3 a(int var0, double var1_1, double var3_2, double var5_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord25.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord25.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord25.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this, object);
    }
}

