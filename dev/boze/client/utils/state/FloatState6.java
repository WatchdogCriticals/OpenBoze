/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FloatState6 {
    private static float a;
    private static final long b;

    public static void a(Object[] objectArray) {
        a = Math.min(6.0f, a + 0.1f);
    }

    public static boolean a(Object[] objectArray) {
        float f;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = b ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1574498470721571646L, (long)l);
                
                float f2 = a - 1.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite != false) break block2;
                if (f < 0) break block3;
            
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    public static void b(Object[] objectArray) {
        a = Math.max(0.0f, a - 1.0f);
    }

    public static int a(Object[] objectArray) {
        return (int)a;
    }

    static {
        b = 16591070284683L;
        a = 0.0f;
    }
}

