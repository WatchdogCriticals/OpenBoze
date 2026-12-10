/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.state.ModuleState5;
import net.minecraft.world.entity.Entity;

public class ModuleState6
extends ModuleState5 {
    private static final ModuleState6 d = new ModuleState6();

    public static ModuleState6 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        ModuleState6.d.c = entity;
        return d;
    }
}

