/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.Holder
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.EntityMixin;
import dev.boze.client.mixininterfaces.ILivingEntity;
import dev.boze.client.mixininterfaces.ILivingEntityClientAttack;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.movement.AntiLevitation;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.NoSlow;
import dev.boze.client.systems.modules.movement.Sprint;
import dev.boze.client.systems.modules.render.HandTweaks;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState21;
import dev.boze.client.utils.state.ModuleState8;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LivingEntity.class})
public abstract class LivingEntityMixin
extends EntityMixin
implements ILivingEntityClientAttack,
ILivingEntity {
    @Unique
    private long damageSyncTime = 0L;
    @Shadow
    public int noJumpDelay;
    private static final long d = 127232652148019L;

    @Shadow
    public abstract float getHealth();

    @Shadow
    public abstract boolean hasEffect(Holder var1);

    @Shadow
    @Nullable
    public abstract MobEffectInstance getEffect(Holder var1);

    @Shadow
    public abstract void remove(Entity.RemovalReason var1);

    @Shadow
    public abstract ItemStack getItemBySlot(EquipmentSlot var1);

    @Shadow
    public abstract ItemStack getUseItem();

    @Override
    public long boze$getDamageSyncTime() {
        return this.damageSyncTime;
    }

    @Override
    public void boze$setDamageSyncTime(long l) {
        this.damageSyncTime = l;
    }

    @WrapOperation(method={"updatingUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;isUsingItem()Z")})
    private boolean tickActiveItemStack$physicsTimer(LivingEntity livingEntity, Operation operation) {
        if (ClientComponent81.s && livingEntity == Minecraft.getInstance().player) {
            return false;
        }
        return (Boolean)operation.call(new Object[]{livingEntity});
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="HEAD")})
    private void onConsumeItem(CallbackInfo callbackInfo) {
        long l = d ^ 0x5137DAA5CF26L;
        long l2 = l ^ 0x6B2E2B37800EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)objectArray, (long)3911134815115332561L, (long)l);
    }

    @Inject(method={"travel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTravel(Vec3 vec3, CallbackInfo callbackInfo) {
        if (this instanceof LocalPlayer) {
            ModuleState21 moduleState21 = ModuleState21.a(new Object[0]);
            Bootstrap.d.post(moduleState21);
            if (moduleState21.a(new Object[0])) {
                callbackInfo.cancel();
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isFallFlying"}, at={@At(value="TAIL")}, cancellable=true)
    public void recast2b2tSticky(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2;
        long l3;
        long l4;
        block10: {
            long l5 = l4 = d ^ 0x10D5041DC90DL;
            l3 = l5 ^ 0x441301FE0528L;
            l2 = l5 ^ 0x7EBC9C86DE2BL;
            l = l5 ^ 0x46C1DD85773AL;
            
            if (Minecraft.getInstance().player == null) return;
        
            {
                if (this == Minecraft.getInstance().player) break block10;
                return;
            }
        }
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)3684826993096662913L, (long)l4) == false) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            if (ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray, (long)3641585176330411511L, (long)l4), (Object)objectArray2, (long)3667382578522490221L, (long)l4) == false) return;
        }
        callbackInfoReturnable.setReturnValue((Object)true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"aiStep"}, at={@At(value="HEAD")}, cancellable=true)
    public void tickMovement$HEAD(CallbackInfo callbackInfo) {
        long l;
        long l2;
        block20: {
            long l3 = l2 = d ^ 0x5AE904210E53L;
            long l4 = l3 ^ 0x41EF72ADEFDL;
            l = l3 ^ 0x6569FAA9C347L;
            
            if (this.noJumpDelay <= 0) break block20;
        
            {
                if (this != Minecraft.getInstance().player || ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)-720632582889939870L, (long)l2) == false) break block20;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray, (long)-609428256955129407L, (long)l2) == CreativeControlMode.Recast) {
                this.noJumpDelay = 0;
            }
        }
        
        if (Minecraft.getInstance().player == null) return;
    
        {
            if (!this.equals(Minecraft.getInstance().player.getVehicle())) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            if (ZkmStringPool.a("\u00fd", (Object)BoatFly.x, (Object)objectArray, (long)-590609278449507269L, (long)l2) == false) return;
        }
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"travelInAir"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getEffect(Lnet/minecraft/core/Holder;)Lnet/minecraft/world/effect/MobEffectInstance;")})
    @Nullable
    public MobEffectInstance travelMidAir$getStatusEffect(LivingEntity livingEntity, Holder holder, Operation operation) {
        block8: {
            long l = d ^ 0xA9C9EE54266L;
            
            if (ZkmStringPool.a("\u00fd", (Object)AntiLevitation.x, (Object)new Object[0], (long)-5059059645415321513L, (long)l) == false) break block8;
        
            {
                if (livingEntity != Minecraft.getInstance().player || holder != MobEffects.LEVITATION) break block8;
                return null;
            }
        }
        return (MobEffectInstance)operation.call(new Object[]{livingEntity, holder});
    }

    @WrapOperation(method={"handleRelativeFrictionAndCalculateMovement"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getFrictionInfluencedSpeed(F)F")})
    private float applyMovementInput$instantAcceleration(LivingEntity livingEntity, float f, Operation operation) {
        long l;
        long l2 = l = d ^ 0x15447F392755L;
        long l3 = l2 ^ 0xA71B0DD1E61L;
        long l4 = l2 ^ 0xFFF02E2B66DL;
        float f2 = ((Float)operation.call(new Object[]{livingEntity, Float.valueOf(f)})).floatValue();
        
        if (livingEntity != Minecraft.getInstance().player) {
            return f2;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("\u00fd", (Object)Sprint.x, (Object)objectArray, (long)-2310372132483471057L, (long)l) == false) {
            return f2;
        }
    
        double d = Math.sqrt(livingEntity.zza * livingEntity.zza + livingEntity.xxa * livingEntity.xxa);
        if (d > 1.0) {
            d = 1.0;
        }
        
        if (d < 1.0E-7) {
            return f2;
        }
    
        Vec3 vec3 = livingEntity.getDeltaMovement();
        double d2 = Math.sqrt(vec3.x * vec3.x + vec3.z * vec3.z);
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        double d3 = ClientComponent94.a(objectArray);
        
        if (d2 >= d3) {
            return f2;
        }
    
        float f3 = (float)((d3 - d2) / d);
        return Math.max(f2, f3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"jumpFromGround"}, at={@At(value="HEAD")})
    private void onJumpPre(CallbackInfo callbackInfo) {
        long l;
        block13: {
            long l2 = l = d ^ 0x30623B0970F1L;
            long l3 = l2 ^ 0x6547B054DC68L;
            long l4 = l2 ^ 0x7437D8B93424L;
            
            if (Minecraft.getInstance().player == null) {
                return;
            }
        
            
            if (this != Minecraft.getInstance().player) {
                return;
            }
        
            
            if (!ClientComponent34.a.a(new Object[0])) break block13;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray, (long)-8591116520075918291L, (long)l) != false) break block13;
            }
            ClientComponent81.b = Minecraft.getInstance().player.getYRot();
            ClientComponent81.c = Minecraft.getInstance().player.getXRot();
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            Minecraft.getInstance().player.setYRot(ClientComponent34.a.a(objectArray));
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(Minecraft.getInstance().player.getXRot());
        objectArray[0] = Float.valueOf(Minecraft.getInstance().player.getYRot());
        ModuleState15 moduleState15 = ModuleState15.a(objectArray);
        
        Bootstrap.d.post(moduleState15);
        ClientComponent81.b = Minecraft.getInstance().player.getYRot();
        ClientComponent81.c = Minecraft.getInstance().player.getXRot();
        if (!moduleState15.a(new Object[0])) return;
        Minecraft.getInstance().player.setYRot(moduleState15.d);
        Minecraft.getInstance().player.setXRot(moduleState15.e);
        return;
    
    }

    @Inject(method={"jumpFromGround"}, at={@At(value="RETURN")})
    private void onJumpPost(CallbackInfo callbackInfo) {
        if (Minecraft.getInstance().player == null) {
            return;
        }
        if (this != Minecraft.getInstance().player) {
            return;
        }
        Minecraft.getInstance().player.setYRot(ClientComponent81.b);
        Minecraft.getInstance().player.setXRot(ClientComponent81.c);
    }

    @Inject(method={"canStandOnFluid"}, at={@At(value="HEAD")}, cancellable=true)
    private void onCanWalkOnFluid(FluidState fluidState, CallbackInfoReturnable callbackInfoReturnable) {
        if (this != Minecraft.getInstance().player) {
            return;
        }
        ModuleState8 moduleState8 = Bootstrap.d.post(ModuleState8.a(new Object[]{fluidState}));
        callbackInfoReturnable.setReturnValue((Object)moduleState8.a(new Object[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getCurrentSwingDuration"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetHandSwingDuration(CallbackInfoReturnable callbackInfoReturnable) {
        block8: {
            long l;
            block9: {
                l = d ^ 0x2F2231DA54D8L;
                
                if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)-5803809850605533463L, (long)l) == false) break block8;
            
                {
                    if (!this.hasEffect(MobEffects.HASTE)) break block9;
                }
                callbackInfoReturnable.setReturnValue((Object)(HandTweaks.x.z.a(new Object[0]) - (1 + this.getEffect(MobEffects.HASTE).getAmplifier())));
                return;
            }
            
            if (this.hasEffect(MobEffects.MINING_FATIGUE)) {
                callbackInfoReturnable.setReturnValue((Object)(HandTweaks.x.z.a(new Object[0]) + (1 + this.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) * 2));
                return;
            }
        
            callbackInfoReturnable.setReturnValue((Object)HandTweaks.x.z.a(new Object[0]));
        }
    }
}

