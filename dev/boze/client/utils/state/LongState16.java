/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LongState16 {
    private long a = System.currentTimeMillis();
    private static String b;
    private static final long c;

    public boolean a(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                double d2 = (Double)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8518903995691216171L, (long)l);
                
                double d3 = (double)(System.currentTimeMillis() - this.a) - d2;
                d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                if (callSite == null) break block2;
                if (d < 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public void a(Object[] objectArray) {
        this.a = System.currentTimeMillis();
    }

    public long a(Object[] objectArray) {
        return this.a;
    }

    public long b(Object[] objectArray) {
        return System.currentTimeMillis() - this.a;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.a = l;
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    static {
        c = 118731298383737L;
        long l = c ^ 0x3B931468CC65L;
        if (ZkmStringPool.a("r", (long)-1425074482214389973L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"jrIVi", (long)-1296417732260833863L, (long)l);
        }
    }
}

