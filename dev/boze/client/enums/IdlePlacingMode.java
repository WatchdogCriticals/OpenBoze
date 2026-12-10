/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class IdlePlacingMode
extends Enum {
    public static final IdlePlacingMode IDLE;
    public static final IdlePlacingMode PLACING;
    public static final IdlePlacingMode MONITORING;
    public static final IdlePlacingMode BREAKING;
    public static final IdlePlacingMode SEQUENCE_PLACING;
    private static final IdlePlacingMode[] a;

    public static IdlePlacingMode[] values() {
        return (IdlePlacingMode[])a.clone();
    }

    public static IdlePlacingMode valueOf(String string) {
        return Enum.valueOf(IdlePlacingMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IdlePlacingMode() {
        void var2_-1;
        void var1_-1;
    }

    private static IdlePlacingMode[] a(Object[] objectArray) {
        return new IdlePlacingMode[]{IDLE, PLACING, MONITORING, BREAKING, SEQUENCE_PLACING};
    }

    static {
        long l = 0x63DDB432ADBDL ^ 0x3FC498263C7AL;
        IDLE = new IdlePlacingMode("IDLE", 0);
        PLACING = new IdlePlacingMode("PLACING", 1);
        MONITORING = new IdlePlacingMode("MONITORING", 2);
        BREAKING = new IdlePlacingMode("BREAKING", 3);
        SEQUENCE_PLACING = new IdlePlacingMode("SEQUENCE_PLACING", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-7549622457799395110L, (long)l);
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

