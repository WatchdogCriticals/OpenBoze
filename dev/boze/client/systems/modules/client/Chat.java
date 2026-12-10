/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class Chat
extends Module {
    public static final Chat x;
    public final ValueSetting6 y;
    private static final long z;
    private static final Map C;

    public Chat() {
        long l;
        long l2 = l = z ^ 0x80FF9B73719L;
        long l3 = l2 ^ 0x1C87A50DEB6L;
        long l4 = l2 ^ 0x677420815847L;
        super("Chat", "Holds the client command prefix", HudGraphMode.Client, l4);
        this.y = new ValueSetting6("Prefix", ".", "Prefix for client commands");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7137895006201132511L, (long)l);
    }

    public static String c(Object[] objectArray) {
        return Chat.x.y.b(new Object[0]);
    }

    @Override
    public boolean q() {
        return false;
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    @Override
    public boolean o(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ((Boolean)objectArray[1]).booleanValue();
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = true;
        objectArray2[0] = l2;
        return super.o(objectArray2);
    }

    static {
        z = 27198074236562L;
        C = new HashMap(13);
        x = new Chat();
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

