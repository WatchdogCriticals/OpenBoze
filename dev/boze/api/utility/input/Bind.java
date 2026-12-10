/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.input;

import dev.boze.client.core.ZkmStringPool;

public class Bind {
    private boolean isButton;
    private int bind;
    private static int[] b;

    public Bind(boolean bl, int n) {
        this.isButton = bl;
        this.bind = n;
    }

    public int getBind() {
        return this.bind;
    }

    public boolean isButton() {
        return this.isButton;
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        long l = 0x64AFF1F5A619L ^ 0x7746F61FE9F3L;
        if (ZkmStringPool.a("r", (long)5314400920816468709L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new int[2], (long)5215621758422206553L, (long)l);
        }
    }
}

