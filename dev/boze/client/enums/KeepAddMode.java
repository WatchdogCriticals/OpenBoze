/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class KeepAddMode
extends Enum {
    public static final KeepAddMode Off;
    public static final KeepAddMode Keep;
    public static final KeepAddMode Add;
    private static final KeepAddMode[] a;

    public static KeepAddMode[] values() {
        return (KeepAddMode[])a.clone();
    }

    public static KeepAddMode valueOf(String string) {
        return Enum.valueOf(KeepAddMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private KeepAddMode() {
        void var2_-1;
        void var1_-1;
    }

    private static KeepAddMode[] a(Object[] objectArray) {
        return new KeepAddMode[]{Off, Keep, Add};
    }

    static {
        long l = 0x28F0034FD261L ^ 0x290798F1B5BL;
        if (ZkmStringPool.a("r", (long)-3664904628417031809L, (long)l) != false) {
            ZkmStringPool.a("r", (int)25, (long)-3586423152196788169L, (long)l);
        }
        Off = new KeepAddMode("Off", 0);
        Keep = new KeepAddMode("Keep", 1);
        Add = new KeepAddMode("Add", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-3589148528834659369L, (long)l);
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

