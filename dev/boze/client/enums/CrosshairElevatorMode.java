/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class CrosshairElevatorMode
extends Enum {
    public static final CrosshairElevatorMode Crosshair;
    public static final CrosshairElevatorMode Elevator;
    public static final CrosshairElevatorMode Target;
    private static final CrosshairElevatorMode[] a;

    public static CrosshairElevatorMode[] values() {
        return (CrosshairElevatorMode[])a.clone();
    }

    public static CrosshairElevatorMode valueOf(String string) {
        return Enum.valueOf(CrosshairElevatorMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CrosshairElevatorMode() {
        void var2_-1;
        void var1_-1;
    }

    private static CrosshairElevatorMode[] a(Object[] objectArray) {
        return new CrosshairElevatorMode[]{Crosshair, Elevator, Target};
    }

    static {
        long l = 0x775FD49F2E18L ^ 0x4755AF0594EEL;
        Crosshair = new CrosshairElevatorMode("Crosshair", 0);
        Elevator = new CrosshairElevatorMode("Elevator", 1);
        Target = new CrosshairElevatorMode("Target", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-5112378657129205078L, (long)l);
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

