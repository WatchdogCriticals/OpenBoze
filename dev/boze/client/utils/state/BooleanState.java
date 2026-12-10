/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BooleanState {
    private static final BooleanState a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    private static final long i;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BooleanState a(Object[] objectArray) {
        BooleanState booleanState;
        block5: {
            boolean bl = (Boolean)objectArray[0];
            boolean bl2 = (Boolean)objectArray[1];
            boolean bl3 = (Boolean)objectArray[2];
            boolean bl4 = (Boolean)objectArray[3];
            boolean bl5 = (Boolean)objectArray[4];
            boolean bl6 = (Boolean)objectArray[5];
            boolean bl7 = (Boolean)objectArray[6];
            long l = (Long)objectArray[7];
            l = i ^ l;
            BooleanState.a.b = bl;
            BooleanState.a.c = bl2;
            CallSite callSite = ZkmStringPool.a("r", (long)-4207683249232574518L, (long)l);
            
            BooleanState.a.d = bl3;
            BooleanState.a.e = bl4;
            BooleanState.a.f = bl5;
            BooleanState.a.g = bl6;
            BooleanState.a.h = bl7;
            booleanState = a;
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-4183780473047540104L, (long)l) == false ? (byte)1 : 0) != 0, (long)-4238023130329593938L, (long)l);
            }
        }
        return booleanState;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = i ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-4068082891437537830L, (long)l);
        
        bl = this.b;
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (this.c) return true;
        }
        if (this.d) return true;
        if (!this.e) return false;
        return true;
    }

    public void a(Object[] objectArray) {
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = false;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        boolean bl = this.b;
        boolean bl2 = this.e;
        this.b = this.c;
        this.c = bl;
        this.e = this.d;
        this.d = bl2;
        CallSite callSite = ZkmStringPool.a("r", (long)-7176636146113716682L, (long)l);
        
        if (ZkmStringPool.a("r", (long)-7202380872673048700L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)"jSiTAb", (long)-6965980717198276351L, (long)l);
        }
    
    }

    static {
        i = 108578297864948L;
        a = new BooleanState();
    }
}

