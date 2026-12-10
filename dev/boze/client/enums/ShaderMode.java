/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ShaderMode
extends Enum {
    public static final ShaderMode Normal;
    public static final ShaderMode Shader;
    public static final ShaderMode Both;
    private static final ShaderMode[] a;

    public static ShaderMode[] values() {
        return (ShaderMode[])a.clone();
    }

    public static ShaderMode valueOf(String string) {
        return Enum.valueOf(ShaderMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShaderMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ShaderMode[] a(Object[] objectArray) {
        return new ShaderMode[]{Normal, Shader, Both};
    }

    static {
        long l = 0x159E3C6F25D3L ^ 0x2E9398975A24L;
        Normal = new ShaderMode("Normal", 0);
        Shader = new ShaderMode("Shader", 1);
        Both = new ShaderMode("Both", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)8829546400774630062L, (long)l);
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

