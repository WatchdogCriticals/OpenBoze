/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class IdleSneakingMode
extends Enum {
    public static final IdleSneakingMode IDLE;
    public static final IdleSneakingMode SNEAKING;
    public static final IdleSneakingMode UNSNEAK;
    private static final IdleSneakingMode[] a;

    public static IdleSneakingMode[] values() {
        return (IdleSneakingMode[])a.clone();
    }

    public static IdleSneakingMode valueOf(String string) {
        return Enum.valueOf(IdleSneakingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IdleSneakingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static IdleSneakingMode[] a(Object[] objectArray) {
        return new IdleSneakingMode[]{IDLE, SNEAKING, UNSNEAK};
    }

    static {
        long l = 0x5172AA3F3744L ^ 0x5294D36B2507L;
        IDLE = new IdleSneakingMode("IDLE", 0);
        SNEAKING = new IdleSneakingMode("SNEAKING", 1);
        UNSNEAK = new IdleSneakingMode("UNSNEAK", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1480805391454833377L, (long)l);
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

