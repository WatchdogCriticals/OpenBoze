/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 */
package dev.boze.client.utils;

import dev.boze.client.mixin.KeyBindingAccessor;
import net.minecraft.client.KeyMapping;

public class KeybindHelper2 {
    public static int a(Object[] objectArray) {
        KeyMapping keyMapping = (KeyMapping)objectArray[0];
        return ((KeyBindingAccessor)keyMapping).getKey().getValue();
    }
}

