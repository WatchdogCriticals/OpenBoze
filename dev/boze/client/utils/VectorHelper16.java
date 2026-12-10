/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class VectorHelper16
extends HitResult {
    public static final VectorHelper16 a = new VectorHelper16();

    private VectorHelper16() {
        super(new Vec3(0.0, 0.0, 0.0));
    }

    public HitResult.Type getType() {
        return HitResult.Type.MISS;
    }
}

