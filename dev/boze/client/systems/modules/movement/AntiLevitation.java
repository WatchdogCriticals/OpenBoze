/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class AntiLevitation
extends Module {
    public static final AntiLevitation x;
    private static final long y;
    private static final Map B;

    public AntiLevitation() {
        long l = y ^ 0x325494AD1DC4L;
        long l2 = l ^ 0x520DF33460BBL;
        super("AntiLevitation", "Prevents levitation from making you go up", HudGraphMode.Movement, l2);
    }

    static {
        y = 25968263740595L;
        B = new HashMap(13);
        x = new AntiLevitation();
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

