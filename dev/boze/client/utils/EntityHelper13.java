/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityHelper13 {
    private final Vec3 a;
    private final float b;
    private final float c;
    private final float d;

    public EntityHelper13(Player player) {
        this.a = player.position();
        this.b = player.getYRot();
        this.c = player.getXRot();
        this.d = player.getYHeadRot();
    }

    public EntityHelper13(Vec3 vec3, float f, float f2, float f3) {
        this.a = vec3;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    public Vec3 a(Object[] objectArray) {
        return this.a;
    }

    public float a(Object[] objectArray) {
        return this.b;
    }

    public float b(Object[] objectArray) {
        return this.c;
    }

    public float c(Object[] objectArray) {
        return this.d;
    }
}

