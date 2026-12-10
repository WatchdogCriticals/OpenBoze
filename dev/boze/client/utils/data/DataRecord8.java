/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.item.ItemStack;

public final class DataRecord8
extends Record {
    public final int a;
    public final ItemStack b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final float g;
    public final boolean h;
    private static final long i = 40829455433650L;

    public DataRecord8(int n, ItemStack itemStack, double d, double d2, double d3, double d4, float f, boolean bl) {
        this.a = n;
        this.b = itemStack;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = f;
        this.h = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(double d, double d2) {
        double d3;
        block18: {
            CallSite callSite;
            long l;
            block20: {
                block19: {
                    block17: {
                        l = i ^ 0x62CF4328CA88L;
                        callSite = ZkmStringPool.a("r", (long)3606182038995300388L, (long)l);
                        
                        double d4 = d - this.c;
                        d3 = d4 == 0.0 ? (byte)0 : (d4 > 0.0 ? (byte)1 : -1);
                        if (callSite == null) break block17;
                    
                        {
                            if (d3 < 0) break block18;
                        }
                        double d5 = d - (this.c + this.e);
                        d3 = d5 == 0.0 ? (byte)0 : (d5 < 0.0 ? (byte)-1 : 1);
                    }
                    
                    if (callSite == null) break block19;
                
                    {
                        if (d3 >= 0) break block18;
                    }
                    double d6 = d2 - this.d;
                    d3 = d6 == 0.0 ? (byte)0 : (d6 > 0.0 ? (byte)1 : -1);
                }
                
                if (callSite == null) break block20;
            
                {
                    if (d3 < 0) break block18;
                }
                double d7 = d2 - (this.d + this.f);
                d3 = d7 == 0.0 ? (byte)0 : (d7 < 0.0 ? (byte)-1 : 1);
            }
            
            if (callSite == null) return (boolean)d3;
            if (d3 >= 0) break block18;
        
            d3 = 1.0;
            return (boolean)d3;
        }
        d3 = 0.0;
        return (boolean)d3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord8.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord8.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord8.class, "a;b;c;d;e;f;g;h", "a", "b", "c", "d", "e", "f", "g", "h"}, this, object);
    }
}

