/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.ClientAccessor24;
import java.lang.invoke.CallSite;
import java.util.ArrayDeque;
import java.util.Queue;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LongState9 {
    private final Queue a = new ArrayDeque();
    private final ClientAccessor24 b;
    private static int[] c;
    private static final long d;

    public LongState9(ClientAccessor24 clientAccessor24) {
        this.b = clientAccessor24;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public synchronized Object a(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                l = d ^ l;
                callSite = ZkmStringPool.a("r", (long)-7919407694190987433L, (long)l);
                
                object = this.a;
                if (callSite != null) break block10;
            
                {
                    if (object.size() <= 0) break block11;
                    return this.a.poll();
                }
            }
            object = this.b.a();
        }
        
        if (callSite == null) return object;
    
        {
            ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-7862855856986038187L, (long)l) == false ? 1 : 0) != 0, (long)-7853824695984680576L, (long)l);
        }
        return object;
    }

    public synchronized void a(Object[] objectArray) {
        Object object = objectArray[0];
        this.a.offer(object);
    }

    public static void b(int[] nArray) {
        c = nArray;
    }

    public static int[] b() {
        return c;
    }

    static {
        d = 86995132532240L;
        long l = d ^ 0x72D41D22FA8DL;
        if (ZkmStringPool.a("r", (long)4132279010645744663L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new int[2], (long)4184319594566401879L, (long)l);
        }
    }
}

