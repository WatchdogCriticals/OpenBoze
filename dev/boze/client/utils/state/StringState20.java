/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

public class StringState20 {
    private final String a;
    private static final long b = 58713155154040L;

    public StringState20(String string) {
        this.a = string;
    }

    public String a() {
        return this.a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        Object object2;
        block5: {
            block6: {
                long l = b ^ 0x73A8658241FFL;
                CallSite callSite = ZkmStringPool.a("r", (long)-769184852371449505L, (long)l);
                
                object2 = object;
                if (callSite != null) break block5;
            
                if (object2 instanceof StringState20) break block6;
                return false;
            }
            object2 = object;
        }
        StringState20 stringState20 = (StringState20)object2;
        return stringState20.a.equals(this.a);
    }
}

