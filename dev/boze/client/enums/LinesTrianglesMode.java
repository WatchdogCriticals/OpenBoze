/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class LinesTrianglesMode
extends Enum {
    public static final LinesTrianglesMode Lines = new LinesTrianglesMode("Lines", 0, 2);
    public static final LinesTrianglesMode Triangles = new LinesTrianglesMode("Triangles", 1, 3);
    public final int indicesCount;
    private static final /* synthetic */ LinesTrianglesMode[] a;

    public static LinesTrianglesMode[] values() {
        return (LinesTrianglesMode[])a.clone();
    }

    public static LinesTrianglesMode valueOf(String string) {
        return Enum.valueOf(LinesTrianglesMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LinesTrianglesMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.indicesCount = var3_2;
    }

    private static LinesTrianglesMode[] a(Object[] objectArray) {
        return new LinesTrianglesMode[]{Lines, Triangles};
    }

    static {
        a = LinesTrianglesMode.a(new Object[0]);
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

