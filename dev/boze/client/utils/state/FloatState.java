/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

public class FloatState {
    private static final FloatState a = new FloatState();
    public float b;

    public static FloatState a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        FloatState.a.b = f;
        return a;
    }
}

