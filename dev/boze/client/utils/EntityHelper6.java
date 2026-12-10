/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils;

import net.minecraft.world.entity.Entity;

public class EntityHelper6 {
    private static final EntityHelper6 a = new EntityHelper6();
    public Entity b;

    public static EntityHelper6 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        EntityHelper6.a.b = entity;
        return a;
    }
}

