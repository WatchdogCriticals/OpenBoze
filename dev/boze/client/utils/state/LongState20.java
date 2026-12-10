/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.state.BooleanState7;

public final class LongState20 {
    private final Object a;
    private final Object b;
    private static final long c = 17897550039191L;

    public LongState20(Object object, Object object2) {
        this.a = object;
        this.b = object2;
    }

    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0x2369EAC46F54L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.a;
        return BooleanState7.a(objectArray2);
    }

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0x4943C740CC28L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.b;
        return BooleanState7.a(objectArray2);
    }
}

