/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.FloatState2;
import dev.boze.client.utils.state.ModuleState2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class Zoom
extends Module {
    public static final Zoom x;
    private final ValueSetting9 y;
    private final ToggleOption z;
    private final ValueSetting9 A;
    private float B;
    private double C;
    private static final long D;
    private static final Map G;

    public Zoom() {
        long l;
        long l2 = l = D ^ 0x1CE0750657BBL;
        long l3 = l2 ^ 0x24E02CB84EF2L;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x446F278349A9L;
        super("Zoom", "Zooms in", HudGraphMode.Render, l4);
        this.y = new ValueSetting9("Zoom", 6.0f, 1.0f, 20.0f, 0.1f, "How much to zoom");
        this.z = new ToggleOption("ScrollZoom", true, "Zoom by scrolling");
        this.A = new ValueSetting9("Sensitivity", 1.0f, 0.1f, 10.0f, n, 0.1f, "Scroll sensitivity", (short)n2, this.z, n3);
        this.B = this.y.a(new Object[0]).floatValue();
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.C = (Double)Zoom.l.options.sensitivity().get();
        this.B = this.y.a(new Object[0]).floatValue();
        Zoom.l.options.sensitivity().set((Object)(this.C / Math.max((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-351131460978754405L, (long)l) * 0.5, 1.0)));
    }

    @Override
    public void l() {
        Zoom.l.options.sensitivity().set((Object)this.C);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState2 moduleState2) {
        block12: {
            block13: {
                long l = D ^ 0x7277CB423D67L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2016186170326585442L, (long)l);
                
                if (!this.z.a().booleanValue()) break block12;
            
                {
                    if (Zoom.l.gui.screen() != null) break block12;
                    this.B += (float)moduleState2.d * 0.25f * (this.A.a(new Object[0]).floatValue() * this.B);
                    if (callSite == false) break block13;
                }
                if (this.B < 1.0f) {
                    this.B = 1.0f;
                }
                Zoom.l.options.sensitivity().set((Object)(this.C / Math.max((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1851002002744434188L, (long)l) * 0.5, 1.0)));
            }
            moduleState2.a(new Object[0]);
        }
    }

    @EventHandler
    public void a(FloatState2 floatState2) {
        long l = D ^ 0x797BC9D98083L;
        floatState2.b /= ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6605620051342662672L, (long)l);
    }

    public float a(Object[] objectArray) {
        return this.B;
    }

    static {
        D = 51986288271326L;
        G = new HashMap(13);
        x = new Zoom();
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

