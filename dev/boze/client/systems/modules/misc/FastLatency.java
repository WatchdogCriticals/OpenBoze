/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent141;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class FastLatency
extends Module {
    public static final FastLatency x;
    private static final long y;
    private static final Map B;

    public FastLatency() {
        long l = y ^ 0x604BF06BD8DL;
        long l2 = l ^ 0x50D11A1E1E4DL;
        super("FastLatency", "Checks your ping more often\nFor anarchy only, this may flag on legit servers", HudGraphMode.Misc, l2);
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return String.valueOf(ClientComponent141.a.b);
    }

    static {
        y = 36365347807756L;
        B = new HashMap(13);
        x = new FastLatency();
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

