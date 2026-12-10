/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

public class FloatState2 {
    private static final FloatState2 a = new FloatState2();
    public float b;

    public static FloatState2 a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        FloatState2.a.b = f;
        return a;
    }
}

