/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 */
package dev.boze.client.utils;

import net.minecraft.client.KeyMapping;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class KeybindHelper {
    private static final KeybindHelper a = new KeybindHelper();
    private KeyMapping b;
    private boolean c;
    private boolean d;

    public static KeybindHelper a(Object[] objectArray) {
        KeyMapping keyMapping = (KeyMapping)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        KeybindHelper.a.b = keyMapping;
        KeybindHelper.a.c = bl;
        KeybindHelper.a.d = false;
        return a;
    }

    public KeyMapping a(Object[] objectArray) {
        return this.b;
    }

    public boolean a(Object[] objectArray) {
        return this.c;
    }

    public boolean b(Object[] objectArray) {
        return this.d;
    }

    public void a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.c = bl;
        this.d = true;
    }
}

