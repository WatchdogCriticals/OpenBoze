/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.data.ClientData2;
import java.lang.invoke.CallSite;
import java.util.concurrent.ThreadLocalRandom;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TaskHelper
extends ClientData2 {
    private int a = 0;
    private long c = System.currentTimeMillis();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int a(Object[] objectArray) {
        int n;
        double d;
        block5: {
            block6: {
                d = (Double)objectArray[0];
                long l = (Long)objectArray[1];
                CallSite callSite = ZkmStringPool.a("r", (long)4146794320339428223L, (long)l);
                
                double d2 = ThreadLocalRandom.current().nextDouble(1.0) - Math.sqrt((double)this.a + 4.0) / 3.0;
                n = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != null) break block5;
            
                {
                    if (n <= 0) break block6;
                }
                ++this.a;
                return 0;
            }
            n = (int)Math.round((double)(System.currentTimeMillis() - this.c) / (1000.0 / (d + (double)this.a)));
        }
        double d3 = n;
        this.c += (long)((double)d3 * (1000.0 / (d + (double)this.a)));
        this.a = 0;
        return (int)d3;
    }

    @Override
    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.c = System.currentTimeMillis() - (long)(1000.0 / d);
        this.a = 0;
    }
}

