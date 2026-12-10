/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class IceSpeed
extends Module {
    public static final IceSpeed x;
    public final ValueSetting9 y;
    private static final long z;
    private static final Map C;

    public IceSpeed() {
        long l = z ^ 0x32EBABCC3E10L;
        long l2 = l ^ 0x1A083BB3DAD1L;
        super("IceSpeed", "Slip faster on ice", HudGraphMode.Movement, l2);
        this.y = new ValueSetting9("Multiplier", 1.2f, 0.1f, 10.0f, 0.1f, "Multiplier for ice slipperiness");
    }

    static {
        z = 104611491095821L;
        C = new HashMap(13);
        x = new IceSpeed();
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

