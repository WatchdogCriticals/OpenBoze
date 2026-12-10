/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientData2 {
    private static int[] b;

    public abstract int a(Object[] var1);

    public abstract void a(Object[] var1);

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        long l = 0x5FC2E8AE0B83L ^ 0x226B1FEFF35DL;
        if (ZkmStringPool.a("r", (long)-279652317997193491L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new int[4], (long)-278238478310476062L, (long)l);
        }
    }
}

