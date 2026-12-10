/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Vec3i
 *  org.joml.Vector3d
 */
package dev.boze.client.mixininterfaces;

import net.minecraft.core.Vec3i;
import org.joml.Vector3d;

public interface IVec3d {
    public void set(double var1, double var3, double var5);

    public void set(Vec3i var1);

    public void set(Vector3d var1);

    public void setY(double var1);
}

