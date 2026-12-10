/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.gui.components.ClientComponent11;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class VectorHelper {
    public static ClientComponent11 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = vec32.subtract(vec3);
        return VectorHelper.b(new Object[]{vec33});
    }

    public static ClientComponent11 b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec3.z();
        objectArray2[0] = vec3.x();
        float f = VectorHelper.a(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = vec3.horizontalDistance();
        objectArray3[0] = vec3.y();
        float f2 = VectorHelper.b(objectArray3);
        return new ClientComponent11(f, f2);
    }

    public static float a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        return (float)Math.toDegrees(Math.atan2(d2, d)) - 90.0f;
    }

    private static float b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        return (float)(-Math.toDegrees(Math.atan2(d, d2)));
    }
}

