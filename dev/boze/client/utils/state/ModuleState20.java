/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ModuleHelper;
import dev.boze.client.utils.state.BooleanState3;
import java.lang.invoke.CallSite;
import java.util.LinkedList;

public class ModuleState20
extends ModuleHelper {
    private static final ModuleState20 c;
    public double d;
    public double e;
    public double f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final LinkedList l = new LinkedList();
    public boolean m = false;
    private static final long n;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        block12: {
            block13: {
                var2_2 = (BooleanState3)var1_1[0];
                var3_3 = (Long)var1_1[1];
                var3_3 = ModuleState20.n ^ var3_3;
                var5_4 = ZkmStringPool.a("r", (long)3415218672165734679L, (long)var3_3);
                
                v0 = var2_2.a;
                if (var5_4 != false) break block12;
            
                {
                    if (!v0) break block13;
                    ** if (this.a((Object[])new Object[0])) goto lbl26
                }
lbl-1000:
                // 1 sources

                {
                    this.b(new Object[]{true});
                    this.g = var2_2.c;
                    this.h = var2_2.d;
                }
            }
            v0 = this.l.add(var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ModuleState20 a(Object[] objectArray) {
        ModuleState20 moduleState20;
        block5: {
            double d = (Double)objectArray[0];
            double d2 = (Double)objectArray[1];
            long l = (Long)objectArray[2];
            double d3 = (Double)objectArray[3];
            float f = ((Float)objectArray[4]).floatValue();
            float f2 = ((Float)objectArray[5]).floatValue();
            boolean bl = (Boolean)objectArray[6];
            boolean bl2 = (Boolean)objectArray[7];
            int n = (Integer)objectArray[8];
            boolean bl3 = (Boolean)objectArray[9];
            long l2 = (l << 8 | (long)n << 56 >>> 56) ^ ModuleState20.n;
            ModuleState20.c.d = d;
            ModuleState20.c.e = d2;
            CallSite callSite = ZkmStringPool.a("r", (long)-276731695832739584L, (long)l2);
            
            ModuleState20.c.f = d3;
            ModuleState20.c.g = f;
            ModuleState20.c.h = f2;
            ModuleState20.c.i = bl;
            ModuleState20.c.j = bl2;
            ModuleState20.c.k = bl3;
            ModuleState20.c.l.clear();
            ModuleState20.c.m = false;
            c.b(new Object[]{false});
            moduleState20 = c;
            if (callSite != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-216623865504454794L, (long)l2) == false ? (byte)1 : 0) != 0, (long)-278704186912801120L, (long)l2);
            }
        }
        return moduleState20;
    }

    static {
        n = 107256051308916L;
        c = new ModuleState20();
    }
}

