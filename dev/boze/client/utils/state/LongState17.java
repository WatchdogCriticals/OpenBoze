/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

public class LongState17 {
    private static final long a = 117472905674590L;

    private static double a(Object[] objectArray) {
        double d;
        double d2;
        block5: {
            long l;
            block6: {
                l = (Long)objectArray[0];
                d2 = (Double)objectArray[1];
                l = a ^ l;
                double d3 = d2;
                d2 %= Math.PI * 2;
                CallSite callSite = ZkmStringPool.a("r", (long)-745028183295840581L, (long)l);
                
                double d4 = Math.abs(d2) - Math.PI;
                d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                if (callSite == null) break block5;
                if (d <= 0) break block6;
            
                d2 -= Math.PI * 2;
            }
            
            double d5 = Math.abs(d2) - 1.5707963267948966;
            d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
        
        }
        if (d > 0) {
            d2 = Math.PI - d2;
        }
        return d2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static double b(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block5: {
            long l = (Long)objectArray[0];
            d3 = (Double)objectArray[1];
            long l2 = (l = a ^ l) ^ 0x51EC25EFDDE2L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = d3;
            objectArray2[0] = l2;
            d3 = LongState17.a(objectArray2);
            CallSite callSite = ZkmStringPool.a("r", (long)1663266337369148423L, (long)l);
            
            d2 = Math.abs(d3);
            d = 0.7853981633974483;
            if (callSite == null) return Math.cos(d2 - d);
        
            if (!(d2 <= d)) break block5;
            return Math.sin(d3);
        }
        d2 = 1.5707963267948966;
        d = d3;
        return Math.cos(d2 - d);
    }

    public static double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x5239145493B0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d + 1.5707963267948966;
        objectArray2[0] = l2;
        return LongState17.b(objectArray2);
    }
}

