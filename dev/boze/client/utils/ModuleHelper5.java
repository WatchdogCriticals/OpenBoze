/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModuleHelper5 {
    private static Module a;
    private static int b;
    private static double c;
    private static boolean d;
    private static int[] e;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block19: {
            var1_1 = (Module)var0[0];
            var6_2 = (Integer)var0[1];
            var2_3 = (Double)var0[2];
            var4_4 = (Long)var0[3];
            var4_4 = ModuleHelper5.f ^ var4_4;
            var7_5 = ZkmStringPool.a("r", (long)6544888168554769270L, (long)var4_4);
            
            
            if (var1_1 == ModuleHelper5.a) {
            }
            ** GOTO lbl-1000
        
            ModuleHelper5.b = var6_2;
            ModuleHelper5.c = var2_3;
            ModuleHelper5.d = true;
        
            
            return;
        
lbl-1000:
            // 1 sources

            {
                if (var6_2 > ModuleHelper5.b) break block19;
            }
            if (ModuleHelper5.d != false) return;
        }
        ModuleHelper5.a = var1_1;
        ModuleHelper5.b = var6_2;
        ModuleHelper5.c = var2_3;
        ModuleHelper5.d = true;
    }

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        l = f ^ l;
        
        if (a == module) {
            ModuleHelper5.c(new Object[0]);
        }
    
    }

    public static void c(Object[] objectArray) {
        a = null;
        b = 0;
        c = 1.0;
        d = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        boolean bl;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                long l2 = (l = f ^ l) ^ 0x63C91D028B61L;
                CallSite callSite = ZkmStringPool.a("r", (long)236477833027220202L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                bl = ClientComponent80.b(objectArray2);
                if (callSite == null) break block7;
            
                {
                    if (bl) break block8;
                }
                d = false;
            }
            bl = d;
        }
        
        if (!bl) return 1.0;
        double d = c;
        return d;
    
    }

    static {
        f = 98844399413489L;
        long l = f ^ 0x14AAE6CB7BA5L;
        d = false;
        ZkmStringPool.a("r", (Object)new int[2], (long)-3148117817774553567L, (long)l);
    }

    public static void b(int[] nArray) {
        e = nArray;
    }

    public static int[] b() {
        return e;
    }
}

