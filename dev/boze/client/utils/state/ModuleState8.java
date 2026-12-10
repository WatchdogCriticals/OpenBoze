/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.material.FluidState
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;
import net.minecraft.world.level.material.FluidState;

public class ModuleState8
extends ModuleHelper {
    private static final ModuleState8 c = new ModuleState8();
    public FluidState d;

    public static ModuleState8 a(Object[] objectArray) {
        FluidState fluidState = (FluidState)objectArray[0];
        ModuleState8.c.d = fluidState;
        c.b(new Object[]{false});
        return c;
    }
}

