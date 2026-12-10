/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixin.WorldMixin;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.EntityHelper7;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientLevel.class})
public abstract class ClientWorldMixin
extends WorldMixin {
    @Unique
    private static boolean boze_replacingEntity;
    private static final long a;

    @WrapOperation(method={"tickNonPassenger"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;tick()V")})
    private void tickEntity$physicsTimer(Entity entity, Operation operation) {
        if (ClientComponent81.s && !(entity instanceof LocalPlayer)) {
            return;
        }
        operation.call(new Object[]{entity});
    }

    @Inject(method={"addEntity"}, at={@At(value="HEAD")})
    private void onAddEntity(Entity entity, CallbackInfo callbackInfo) {
        long l = a ^ 0x38DA5EAEC1D7L;
        long l2 = l ^ 0x7ABD5E0DFA7AL;
        boze_replacingEntity = true;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entity;
        ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)objectArray, (long)7165205916757221846L, (long)l);
    }

    @Inject(method={"addEntity"}, at={@At(value="TAIL")})
    private void onAddedEntity(Entity entity, CallbackInfo callbackInfo) {
        boze_replacingEntity = false;
        if (entity != null) {
            Bootstrap.d.post(EntityHelper5.a(new Object[]{entity}));
        }
    }

    @Inject(method={"removeEntity"}, at={@At(value="HEAD")})
    private void onRemoveEntity(int n, Entity.RemovalReason removalReason, CallbackInfo callbackInfo) {
        long l = a ^ 0x236987CDBFEFL;
        long l2 = l ^ 0xEF358E122EBL;
        Entity entity = this.getEntity(n);
        
        if (entity != null) {
            Object[] objectArray = new Object[4];
            objectArray[3] = l2;
            objectArray[2] = boze_replacingEntity;
            objectArray[1] = removalReason;
            objectArray[0] = entity;
            Bootstrap.d.post(EntityHelper7.a(objectArray));
        }
    
    }

    static {
        a = 57213980943845L;
        boze_replacingEntity = false;
    }
}

