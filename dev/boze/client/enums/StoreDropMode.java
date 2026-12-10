/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class StoreDropMode
extends Enum {
    public static final StoreDropMode Store;
    public static final StoreDropMode Drop;
    private static final StoreDropMode[] a;

    public static StoreDropMode[] values() {
        return (StoreDropMode[])a.clone();
    }

    public static StoreDropMode valueOf(String string) {
        return Enum.valueOf(StoreDropMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StoreDropMode() {
        void var2_-1;
        void var1_-1;
    }

    private static StoreDropMode[] a(Object[] objectArray) {
        return new StoreDropMode[]{Store, Drop};
    }

    static {
        long l = 0x131D8EA6CE9CL ^ 0x365CBB486705L;
        Store = new StoreDropMode("Store", 0);
        Drop = new StoreDropMode("Drop", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-6000101195893560533L, (long)l);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

