/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.popups.ActivePopup;
import dev.boze.client.settings.OptionBaseSubclass;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class Macros
extends Module {
    public static final Macros x;
    public final OptionBaseSubclass y;
    private static final long z;
    private static final Map C;

    public Macros() {
        long l = z ^ 0xAB842DEC92AL;
        long l2 = l ^ 0x5C406E7757BFL;
        super("Macros", "Manage macros", HudGraphMode.Client, l2);
        this.y = new OptionBaseSubclass("Manage", "Manage macros");
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{() -> {
            long l = z ^ 0x14F72BE361ABL;
            long l2 = l ^ 0x5DE709670842L;
            return new ActivePopup(l2, this.y);
        }}, (long)-7994144938976016135L, (long)l);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    static {
        z = 36556581789529L;
        C = new HashMap(13);
        x = new Macros();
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

