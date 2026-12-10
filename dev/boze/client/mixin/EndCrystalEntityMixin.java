/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={EndCrystal.class})
public class EndCrystalEntityMixin
implements IEndCrystalEntity {
    @Unique
    private long lastAttackTime = 0L;
    @Unique
    private int hitsSinceLastAttack = 0;
    @Unique
    private long spawnTime;
    @Unique
    private boolean abandoned;

    @Override
    public long getLastAttackTime() {
        return this.lastAttackTime;
    }

    @Override
    public void setLastAttackTime(long l) {
        this.lastAttackTime = l;
    }

    @Override
    public int getHitsSinceLastAttack() {
        return this.hitsSinceLastAttack;
    }

    @Override
    public void setHitsSinceLastAttack(int n) {
        this.hitsSinceLastAttack = n;
    }

    @Override
    public long getSpawnTime() {
        return this.spawnTime;
    }

    @Override
    public float getTicksExisted() {
        return (float)(System.currentTimeMillis() - this.spawnTime) / 50.0f;
    }

    @Override
    public void setAbandoned() {
        this.abandoned = true;
    }

    @Override
    public boolean isAbandoned() {
        return this.abandoned;
    }

    @Inject(method={"<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V"}, at={@At(value="TAIL")})
    private void onInit(EntityType entityType, Level level, CallbackInfo callbackInfo) {
        this.spawnTime = System.currentTimeMillis();
    }
}

