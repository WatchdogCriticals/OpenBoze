/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class AddonSwap
extends Module {
    private static final long x = 120025253231318L;
    private static final Map A = new HashMap(13);

    public AddonSwap() {
        long l = x ^ 0x3C7CE0380DF6L;
        long l2 = l ^ 0x26923C16F6ECL;
        super("AddonSwap", "Placeholder module for addon swapping", HudGraphMode.Misc, l2);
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

