/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public class CameraClip
extends Module {
    public static final CameraClip x;
    public final ToggleOption y;
    public final ValueSetting9 z;
    private final ToggleOption A;
    private final ValueSetting9 B;
    private static final long C;
    private static final Map F;

    public CameraClip() {
        long l;
        long l2 = l = C ^ 0x4C41292464F7L;
        long l3 = l2 ^ 0x3A28A9897DDBL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x5AA7A2B27A80L;
        super("CameraClip", "Clip the camera through walls when in third person", HudGraphMode.Render, l4);
        this.y = new ToggleOption("Clip", true, "Clip the camera through walls");
        this.z = new ValueSetting9("Distance", 4.0f, 1.0f, 20.0f, 0.2f, "Camera distance");
        this.A = new ToggleOption("ScrollZoom", true, "Zoom by scrolling");
        this.B = new ValueSetting9("Sensitivity", 1.0f, 0.1f, 10.0f, n, 0.1f, "Scroll sensitivity", (short)n2, this.A, n3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState2 moduleState2) {
        Minecraft minecraft;
        long l;
        block10: {
            l = C ^ 0x14A650076362L;
            CallSite callSite = ZkmStringPool.a("r", (long)-5015538956461755906L, (long)l);
            
            if (this.A.a() == false) return;
        
            {
                minecraft = CameraClip.l;
                if (callSite == false) break block10;
                if (minecraft.gui.screen() != null) return;
            }
            minecraft = CameraClip.l;
        }
        
        if (minecraft.options.getCameraType().isFirstPerson()) return;
        this.z.c(new Object[]{Float.valueOf(Mth.clamp((float)(this.z.a(new Object[0]).floatValue() - this.B.a(new Object[0]).floatValue() * (float)moduleState2.d), (float)1.0f, (float)20.0f))});
        moduleState2.a(new Object[0]);
        return;
    
    }

    static {
        C = 106798005477307L;
        F = new HashMap(13);
        x = new CameraClip();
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

