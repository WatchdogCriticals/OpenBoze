/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class KeepSprint
extends Module {
    public static final KeepSprint x;
    private static final long y;
    private static final Map B;

    public KeepSprint() {
        long l = y ^ 0x1753109523BEL;
        long l2 = l ^ 0x1AB1785E1B4L;
        super("KeepSprint", "Lets you keep sprinting during attacks", HudGraphMode.Combat, l2);
    }

    static {
        y = 106924648104902L;
        B = new HashMap(13);
        x = new KeepSprint();
    }

    private static String b(byte[] byArray) {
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

