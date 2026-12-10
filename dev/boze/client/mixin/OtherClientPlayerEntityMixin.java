/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.RemotePlayer
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.PlayerEntityMixin;
import dev.boze.client.mixininterfaces.IOtherClientPlayerEntity;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={RemotePlayer.class})
public abstract class OtherClientPlayerEntityMixin
extends PlayerEntityMixin
implements IOtherClientPlayerEntity {
    @Unique
    private boolean hasMoved = false;
    private static final long a = 112052697017719L;
    private static final Map g = new HashMap(13);

    @Override
    public boolean doDamage(DamageSource damageSource, float f) {
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"lerpMotion"}, at={@At(value="HEAD")})
    private void onSetVelocityClient(Vec3 vec3, CallbackInfo callbackInfo) {
        block8: {
            long l = a ^ 0x1F09C923E639L;
            
            if (this.tickCount < 20) return;
        
            {
                if (vec3.x != 0.0 || vec3.z != 0.0) break block8;
                return;
            }
        }
        this.hasMoved = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void onTickTail(CallbackInfo callbackInfo) {
        long l;
        block7: {
            l = a ^ 0x1BE0FB0BF0A2L;
            
            if (this.hasMoved) return;
        
            if (this.tickCount >= 20) break block7;
            return;
        }
        
        if (!(this.position().distanceToSqr(this.xo, this.yo, this.zo) > 1.0E-4)) return;
        this.hasMoved = true;
        return;
    
    }

    @Override
    public boolean hasMoved() {
        return this.hasMoved;
    }
}

