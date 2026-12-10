/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ListAllMode
extends Enum {
    public static final ListAllMode Off;
    public static final ListAllMode List;
    public static final ListAllMode All;
    private static final ListAllMode[] a;

    public static ListAllMode[] values() {
        return (ListAllMode[])a.clone();
    }

    public static ListAllMode valueOf(String string) {
        return Enum.valueOf(ListAllMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ListAllMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ListAllMode[] a(Object[] objectArray) {
        return new ListAllMode[]{Off, List, All};
    }

    static {
        long l = 0x58860EFFC992L ^ 0xDF685E02A02L;
        Off = new ListAllMode("Off", 0);
        List = new ListAllMode("List", 1);
        All = new ListAllMode("All", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-2276450853103991879L, (long)l);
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

