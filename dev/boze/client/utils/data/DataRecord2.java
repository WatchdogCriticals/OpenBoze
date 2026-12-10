/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.trading.MerchantOffers
 */
package dev.boze.client.utils.data;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.item.trading.MerchantOffers;

public final class DataRecord2
extends Record {
    private final MerchantOffers bJ;
    private final int bK;
    private final long a;

    public DataRecord2(MerchantOffers merchantOffers, int n, long l) {
        this.bJ = merchantOffers;
        this.bK = n;
        this.a = l;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord2.class, "bJ;bK;a", "bJ", "bK", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord2.class, "bJ;bK;a", "bJ", "bK", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord2.class, "bJ;bK;a", "bJ", "bK", "a"}, this, object);
    }

    public MerchantOffers bJ() {
        return this.bJ;
    }

    public int bK() {
        return this.bK;
    }
}

