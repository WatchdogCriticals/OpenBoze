/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class NameCountMode
extends Enum {
    public static final NameCountMode Name;
    public static final NameCountMode Count;
    public static final NameCountMode Both;
    public static final NameCountMode Held;
    private static final NameCountMode[] a;

    public static NameCountMode[] values() {
        return (NameCountMode[])a.clone();
    }

    public static NameCountMode valueOf(String string) {
        return Enum.valueOf(NameCountMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NameCountMode() {
        void var2_-1;
        void var1_-1;
    }

    private static NameCountMode[] a(Object[] objectArray) {
        return new NameCountMode[]{Name, Count, Both, Held};
    }

    static {
        long l = 0x37A62B7EFA80L ^ 0x727C37732EEDL;
        Name = new NameCountMode("Name", 0);
        Count = new NameCountMode("Count", 1);
        Both = new NameCountMode("Both", 2);
        Held = new NameCountMode("Held", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3271357454978907165L, (long)l);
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

