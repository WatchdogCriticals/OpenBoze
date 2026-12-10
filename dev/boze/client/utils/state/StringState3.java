/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.Objects;

public class StringState3 {
    public final String a;
    public final String b;
    public final boolean c;
    private static String d;
    private static final long e;

    public StringState3(String string, long l, String string2, boolean bl) {
        this.a = string;
        this.b = string2 == null ? "" : string2;
        this.c = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                CallSite callSite;
                long l;
                block13: {
                    block14: {
                        l = e ^ 0x370D5D24FCABL;
                        callSite = ZkmStringPool.a("r", (long)3486456961696705127L, (long)l);
                        
                        object3 = this;
                        if (callSite == null) break block13;
                    
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                
                if (object3 == null) return false;
            
                {
                    object2 = this.getClass();
                    if (callSite == null) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        StringState3 stringState3 = (StringState3)object2;
        return Objects.equals(this.a, stringState3.a);
    }

    public int hashCode() {
        return Objects.hashCode(this.a);
    }

    public static void b(String string) {
        d = string;
    }

    public static String b() {
        return d;
    }

    static {
        e = 23342379944269L;
        long l = e ^ 0x1502ABC9F198L;
        if (ZkmStringPool.a("r", (long)4418383273599936340L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"INHXqb", (long)4504936493057232852L, (long)l);
        }
    }
}

