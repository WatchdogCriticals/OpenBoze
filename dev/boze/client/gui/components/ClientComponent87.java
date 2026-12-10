/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class ClientComponent87
implements MinecraftAccessor {
    public static Vec3 a(Object[] objectArray) {
        return ClientComponent87.b(new Object[]{ClientComponent87.l.player});
    }

    public static Vec3 b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return new Vec3(entity.getX(), entity.getEyeY(), entity.getZ());
    }
}

