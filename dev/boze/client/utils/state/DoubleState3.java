/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;

public class DoubleState3 {
    public double a;
    public double b = -1.0;
    public boolean c = true;
    public double d = 0.0;
    public boolean e = true;
    private static String f;

    public static void b(String string) {
        f = string;
    }

    public static String b() {
        return f;
    }

    static {
        long l = 0x5BE9605C3C68L ^ 0x1F1FC250C98CL;
        if (ZkmStringPool.a("r", (long)-890550926099523034L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)"o0XJzc", (long)-881302080177972000L, (long)l);
        }
    }
}

