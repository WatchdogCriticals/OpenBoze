/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.state.ModuleState5;
import net.minecraft.world.entity.Entity;

public class ModuleState7
extends ModuleState5 {
    private static final ModuleState7 d = new ModuleState7();

    public static ModuleState7 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        ModuleState7.d.c = entity;
        return d;
    }
}

