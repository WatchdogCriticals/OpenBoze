/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.data.ClientData2;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LongState2
extends ClientData2 {
    private long a = System.currentTimeMillis();

    @Override
    public int a(Object[] objectArray) {
        int n;
        block4: {
            double d = (Double)objectArray[0];
            long l = (Long)objectArray[1];
            int n2 = (int)Math.round((double)(System.currentTimeMillis() - this.a) / (1000.0 / d));
            this.a += (long)((double)n2 * (1000.0 / d));
            CallSite callSite = ZkmStringPool.a("r", (long)4146794320339428223L, (long)l);
            
            n = n2;
            Object object = ZkmStringPool.a("r", (long)4066945710932282052L, (long)l);
            if (l >= 0L) {
                if (object != false) break block4;
                object = 4;
            }
            ZkmStringPool.a("r", (Object)new int[object], (long)4157202133188129648L, (long)l);
        
        }
        return n;
    }

    @Override
    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.a = System.currentTimeMillis() - (long)(1000.0 / d);
    }
}

