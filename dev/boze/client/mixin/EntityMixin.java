/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.client.Minecraft
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.vehicle.boat.Boat
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.instances.impl.OtherClientPlayerEntityImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixininterfaces.IEntity;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.Hitboxes;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.NoSwimPose;
import dev.boze.client.utils.EntityHelper4;
import dev.boze.client.utils.EntityHelper8;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.ModuleState18;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Entity.class})
public abstract class EntityMixin
implements IEntity {
    @Shadow
    public boolean noPhysics;
    @Shadow
    public boolean firstTick;
    @Shadow
    public int tickCount;
    @Shadow
    public boolean horizontalCollision;
    @Shadow
    public double xo;
    @Shadow
    public double yo;
    @Shadow
    public double zo;
    private static final long c = 11648519052633L;

    @Shadow
    public abstract AABB getBoundingBox();

    @Shadow
    public abstract double getFluidHeight(TagKey var1);

    @Shadow
    public abstract Vec3 calculateViewVector(float var1, float var2);

    @Shadow
    public abstract boolean isUnderWater();

    @Shadow
    @Nullable
    public abstract Entity getVehicle();

    @Shadow
    public abstract boolean isPassenger();

    @Shadow
    public abstract Vec3 getDeltaMovement();

    @Shadow
    public abstract boolean onGround();

    @Shadow
    public abstract boolean isSprinting();

    @Shadow
    public abstract double getX();

    @Shadow
    public abstract double getY();

    @Shadow
    public abstract double getZ();

    @Shadow
    public abstract float getYRot();

    @Shadow
    public abstract float getXRot();

    @Shadow
    public abstract Vec3 position();

    @Shadow
    public abstract Vec3 getLookAngle();

    @Shadow
    public void move(MoverType moverType, Vec3 vec3) {
    }

    @Shadow
    public abstract boolean isVisuallyCrawling();

    @Override
    public boolean isInWater() {
        return !this.firstTick && this.getFluidHeight(FluidTags.WATER) > 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isSprinting"}, at={@At(value="HEAD")}, cancellable=true)
    private void isSprinting$HEAD(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        block13: {
            long l2 = l = c ^ 0x61ACF9025B30L;
            long l3 = l2 ^ 0x76EAE946AC7CL;
            long l4 = l2 ^ 0x4E97A845056DL;
            long l5 = l2 ^ 0x5E468308EC19L;
            
            if (this != Minecraft.getInstance().player) return;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                if (ZkmStringPool.a("r", (Object)objectArray, (long)4716441950034357718L, (long)l) == false) break block13;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray2, (long)4674325449051008928L, (long)l), (Object)objectArray3, (long)4761108479511063305L, (long)l) == false) break block13;
            }
            callbackInfoReturnable.setReturnValue((Object)true);
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)NoSwimPose.x, (Object)new Object[0], (long)4681085068892531051L, (long)l) == false) return;
    
        {
            if (!this.isUnderWater()) return;
        }
        callbackInfoReturnable.setReturnValue((Object)false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getViewVector"}, at={@At(value="HEAD")}, cancellable=true)
    public void injectRotationFix(float f, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = c ^ 0x13D2609278BL;
        long l3 = l2 ^ 0x147594416CB7L;
        long l4 = l2 ^ 0x517518B3DCD3L;
        if (this != Minecraft.getInstance().player) return;
        ClientComponent11 clientComponent11 = GhostRotations.x.O;
        
        if (clientComponent11 != null) {
            callbackInfoReturnable.setReturnValue((Object)this.calculateViewVector(clientComponent11.b(new Object[0]), clientComponent11.a(new Object[0])));
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)4392440500715268596L, (long)l) != false) return;
    
        {
            if (AntiCheat.x.D.a() == false) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = 100.0;
            objectArray[0] = l3;
            if (Options.M.a(objectArray)) return;
        }
        callbackInfoReturnable.setReturnValue((Object)this.calculateViewVector(((ClientPlayerEntityAccessor)((Object)this)).getLastPitchClient(), ((ClientPlayerEntityAccessor)((Object)this)).getLastYawClient()));
    }

    @Inject(method={"push(Lnet/minecraft/world/entity/Entity;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushAwayFrom(Entity entity, CallbackInfo callbackInfo) {
        if (this == Minecraft.getInstance().player) {
            ModuleState18 moduleState18 = Bootstrap.d.post(ModuleState18.a(new Object[0]));
            if (moduleState18.a(new Object[0])) {
                callbackInfo.cancel();
            }
        } else if (entity instanceof RemotePlayerSubclass || entity instanceof OtherClientPlayerEntityImpl) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"move"}, at={@At(value="HEAD")})
    private void onMove(MoverType moverType, Vec3 vec3, CallbackInfo callbackInfo) {
        if (this instanceof LivingEntity) {
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = (LivingEntity)this;
            Bootstrap.d.post(EntityHelper8.a(objectArray));
        } else if (this instanceof Boat) {
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = (Boat)this;
            Bootstrap.d.post(EntityHelper4.a(objectArray));
        }
    }

    @Inject(method={"getPickRadius"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetTargetingMargin(CallbackInfoReturnable callbackInfoReturnable) {
        long l = c ^ 0x6B98E9611D64L;
        long l2 = l ^ 0x200FB1F315BBL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (Entity)this;
        objectArray[0] = l2;
        float f = (float)ZkmStringPool.a("\u00fd", (Object)Hitboxes.x, (Object)objectArray, (long)535061970406554311L, (long)l);
        
        if (f != 0.0f) {
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(f));
        }
    
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;setPos(Lnet/minecraft/world/phys/Vec3;)V")})
    private void inject$stepEvent(MoverType moverType, Vec3 vec3, CallbackInfo callbackInfo, @Local(name={"movement"}) Vec3 vec32) {
        if (this == Minecraft.getInstance().player) {
            Object[] objectArray = new Object[1];
            objectArray[0] = vec32.y;
            Bootstrap.d.post(DoubleState2.a(objectArray));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void getPose$RETURN(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = c ^ 0x4A1307F49658L;
        long l3 = l2 ^ 0x5D5517B06114L;
        long l4 = l2 ^ 0x652856B3C805L;
        long l5 = l2 ^ 0x29D76BC3E85CL;
        
        if (this != Minecraft.getInstance().player) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-8350798195915579202L, (long)l) == false) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            if (ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray, (long)-8235217275767610680L, (long)l), (Object)objectArray2, (long)-8165539040482854991L, (long)l) == false) return;
        }
        callbackInfoReturnable.setReturnValue((Object)Pose.FALL_FLYING);
    }
}

