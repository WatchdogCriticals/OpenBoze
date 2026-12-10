/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;
import net.minecraft.client.gui.screens.Screen;

public class ModuleState12
extends ModuleHelper {
    private static ModuleState12 c = new ModuleState12();
    public Screen d;

    public static ModuleState12 a(Object[] objectArray) {
        Screen screen = (Screen)objectArray[0];
        ModuleState12.c.d = screen;
        c.b(new Object[]{false});
        return c;
    }
}

