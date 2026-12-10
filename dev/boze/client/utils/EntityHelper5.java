/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.world.entity.Entity;

public class EntityHelper5 {
    private static final EntityHelper5 a;
    public Entity b;

    public static EntityHelper5 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        EntityHelper5.a.b = entity;
        return a;
    }

    static {
        long l = 0x40B27DE2782AL ^ 0x14F52F9E85DBL;
        a = new EntityHelper5();
        ZkmStringPool.a("r", (Object)new String[5], (long)-522217963703981450L, (long)l);
    }
}

