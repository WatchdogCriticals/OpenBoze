/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.utils;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityHelper12 {
    public static Vector3d a(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        vector3d.x = vec3.x;
        vector3d.y = vec3.y;
        vector3d.z = vec3.z;
        return vector3d;
    }

    public static Vector3d b(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        double d = (Double)objectArray[2];
        vector3d.x = Mth.lerp((double)d, (double)entity.xOld, (double)entity.getX());
        vector3d.y = Mth.lerp((double)d, (double)entity.yOld, (double)entity.getY());
        vector3d.z = Mth.lerp((double)d, (double)entity.zOld, (double)entity.getZ());
        return vector3d;
    }

    public static Vec3 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        return new Vec3(Mth.clamp((double)vec3.x(), (double)aABB.minX, (double)aABB.maxX), Mth.clamp((double)vec3.y(), (double)aABB.minY, (double)aABB.maxY), Mth.clamp((double)vec3.z(), (double)aABB.minZ, (double)aABB.maxZ));
    }
}

