/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleEngine
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.world.entity.Entity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IParticleManager;
import dev.boze.client.utils.state.ModuleState25;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ParticleEngine.class})
public class ParticleManagerMixin
implements IParticleManager {
    @Unique
    private boolean paused;
    private static final long a = 3650629625572L;

    @Inject(at={@At(value="HEAD")}, method={"createParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)Lnet/minecraft/client/particle/Particle;"}, cancellable=true)
    public void onAddParticleWithParams(ParticleOptions particleOptions, double d, double d2, double d3, double d4, double d5, double d6, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x40E8B068D530L;
        long l2 = l ^ 0x487F1D2487L;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = particleOptions;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-5327724868567401714L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue(null);
        }
    
    }

    @Inject(at={@At(value="HEAD")}, method={"add(Lnet/minecraft/client/particle/Particle;)V"}, cancellable=true)
    public void onAddParticle(Particle particle, CallbackInfo callbackInfo) {
        long l = a ^ 0x686AAF258AFEL;
        long l2 = l ^ 0x75D84539C063L;
        
        if (this.paused) {
            callbackInfo.cancel();
            return;
        }
    
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = particle;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-1614427194120046886L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(at={@At(value="HEAD")}, method={"createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;)V"}, cancellable=true)
    public void onAddEmmiter(Entity entity, ParticleOptions particleOptions, CallbackInfo callbackInfo) {
        ModuleState25 moduleState25 = Bootstrap.d.post(ModuleState25.a(new Object[]{particleOptions}));
        if (moduleState25.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(at={@At(value="HEAD")}, method={"createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;I)V"}, cancellable=true)
    public void onAddEmmiterAged(Entity entity, ParticleOptions particleOptions, int n, CallbackInfo callbackInfo) {
        ModuleState25 moduleState25 = Bootstrap.d.post(ModuleState25.a(new Object[]{particleOptions}));
        if (moduleState25.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Override
    public boolean isPaused() {
        return this.paused;
    }

    @Override
    public void setPaused(boolean bl) {
        this.paused = bl;
    }
}

