/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.StayMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class HandTweaks
extends Module {
    public static final HandTweaks x;
    public final ToggleOption y;
    public final ValueSetting2 z;
    public final ToggleOption A;
    public final ValueSetting2 B;
    public final ValueSetting9 C;
    public final ToggleOption D;
    public final ToggleOption E;
    public final ToggleOption F;
    public final ToggleOption G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ToggleOption J;
    public final ToggleOption K;
    public final ToggleOption L;
    public final ModeOption M;
    private static final long N;
    private static final Map Q;

    public HandTweaks() {
        long l;
        long l2 = l = N ^ 0x23450A576B0EL;
        long l3 = l2 ^ 0x4F2A7EF2288EL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x6DE057FAF4C5L;
        long l5 = l2 ^ 0x2FA575C92FD5L;
        long l6 = l2 ^ 0x497AD372ED8L;
        int n4 = (int)(l6 >>> 32);
        int n5 = (int)(l6 << 32 >>> 48);
        int n6 = (int)(l6 << 48 >>> 48);
        super("HandTweaks", "Modifies hand rendering", HudGraphMode.Render, l5);
        this.y = new ToggleOption("ForceOpposite", false, "Force opposite hand\n(e.g. left hand for right-hand only servers like hypixel)\n");
        this.z = new ValueSetting2("SwingDuration", 6, 1, 20, 1, "Swing duration");
        this.A = new ToggleOption("Eating", false, "Modify eating (and drinking) animation");
        this.B = new ValueSetting2(n4, (short)n5, "Duration", 2, (char)n6, 1, 10, 1, "Duration of animation", this.A);
        this.C = new ValueSetting9("Scale", 0.1f, 0.0f, 1.0f, n, 0.01f, "Scale of animation", (short)n2, this.A, n3);
        this.D = new ToggleOption("Flip", false, l4, "Flip the animation", (OptionBase)this.A);
        this.E = new ToggleOption("NoItemAnims", false, "Disable all item use animations (eating, drinking, bow, etc.)");
        this.F = new ToggleOption("NoTridentSpin", false, "Disable trident riptide flying transformation");
        this.G = new ToggleOption("NoSwitchAnim", false, "Disable switching animation");
        this.H = new ToggleOption("NoXSway", false, "Disable X-axis sway");
        this.I = new ToggleOption("NoYSway", false, "Disable Y-axis sway");
        this.J = new ToggleOption("NoXSwing", false, "Disable X-axis swinging animation");
        this.K = new ToggleOption("NoYSwing", false, "Disable Y-axis swinging animation");
        this.L = new ToggleOption("NoZSwing", false, "Disable Z-axis swinging animation");
        this.M = new ModeOption("VerticalBob", StayMode.Off, "Hand bobbing mode\nOff: No modification (vanilla)\nOn: Cancel left/right bobbing, keep vertical bounce\nStay: Bob down when moving, stay down until you stop\n");
    }

    static {
        N = 135408191374615L;
        Q = new HashMap(13);
        x = new HandTweaks();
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

