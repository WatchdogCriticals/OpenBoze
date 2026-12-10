/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class Old2bPaperClipMode
extends Enum {
    public static final Old2bPaperClipMode Old2b;
    public static final Old2bPaperClipMode PaperClip;
    public static final Old2bPaperClipMode Protocol;
    private static final Old2bPaperClipMode[] a;

    public static Old2bPaperClipMode[] values() {
        return (Old2bPaperClipMode[])a.clone();
    }

    public static Old2bPaperClipMode valueOf(String string) {
        return Enum.valueOf(Old2bPaperClipMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Old2bPaperClipMode() {
        void var2_-1;
        void var1_-1;
    }

    private static Old2bPaperClipMode[] a(Object[] objectArray) {
        return new Old2bPaperClipMode[]{Old2b, PaperClip, Protocol};
    }

    static {
        long l = 0x152D30D33572L ^ 0x999E937BF84L;
        Old2b = new Old2bPaperClipMode("Old2b", 0);
        PaperClip = new Old2bPaperClipMode("PaperClip", 1);
        Protocol = new Old2bPaperClipMode("Protocol", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8289137907634256913L, (long)l);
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

