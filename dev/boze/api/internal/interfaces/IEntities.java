/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.internal.interfaces;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public interface IEntities {
    public boolean isWithinRange(Entity var1, double var2);

    public double getDistance(Entity var1, Entity var2);

    public Vec3 getEyePos(Entity var1);

    public boolean canSee(Entity var1, Entity var2);

    public Vec3 getInterpolatedPos(Entity var1, float var2);

    public float getHealth(Entity var1);

    public float getMaxHealth(Entity var1);

    public int getArmorDurability(Entity var1);

    public boolean hasTotem(Entity var1);

    public int getPing(Player var1);

    public boolean isHostile(Entity var1);

    public boolean isPassive(Entity var1);

    public boolean isFriend(Entity var1);

    public boolean isTarget(Entity var1);

    public boolean isInHole(Entity var1, boolean var2);

    public boolean isBurrowed(Entity var1);

    public boolean isAlive(Entity var1);

    public boolean isInvisible(Entity var1);

    public boolean isMoving(Entity var1);

    public GameType getGameMode(Player var1);
}

