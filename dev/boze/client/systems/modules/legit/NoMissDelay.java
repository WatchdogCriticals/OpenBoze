/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class NoMissDelay
extends Module {
    public static final NoMissDelay x;
    private final SliderOption y;
    private boolean z;
    private static final long A;
    private static final Map D;

    private NoMissDelay() {
        long l = A ^ 0x4A543BB7D745L;
        long l2 = l ^ 0x523FD77E0E03L;
        super("NoMissDelay", "Removes miss delay and swinging\nWarning: this is semi-blatant with AutoClicker, use Trigger instead\nThis is due to hit accuracy checks on some servers\n", HudGraphMode.Legit, l2);
        this.y = new SliderOption("Chance", 1.0, 0.01, 1.0, 0.01, "Chance of removing miss delay\nAt 1.0, some servers may detect 100% hit accuracy and ban\n");
        this.z = true;
    }

    public boolean a(Object[] objectArray) {
        return this.z;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(ClientComponent8 clientComponent8) {
        block9: {
            int n;
            CallSite callSite;
            long l;
            block8: {
                l = A ^ 0x35FF32C77E24L;
                long l2 = l ^ 0x5E7661A204AL;
                callSite = ZkmStringPool.a("r", (long)6954452187951503657L, (long)l);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = SequentialVanillaMode.Vanilla;
                n = clientComponent8.a(objectArray);
                if (callSite != false) break block8;
                if (n != 0) {
                    return;
                }
            
                double d = Math.random() - this.y.a(new Object[0]);
                n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            
            if (n <= 0) break block9;
        
            {
                this.z = false;
                if (callSite == false) return;
            }
        }
        this.z = true;
    }

    static {
        A = 122787720206474L;
        D = new HashMap(13);
        x = new NoMissDelay();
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

