/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.vehicle.boat.Boat
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.Vec3;

public class EntityHelper4 {
    private static final EntityHelper4 a = new EntityHelper4();
    public Boat b;
    public Vec3 c;

    public static EntityHelper4 a(Object[] objectArray) {
        Boat boat = (Boat)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        EntityHelper4.a.b = boat;
        EntityHelper4.a.c = vec3;
        return a;
    }
}

