/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class IconsBindMode
extends Enum {
    public static final IconsBindMode None;
    public static final IconsBindMode Icons;
    public static final IconsBindMode Bind;
    public static final IconsBindMode State;
    private static final IconsBindMode[] a;

    public static IconsBindMode[] values() {
        return (IconsBindMode[])a.clone();
    }

    public static IconsBindMode valueOf(String string) {
        return Enum.valueOf(IconsBindMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IconsBindMode() {
        void var2_-1;
        void var1_-1;
    }

    private static IconsBindMode[] a(Object[] objectArray) {
        return new IconsBindMode[]{None, Icons, Bind, State};
    }

    static {
        long l = 0x539CA9C5062CL ^ 0x3E3159059925L;
        None = new IconsBindMode("None", 0);
        Icons = new IconsBindMode("Icons", 1);
        Bind = new IconsBindMode("Bind", 2);
        State = new IconsBindMode("State", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7285564111018912749L, (long)l);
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

