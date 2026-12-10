/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

public class IntState {
    private static final IntState a = new IntState();
    public int b;

    public static IntState a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        IntState.a.b = n;
        return a;
    }
}

