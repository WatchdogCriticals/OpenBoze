/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;

public class FullBright
extends Module {
    public static final FullBright x;
    public final ToggleOption y;
    public final ValueSetting2 z;
    public final ValueSetting9 A;
    public final ToggleOption B;
    public static int C;
    private static final long D;
    private static final Map G;

    public FullBright() {
        long l = D ^ 0x2B6AE32263E2L;
        long l2 = l ^ 0x7446E6BDCB9L;
        super("FullBright", "Makes the world brighter", HudGraphMode.Render, l2);
        this.y = new ToggleOption("Gamma", true, "Change gamma (global fullbright)");
        this.z = new ValueSetting2("Brightness", 15, 1, 15, 1, "Brightness for light");
        this.A = new ValueSetting9("Ambient", 0.0f, 0.0f, 1.0f, 0.05f, "Ambient light");
        this.B = new ToggleOption("HeldItems", false, "Render held items in full brightness");
    }

    @Override
    public void l() {
        long l = D ^ 0x2F68FA827F17L;
        long l2 = l ^ 0x28CC25FECD98L;
        
        C = 0;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ClientComponent80.a(objectArray)) {
            FullBright.l.levelExtractor.allChanged();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        block11: {
            Minecraft minecraft;
            block12: {
                int n;
                CallSite callSite;
                long l;
                block10: {
                    l = D ^ 0x64DB70B9B013L;
                    callSite = ZkmStringPool.a("r", (long)-3846722816283011391L, (long)l);
                    
                    n = C;
                    if (callSite != false) break block10;
                
                    {
                        if (n == this.z.a(new Object[0])) break block11;
                    }
                    n = this.z.a(new Object[0]);
                }
                
                C = n;
                minecraft = FullBright.l;
                if (callSite != false) break block12;
            
                {
                    if (minecraft.levelRenderer == null) break block11;
                }
                minecraft = FullBright.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    static {
        D = 101060042718871L;
        G = new HashMap(13);
        x = new FullBright();
        C = 0;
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

