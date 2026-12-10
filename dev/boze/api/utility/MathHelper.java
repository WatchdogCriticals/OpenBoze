/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.utility;

import dev.boze.api.internal.Instances;
import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class MathHelper {
    public static final float[] EMPTY_ROTATION;
    private static final long a;

    public static float[] calculateRotation(Vec3 vec3) {
        return Instances.getMath().calculateRotation(Minecraft.getInstance().player.getEyePosition(), vec3);
    }

    public static float[] calculateRotation(Vec3 vec3, Vec3 vec32) {
        return Instances.getMath().calculateRotation(vec3, vec32);
    }

    public static float[] calculateRotation(Vec3 vec3, boolean bl) {
        float[] fArray;
        long l = a ^ 0xCD140A9D7FBL;
        
        fArray = bl ? Instances.getMath().calculateRotation(Minecraft.getInstance().player.getEyePosition(), vec3) : EMPTY_ROTATION;
    
        return fArray;
    }

    public static float[] calculateRotation(Vec3 vec3, Vec3 vec32, boolean bl) {
        float[] fArray;
        long l = a ^ 0x3C954D8F0C32L;
        
        fArray = bl ? Instances.getMath().calculateRotation(vec3, vec32) : EMPTY_ROTATION;
    
        return fArray;
    }

    public static Vec3 getRotationVector(float f, float f2) {
        return Instances.getMath().getRotationVector(f, f2);
    }

    public static float normalizeAngle(float f) {
        return Instances.getMath().normalizeAngle(f);
    }

    public static Vec3 yawToVector(float f, double d) {
        return Instances.getMath().yawToVector(f, d);
    }

    public static Vec3 getDirectionalSpeed(double d) {
        return Instances.getMath().getDirectionalSpeed(d);
    }

    public static double lerp(double d, double d2, double d3) {
        return Instances.getMath().lerp(d, d2, d3);
    }

    public static float lerp(float f, float f2, float f3) {
        return Instances.getMath().lerp(f, f2, f3);
    }

    public static Vec3 lerp(double d, Vec3 vec3, Vec3 vec32) {
        return Instances.getMath().lerp(d, vec3, vec32);
    }

    public static double bringCloser(double d, double d2, double d3) {
        return Instances.getMath().bringCloser(d, d2, d3);
    }

    public static double clamp(double d, double d2, double d3) {
        return Instances.getMath().clamp(d, d2, d3);
    }

    public static int clamp(int n, int n2, int n3) {
        return Instances.getMath().clamp(n, n2, n3);
    }

    public static Vec3 clampToBox(Vec3 vec3, AABB aABB) {
        return Instances.getMath().clampToBox(vec3, aABB);
    }

    public static Vec3 closestPointToBox(Vec3 vec3, AABB aABB) {
        return Instances.getMath().closestPointToBox(vec3, aABB);
    }

    public static Vec3 normalize(Vec3 vec3) {
        return Instances.getMath().normalize(vec3);
    }

    public static double dotProduct(Vec3 vec3, Vec3 vec32) {
        return Instances.getMath().dotProduct(vec3, vec32);
    }

    public static Vec3 crossProduct(Vec3 vec3, Vec3 vec32) {
        return Instances.getMath().crossProduct(vec3, vec32);
    }

    public static double distance(Vec3 vec3, Vec3 vec32) {
        return Instances.getMath().distance(vec3, vec32);
    }

    public static double degreesToRadians(double d) {
        return Instances.getMath().degreesToRadians(d);
    }

    public static double radiansToDegrees(double d) {
        return Instances.getMath().radiansToDegrees(d);
    }

    public static double angleDifference(double d, double d2) {
        return Instances.getMath().angleDifference(d, d2);
    }

    public static Vec3 findClosestPointOnBox(AABB aABB, Vec3 vec3) {
        return Instances.getMath().findClosestPointOnBox(aABB, vec3);
    }

    public static Vec3 getBestAimPoint(AABB aABB) {
        return Instances.getMath().getBestAimPoint(aABB);
    }

    public static boolean isPointInBox(Vec3 vec3, AABB aABB) {
        return Instances.getMath().isPointInBox(vec3, aABB);
    }

    public static double fastSin(double d) {
        return Instances.getMath().fastSin(d);
    }

    public static double fastCos(double d) {
        return Instances.getMath().fastCos(d);
    }

    static {
        a = 52607082358102L;
        EMPTY_ROTATION = new float[]{0.0f, 0.0f};
    }
}

