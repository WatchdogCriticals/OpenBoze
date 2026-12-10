/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.interaction;

import dev.boze.client.core.ZkmStringPool;

public final class InteractionMode
extends Enum {
    public static final InteractionMode NCP;
    public static final InteractionMode Grim;
    private static final /* synthetic */ InteractionMode[] $VALUES;

    public static InteractionMode[] values() {
        return (InteractionMode[])$VALUES.clone();
    }

    public static InteractionMode valueOf(String string) {
        return Enum.valueOf(InteractionMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private InteractionMode() {
        void var2_-1;
        void var1_-1;
    }

    private static InteractionMode[] $values() {
        return new InteractionMode[]{NCP, Grim};
    }

    static {
        long l = 0x2282C03A8462L ^ 0x28D1DB3CF2EL;
        if (ZkmStringPool.a("r", (long)5482412326730415264L, (long)l) == false) {
            ZkmStringPool.a("r", (int)74, (long)5482266120397051726L, (long)l);
        }
        NCP = new InteractionMode("NCP", 0);
        Grim = new InteractionMode("Grim", 1);
        $VALUES = InteractionMode.$values();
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

