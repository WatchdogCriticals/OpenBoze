/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class EntityHelper8 {
    private static final EntityHelper8 a = new EntityHelper8();
    public LivingEntity b;
    public Vec3 c;

    public static EntityHelper8 a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        EntityHelper8.a.b = livingEntity;
        EntityHelper8.a.c = vec3;
        return a;
    }
}

