/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.popups.ManageProxiesPopup;
import dev.boze.client.settings.OptionBaseSubclass2;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class Proxies
extends Module {
    public static final Proxies x;
    public final OptionBaseSubclass2 y;
    private static final long z;
    private static final Map C;

    public Proxies() {
        long l = z ^ 0x4115CAC66261L;
        long l2 = l ^ 0x6DACDAD526A3L;
        super("Proxies", "Route your connection through SOCKS5 proxies", HudGraphMode.Client, l2);
        this.y = new OptionBaseSubclass2("Manage", "Manage SOCKS5 proxies");
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{() -> {
            long l = z ^ 0x3E7BE5D7443FL;
            long l2 = l ^ 0x326F4E523630L;
            return new ManageProxiesPopup(this.y, l2);
        }}, (long)-2300452770194687515L, (long)l);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    static {
        z = 100597842347278L;
        C = new HashMap(13);
        x = new Proxies();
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

