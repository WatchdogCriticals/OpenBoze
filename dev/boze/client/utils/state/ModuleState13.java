/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SoundInstance
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;
import net.minecraft.client.resources.sounds.SoundInstance;

public class ModuleState13
extends ModuleHelper {
    private static ModuleState13 c = new ModuleState13();
    public SoundInstance d;

    public static ModuleState13 a(Object[] objectArray) {
        SoundInstance soundInstance = (SoundInstance)objectArray[0];
        ModuleState13.c.d = soundInstance;
        c.b(new Object[]{false});
        return c;
    }
}

