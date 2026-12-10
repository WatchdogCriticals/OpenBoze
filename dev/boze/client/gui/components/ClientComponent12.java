/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent12
implements MinecraftAccessor {
    public static double a;
    public String b;
    public double c;
    public double d;
    public double e;
    public double f;
    private static final long j;

    public ClientComponent12(String string, double d, double d2, double d3, double d4) {
        this.b = string;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
    }

    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        ((Integer)objectArray[3]).intValue();
        return false;
    }

    public boolean b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        ((Integer)objectArray[3]).intValue();
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[5];
        return false;
    }

    public boolean c(Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        ((Integer)objectArray[0]).intValue();
        ((Integer)objectArray2[1]).intValue();
        ((Long)objectArray2[2]).longValue();
        ((Integer)objectArray2[3]).intValue();
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] var0) {
        block20: {
            block22: {
                block21: {
                    block19: {
                        var1_1 = (Double)var0[0];
                        var3_2 = (Double)var0[1];
                        var5_3 = (Double)var0[2];
                        var7_4 = (Double)var0[3];
                        var9_5 = (Long)var0[4];
                        var11_6 = (Double)var0[5];
                        var13_7 = (Double)var0[6];
                        var9_5 = ClientComponent12.j ^ var9_5;
                        var15_8 = ZkmStringPool.a("r", (long)-7727802265184146566L, (long)var9_5);
                        
                        v0 = var1_1 == var5_3 ? 0 : (var1_1 > var5_3 ? 1 : -1);
                        if (var15_8 == null) break block19;
                    
                        {
                            if (v0 < 0) break block20;
                        }
                        cfr_temp_0 = var1_1 - (var5_3 + var11_6);
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                    
                    v3 = var15_8;
                    if (var9_5 >= 0L) {
                        if (v3 == null) break block21;
                    }
                    ** GOTO lbl40
                
                    {
                        if (v0 > 0) break block20;
                    }
                    v0 = var3_2 == var7_4 ? 0 : (var3_2 > var7_4 ? 1 : -1);
                }
                
                v3 = var15_8;
lbl40:
                // 2 sources

                if (var9_5 > 0L) {
                    if (v3 == null) break block22;
                }
                ** GOTO lbl55
            
                {
                    if (v0 < 0) break block20;
                }
                cfr_temp_1 = var3_2 - (var7_4 + var13_7);
                v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
            }
            
            v3 = var15_8;
lbl55:
            // 2 sources

            if (v3 == null) return (boolean)v0;
            if (v0 > 0) break block20;
        
            v0 = (double)true;
            return (boolean)v0;
        }
        v0 = (double)false;
        return (boolean)v0;
    }

    static {
        j = 95856160600044L;
        a = 1.2;
    }
}

