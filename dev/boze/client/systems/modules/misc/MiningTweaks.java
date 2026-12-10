/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.enums.AvgLastMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class MiningTweaks
extends Module {
    public static final MiningTweaks x;
    public final ToggleOption y;
    public final ToggleOption z;
    public final ValueSetting9 A;
    public final ModeOption B;
    private static final long C;
    private static final Map F;

    public MiningTweaks() {
        long l = C ^ 0x3B88405DCA44L;
        long l2 = l ^ 0x3E616DAF8B69L;
        super("MiningTweaks", "Various tweaks for mining", HudGraphMode.Misc, l2);
        this.y = new ToggleOption("NoMineDelay", false, "Remove the delay between mining blocks");
        this.z = new ToggleOption("NoDesync", true, "Don't set block to air client-side when done mining\nAwait server's air packet\n");
        this.A = new ValueSetting9("Speed", 1.0f, 0.1f, 10.0f, 0.1f, "Mining speed modifier (SpeedMine)");
        this.B = new ModeOption("TPSSync", AvgLastMode2.Off, "Sync speed to tick rate");
    }

    static {
        C = 125544029585633L;
        F = new HashMap(13);
        x = new MiningTweaks();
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

