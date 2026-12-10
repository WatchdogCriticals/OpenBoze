/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.input.MouseButtonInfo
 */
package dev.boze.client.utils.state;

import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.utils.ModuleHelper;
import net.minecraft.client.input.MouseButtonInfo;

public class ModuleState
extends ModuleHelper {
    private static final ModuleState c = new ModuleState();
    public int d;
    public MouseButtonInfo e;
    public PressRepeatMode f;

    public static ModuleState a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        MouseButtonInfo mouseButtonInfo = (MouseButtonInfo)objectArray[1];
        PressRepeatMode pressRepeatMode = (PressRepeatMode)((Object)objectArray[2]);
        c.b(new Object[]{false});
        ModuleState.c.d = n;
        ModuleState.c.e = mouseButtonInfo;
        ModuleState.c.f = pressRepeatMode;
        return c;
    }
}

