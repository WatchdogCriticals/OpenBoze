/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.popups.AddAccountPopup;
import dev.boze.client.settings.OptionBaseSubclass3;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class Accounts
extends Module {
    public static final Accounts x;
    public final OptionBaseSubclass3 y;
    private static final long z;
    private static final Map C;

    public Accounts() {
        long l;
        long l2 = l = z ^ 0x666F96B465BAL;
        long l3 = l2 ^ 0x7BB8F22F37EAL;
        long l4 = l3 >>> 32;
        int n = (int)(l3 << 32 >>> 32);
        long l5 = l2 ^ 0x3446642A091EL;
        super("Accounts", "Manage alts", HudGraphMode.Client, l5);
        this.y = new OptionBaseSubclass3("Alts", "Manage alts", l4, n);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{() -> {
            long l = z ^ 0x4B3544FF6079L;
            long l2 = l ^ 0x2D2A489E3F32L;
            return new AddAccountPopup(l2, this.y);
        }}, (long)-3481705212186175912L, (long)l);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    static {
        z = 41706819267944L;
        C = new HashMap(13);
        x = new Accounts();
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

