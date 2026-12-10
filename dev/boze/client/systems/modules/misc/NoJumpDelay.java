/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder7;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class NoJumpDelay
extends Module {
    public static final NoJumpDelay x;
    private static final long y;
    private static final Map B;

    private NoJumpDelay() {
        long l = y ^ 0x31A43E1430CFL;
        long l2 = l ^ 0x74262C11D401L;
        super("NoJumpDelay", "Removes the delay when jumping\nSome servers may have checks for this\nUse at your own risk\n", HudGraphMode.Misc, l2);
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(SingletonHolder7 singletonHolder7) {
        block5: {
            long l = y ^ 0x613125E55A68L;
            long l2 = l ^ 0xF3965D5B372L;
            CallSite callSite = ZkmStringPool.a("r", (long)8672718936567528052L, (long)l);
            
            if (callSite == null) return;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ClientComponent80.a(objectArray)) break block5;
            return;
        }
        ((LivingEntityAccessor)NoJumpDelay.l.player).setJumpCooldown(0);
    }

    static {
        y = 55273020335362L;
        B = new HashMap(13);
        x = new NoJumpDelay();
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

