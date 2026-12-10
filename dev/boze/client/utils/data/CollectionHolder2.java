/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.utils.VectorHelper11;
import dev.boze.client.utils.data.DataRecord5;
import dev.boze.client.utils.state.LongState22;
import java.util.List;

public record CollectionHolder2(VectorHelper11 n, VectorHelper11 o, boolean p, int q, double r, double s, int t, LongState22 u, List v, DataRecord5 w, boolean x) {
    public CollectionHolder2 {
        list = List.copyOf(list);
    }
}

