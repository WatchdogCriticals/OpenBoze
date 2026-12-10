/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixininterfaces;

public interface IEndCrystalEntity {
    public long getLastAttackTime();

    public void setLastAttackTime(long var1);

    public int getHitsSinceLastAttack();

    public void setHitsSinceLastAttack(int var1);

    public long getSpawnTime();

    public float getTicksExisted();

    public void setAbandoned();

    public boolean isAbandoned();
}

