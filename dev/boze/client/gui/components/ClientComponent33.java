/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent33
implements MinecraftAccessor {
    public String a;
    public double b;
    public double c;
    public double d;
    public double e;
    private static int[] f;
    private static final long z;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent33(long l, String string, double d, double d2) {
        block5: {
            l = z ^ l;
            this.a = string;
            this.d = Math.min(d * 1280.0 * GuiHelper4.a, (double)ClientComponent33.l.getWindow().getGuiScaledWidth());
            this.e = Math.min(d2 * 720.0 * GuiHelper4.a, (double)ClientComponent33.l.getWindow().getGuiScaledHeight());
            CallSite callSite = ZkmStringPool.a("r", (long)4594298410599366777L, (long)l);
            
            this.b = (double)ClientComponent33.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
            this.c = (double)ClientComponent33.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)4487745058537458931L, (long)l) == false ? 1 : 0) != 0, (long)4586834958474558758L, (long)l);
            }
        }
    }

    public ClientComponent33(String string, double d, double d2, boolean bl) {
        this.a = string;
        this.d = d;
        this.e = d2;
        this.b = (double)l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
        this.c = (double)l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
    }

    public void a(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ((Integer)objectArray[1]).intValue();
        ((Integer)objectArray[2]).intValue();
        ((Long)objectArray[3]).longValue();
        float f = ((Float)objectArray[4]).floatValue();
    }

    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        double d2 = (Double)objectArray[2];
        this.b = d;
        this.c = d2;
    }

    public boolean a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        double d2 = (Double)objectArray[2];
        ((Integer)objectArray[3]).intValue();
        return false;
    }

    public void c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        ((Integer)objectArray[2]).intValue();
    }

    public boolean b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d3 = (Double)objectArray[3];
        ((Long)objectArray[4]).longValue();
        double d4 = (Double)objectArray[5];
        return false;
    }

    public boolean c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        return false;
    }

    public boolean d(Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        ((Long)objectArray[0]).longValue();
        ((Integer)objectArray2[1]).intValue();
        ((Integer)objectArray2[2]).intValue();
        ((Integer)objectArray2[3]).intValue();
        return false;
    }

    public void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ((Integer)objectArray[1]).intValue();
    }

    public void e(Object[] objectArray) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] var0) {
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
                        var9_5 = ClientComponent33.z ^ var9_5;
                        var15_8 = ZkmStringPool.a("r", (long)9077926263075209792L, (long)var9_5);
                        
                        v0 = var1_1 == var5_3 ? 0 : (var1_1 > var5_3 ? 1 : -1);
                        if (var15_8 == null) break block19;
                    
                        {
                            if (v0 < 0) break block20;
                        }
                        cfr_temp_0 = var1_1 - (var5_3 + var11_6);
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                    
                    v3 = var15_8;
                    if (var9_5 > 0L) {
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

    public static void b(int[] nArray) {
        f = nArray;
    }

    public static int[] a() {
        return f;
    }

    static {
        z = 139815216788694L;
        long l = z ^ 0x7262304111DDL;
        if (ZkmStringPool.a("r", (long)-6799773257381114111L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new int[2], (long)-6832179698053603333L, (long)l);
        }
    }
}

