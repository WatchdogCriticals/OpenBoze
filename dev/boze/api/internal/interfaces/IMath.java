/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.internal.interfaces;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface IMath {
    public float[] calculateRotation(Vec3 var1, Vec3 var2);

    public Vec3 getRotationVector(float var1, float var2);

    public float normalizeAngle(float var1);

    public Vec3 yawToVector(float var1, double var2);

    public Vec3 getDirectionalSpeed(double var1);

    public double lerp(double var1, double var3, double var5);

    public float lerp(float var1, float var2, float var3);

    public Vec3 lerp(double var1, Vec3 var3, Vec3 var4);

    public double bringCloser(double var1, double var3, double var5);

    public double clamp(double var1, double var3, double var5);

    public int clamp(int var1, int var2, int var3);

    public Vec3 clampToBox(Vec3 var1, AABB var2);

    public Vec3 closestPointToBox(Vec3 var1, AABB var2);

    public Vec3 normalize(Vec3 var1);

    public double dotProduct(Vec3 var1, Vec3 var2);

    public Vec3 crossProduct(Vec3 var1, Vec3 var2);

    public double distance(Vec3 var1, Vec3 var2);

    public double degreesToRadians(double var1);

    public double radiansToDegrees(double var1);

    public double angleDifference(double var1, double var3);

    public Vec3 findClosestPointOnBox(AABB var1, Vec3 var2);

    public Vec3 getBestAimPoint(AABB var1);

    public boolean isPointInBox(Vec3 var1, AABB var2);

    public double fastSin(double var1);

    public double fastCos(double var1);
}

