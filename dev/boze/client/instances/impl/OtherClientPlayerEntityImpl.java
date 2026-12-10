/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.RemotePlayer
 *  net.minecraft.world.damagesource.DamageSource
 */
package dev.boze.client.instances.impl;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.mixininterfaces.ILivingEntityClientAttack;
import dev.boze.client.mixininterfaces.IOtherClientPlayerEntity;
import dev.boze.client.utils.EntityHelper13;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.util.function.BooleanSupplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.damagesource.DamageSource;

public class OtherClientPlayerEntityImpl
extends RemotePlayer
implements MinecraftAccessor,
IOtherClientPlayerEntity,
ILivingEntityClientAttack {
    private BooleanSupplier a;
    public EntityHelper13 b;
    private static final long c = 25988727084243L;

    public OtherClientPlayerEntityImpl(long l, ClientLevel clientLevel, GameProfile gameProfile) {
        long l2 = (l = c ^ l) ^ 0x2FDA015367D2L;
        super(clientLevel, gameProfile);
        this.a = () -> true;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.setId(ClientComponent88.a(objectArray));
    }

    public void markHurt() {
    }

    public float getYRot() {
        return super.getYRot();
    }

    public float getXRot() {
        return super.getXRot();
    }

    public float getYHeadRot() {
        return super.getYHeadRot();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void aiStep() {
        block16: {
            block15: {
                block14: {
                    block12: {
                        block13: {
                            var1_1 = OtherClientPlayerEntityImpl.c ^ 118674054286871L;
                            var3_2 = ZkmStringPool.a("r", (long)2259900743515146670L, (long)var1_1);
                            
                            v0 = this;
                            if (var3_2 != false) break block12;
                        
                            {
                                if (v0.b == null) break block13;
                            }
                            this.xo = this.getX();
                            this.yo = this.getY();
                            this.zo = this.getZ();
                            this.setPos(this.b.a((Object[])new Object[0]).x, this.b.a((Object[])new Object[0]).y, this.b.a((Object[])new Object[0]).z);
                            this.setRot(this.b.a(new Object[0]), this.b.b(new Object[0]));
                            this.setYHeadRot(this.b.c(new Object[0]));
                            this.b = null;
                        }
                        this.updateSwingTime();
                        v0 = this;
                    }
                    
                    v3 = v0.onGround();
                    if (var3_2 != false) break block14;
                
                    {
                        if (!v3) ** GOTO lbl38
                    }
                    v3 = this.isDeadOrDying();
                }
                
                if (!v3) break block15;
lbl38:
                // 2 sources

                v6 = 0.0f;
                break block16;
            
            }
            v6 = (float)Math.min(0.1, this.getDeltaMovement().horizontalDistance());
        }
        var4_3 = v6;
        this.avatarState().updateBob(var4_3);
        this.pushEntities();
    }

    @Override
    public boolean shouldClientAttack() {
        return this.a.getAsBoolean();
    }

    @Override
    public boolean returnDamage(DamageSource damageSource, float f) {
        IOtherClientPlayerEntity.super.returnDamage(damageSource, f);
        return true;
    }

    @Override
    public boolean shouldDamage() {
        return true;
    }

    @Override
    public boolean hasMoved() {
        return true;
    }
}

