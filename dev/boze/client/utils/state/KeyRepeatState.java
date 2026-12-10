/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.input.KeyEvent
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.utils.ModuleHelper;
import net.minecraft.client.input.KeyEvent;

public class KeyRepeatState
extends ModuleHelper {
    private static final KeyRepeatState c;
    public int d;
    public int e;
    public KeyEvent f;
    public PressRepeatMode g;
    private static String h;

    public static KeyRepeatState a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        KeyEvent keyEvent = (KeyEvent)objectArray[2];
        PressRepeatMode pressRepeatMode = (PressRepeatMode)((Object)objectArray[3]);
        c.b(new Object[]{false});
        KeyRepeatState.c.d = n;
        KeyRepeatState.c.e = n2;
        KeyRepeatState.c.f = keyEvent;
        KeyRepeatState.c.g = pressRepeatMode;
        return c;
    }

    static {
        long l = 0x3687D82318A8L ^ 0x62FF33CCCE15L;
        c = new KeyRepeatState();
        ZkmStringPool.a("r", (Object)"Hqegyb", (long)-3323158710339811405L, (long)l);
    }

    public static void b(String string) {
        h = string;
    }

    public static String a() {
        return h;
    }
}

