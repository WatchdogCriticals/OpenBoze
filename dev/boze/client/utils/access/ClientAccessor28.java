/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.access;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

public interface ClientAccessor28 {
    public static final long c = 18604730452508L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    default public boolean m(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = l = c ^ l;
        long l3 = l2 ^ 0x6A1D388C2BADL;
        long l4 = l2 ^ 0x50BDAA9A9013L;
        CallSite callSite = ZkmStringPool.a("r", (long)6209024238496046769L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        bl = this.o(objectArray2);
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            if (!this.p(objectArray3)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    default public boolean n(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = l = c ^ l;
        long l3 = l2 ^ 0x1D3C07AAA53EL;
        long l4 = l2 ^ 0x1A112EEEABDAL;
        CallSite callSite = ZkmStringPool.a("r", (long)8696984694146870763L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        bl = this.m(objectArray2);
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            if (!this.q(objectArray3)) return false;
        }
        return true;
    }

    public boolean o(Object[] var1);

    public boolean p(Object[] var1);

    public boolean q(Object[] var1);
}

