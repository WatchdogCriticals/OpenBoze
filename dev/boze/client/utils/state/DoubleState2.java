/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class DoubleState2 {
    private static final DoubleState2 a = new DoubleState2();
    private double b;

    public static DoubleState2 a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        DoubleState2.a.b = d;
        return a;
    }

    public double a(Object[] objectArray) {
        return this.b;
    }
}

