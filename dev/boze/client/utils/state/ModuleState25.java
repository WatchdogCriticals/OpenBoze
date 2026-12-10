/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.state.ModuleState24;
import net.minecraft.core.particles.ParticleOptions;

public class ModuleState25
extends ModuleState24 {
    private static final ModuleState25 c = new ModuleState25();
    public ParticleOptions d;

    public static ModuleState25 a(Object[] objectArray) {
        ParticleOptions particleOptions = (ParticleOptions)objectArray[0];
        ModuleState25.c.d = particleOptions;
        c.b(new Object[]{false});
        return c;
    }
}

