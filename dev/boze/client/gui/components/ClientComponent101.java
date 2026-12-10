/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.entity.projectile.ThrowableProjectile
 *  net.minecraft.world.entity.projectile.arrow.AbstractArrow
 *  net.minecraft.world.entity.projectile.arrow.Arrow
 *  net.minecraft.world.entity.projectile.arrow.ThrownTrident
 *  net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball
 *  net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball
 *  net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.CrossbowItem
 *  net.minecraft.world.item.EggItem
 *  net.minecraft.world.item.EnderpearlItem
 *  net.minecraft.world.item.ExperienceBottleItem
 *  net.minecraft.world.item.FishingRodItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.SnowballItem
 *  net.minecraft.world.item.ThrowablePotionItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.item.component.ChargedProjectiles
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.material.FlowingFluid
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Quaterniond
 *  org.joml.Quaterniondc
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.CrossbowItemAccessor;
import dev.boze.client.mixin.PersistentProjectileEntityAccessor;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.VectorHelper16;
import dev.boze.client.utils.VectorHelper7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent101
implements MinecraftAccessor {
    private static final BlockPos.MutableBlockPos a;
    private static final Vec3 b;
    private static final Vec3 c;
    public final Vector3d d = new Vector3d();
    private final Vector3d e = new Vector3d();
    private double f;
    private double g;
    private double h;
    private static final long i;

    public boolean a(Object[] objectArray) {
        double d;
        long l;
        double d2;
        double d3;
        ItemStack itemStack;
        Entity entity;
        block3: {
            block2: {
                entity = (Entity)objectArray[0];
                long l2 = (Long)objectArray[1];
                itemStack = (ItemStack)objectArray[2];
                d3 = (Double)objectArray[3];
                d2 = (Double)objectArray[4];
                l = (l2 = i ^ l2) ^ 0x20F8FA7AE03EL;
                CallSite callSite = ZkmStringPool.a("r", (long)1846026416487514764L, (long)l2);
                if (!(entity instanceof LocalPlayer)) break block2;
                d = Mth.lerp((double)d2, (double)ClientComponent81.g, (double)((ClientPlayerEntityAccessor)entity).getLastYawClient());
                if (callSite != null) break block3;
            }
            d = Mth.lerp((double)d2, (double)entity.yRotO, (double)entity.getYRot());
        }
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d2;
        objectArray2[4] = d3;
        objectArray2[3] = itemStack;
        objectArray2[2] = d;
        objectArray2[1] = l;
        objectArray2[0] = entity;
        return this.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block70: {
            block69: {
                block68: {
                    block67: {
                        var2_2 = (Entity)var1_1[0];
                        var7_3 = (Long)var1_1[1];
                        var9_4 = (Double)var1_1[2];
                        var11_5 = (ItemStack)var1_1[3];
                        var3_6 = (Double)var1_1[4];
                        var5_7 = (Double)var1_1[5];
                        v0 = var7_3 = ClientComponent101.i ^ var7_3;
                        var12_8 = v0 ^ 48400596638667L;
                        var14_9 = v0 ^ 1335994459075L;
                        var17_10 = var11_5.getItem();
                        var16_11 = ZkmStringPool.a("r", (long)883961061082519382L, (long)var7_3);
                        
                        v1 = var17_10 instanceof BowItem;
                    
                        {
                            if (!v1) ** GOTO lbl61
                            v5 = var2_2 instanceof LivingEntity;
                        }
                        if (!v5) ** GOTO lbl61
                        var18_12 = (LivingEntity)var2_2;
                        var19_13 = BowItem.getPowerForTime((int)var18_12.getTicksUsingItem());
                        
                        
                        if (var19_13 <= 0.0) {
                            return false;
                        }
                    
                    
                        v8 = new Object[9];
                        v8[8] = var5_7;
                        v8[7] = 0.6;
                        v8[6] = 0.05000000074505806;
                        v8[5] = var3_6;
                        v8[4] = var19_13 * 3.0;
                        v8[3] = 0.0;
                        v8[2] = var14_9;
                        v8[1] = var9_4;
                        v8[0] = var2_2;
                        this.a(v8);
                        
                        return true;
lbl61:
                        // 2 sources

                        v9 = var17_10 instanceof CrossbowItem;
                    
                        
                        if (v9) {
                        }
                        ** GOTO lbl103
                    
                        var19_14 = (ChargedProjectiles)var11_5.getOrDefault(DataComponents.CHARGED_PROJECTILES, (Object)ChargedProjectiles.EMPTY);
                        
                        
                        if (var19_14.isEmpty()) {
                            return false;
                        }
                    
                    
                        v14 = new Object[9];
                        v14[8] = var5_7;
                        v14[7] = 0.6;
                        v14[6] = 0.05000000074505806;
                        v14[5] = var3_6;
                        v14[4] = (double)CrossbowItemAccessor.getSpeed(var19_14);
                        v14[3] = 0.0;
                        v14[2] = var14_9;
                        v14[1] = var9_4;
                        v14[0] = var2_2;
                        this.a(v14);
                        
                        return true;
lbl103:
                        // 1 sources

                        v15 = var17_10 instanceof FishingRodItem;
                    
                        
                        
                        if (!v15) break block67;
                    
                        v18 = new Object[3];
                        v18[2] = var5_7;
                        v18[1] = var12_8;
                        v18[0] = var2_2;
                        this.e(v18);
                        return true;
                    
                    }
                    v21 = var17_10 instanceof TridentItem;
                    
                    
                    if (!v21) break block68;
                
                    v23 = new Object[9];
                    v23[8] = var5_7;
                    v23[7] = 0.99;
                    v23[6] = 0.05000000074505806;
                    v23[5] = var3_6;
                    v23[4] = 2.5;
                    v23[3] = 0.0;
                    v23[2] = var14_9;
                    v23[1] = var9_4;
                    v23[0] = var2_2;
                    this.a(v23);
                    return true;
                
                }
                
                
                if (!(var17_10 instanceof SnowballItem)) {
                }
                ** GOTO lbl188
            
                v27 = var17_10 instanceof EggItem;
            
                
                
                if (!v27) {
                }
                ** GOTO lbl188
            
                v30 = var17_10 instanceof EnderpearlItem;
            
                
                
                if (!v30) break block69;
            
lbl188:
                // 3 sources

                v33 = new Object[9];
                v33[8] = var5_7;
                v33[7] = 0.8;
                v33[6] = 0.03;
                v33[5] = var3_6;
                v33[4] = 1.5;
                v33[3] = 0.0;
                v33[2] = var14_9;
                v33[1] = var9_4;
                v33[0] = var2_2;
                this.a(v33);
                return true;
            
            }
            v36 = var17_10 instanceof ExperienceBottleItem;
            
            
            if (!v36) break block70;
        
            v38 = new Object[9];
            v38[8] = var5_7;
            v38[7] = 0.8;
            v38[6] = 0.07;
            v38[5] = var3_6;
            v38[4] = 0.7;
            v38[3] = -20.0;
            v38[2] = var14_9;
            v38[1] = var9_4;
            v38[0] = var2_2;
            this.a(v38);
            return true;
        
        }
        
        
        if (var17_10 instanceof ThrowablePotionItem == false) return false;
    
        v42 = new Object[9];
        v42[8] = var5_7;
        v42[7] = 0.8;
        v42[6] = 0.05;
        v42[5] = var3_6;
        v42[4] = 0.5;
        v42[3] = -20.0;
        v42[2] = var14_9;
        v42[1] = var9_4;
        v42[0] = var2_2;
        this.a(v42);
        return true;
    
    }

    public void a(Object[] objectArray) {
        double d;
        long l;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        Entity entity;
        block3: {
            double d8;
            block2: {
                entity = (Entity)objectArray[0];
                d7 = (Double)objectArray[1];
                long l2 = (Long)objectArray[2];
                d6 = (Double)objectArray[3];
                d5 = (Double)objectArray[4];
                d4 = (Double)objectArray[5];
                d3 = (Double)objectArray[6];
                d2 = (Double)objectArray[7];
                d8 = (Double)objectArray[8];
                l = (l2 = i ^ l2) ^ 0x7EF3A2995FE1L;
                CallSite callSite = ZkmStringPool.a("r", (long)6513127487910347121L, (long)l2);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = d8;
                objectArray2[1] = entity;
                objectArray2[0] = this.d;
                EntityHelper12.b(objectArray2).add(0.0, (double)entity.getEyeHeight(entity.getPose()), 0.0);
                CallSite callSite2 = callSite;
                if (!(entity instanceof LocalPlayer)) break block2;
                d = Mth.lerp((double)d8, (double)ClientComponent81.h, (double)((ClientPlayerEntityAccessor)entity).getLastPitchClient());
                if (callSite2 != null) break block3;
            }
            d = Mth.lerp((double)d8, (double)entity.xRotO, (double)entity.getXRot());
        }
        Object[] objectArray3 = new Object[9];
        objectArray3[8] = d2;
        objectArray3[7] = l;
        objectArray3[6] = d3;
        objectArray3[5] = d4;
        objectArray3[4] = d5;
        objectArray3[3] = d6;
        objectArray3[2] = d;
        objectArray3[1] = d7;
        objectArray3[0] = entity;
        this.c(objectArray3);
    }

    public void b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[5];
        double d5 = (Double)objectArray[6];
        double d6 = (Double)objectArray[7];
        double d7 = (Double)objectArray[8];
        double d8 = (Double)objectArray[9];
        long l2 = (l = i ^ l) ^ 0x55C8B6BF7989L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d8;
        objectArray2[1] = entity;
        objectArray2[0] = this.d;
        EntityHelper12.b(objectArray2).add(0.0, (double)entity.getEyeHeight(entity.getPose()), 0.0);
        Object[] objectArray3 = new Object[9];
        objectArray3[8] = d7;
        objectArray3[7] = l2;
        objectArray3[6] = d6;
        objectArray3[5] = d5;
        objectArray3[4] = d4;
        objectArray3[3] = d3;
        objectArray3[2] = d2;
        objectArray3[1] = d;
        objectArray3[0] = entity;
        this.c(objectArray3);
    }

    /*
     * Unable to fully structure code
     */
    private void c(Object[] var1_1) {
        block8: {
            block7: {
                var18_2 = (Entity)var1_1[0];
                var2_3 = (Double)var1_1[1];
                var4_4 = (Double)var1_1[2];
                var6_5 = (Double)var1_1[3];
                var8_6 = (Double)var1_1[4];
                var10_7 = (Double)var1_1[5];
                var12_8 = (Double)var1_1[6];
                var14_9 = (Long)var1_1[7];
                var16_10 = (Double)var1_1[8];
                var14_9 = ClientComponent101.i ^ var14_9;
                var19_11 = ZkmStringPool.a("r", (long)-1124199913740489868L, (long)var14_9);
                
                v0 = var10_7;
                if (var19_11 == null) break block7;
                if (v0 == 0.0) {
                }
                ** GOTO lbl26
            
                var20_12 = -Math.sin(var2_3 * 0.017453292) * Math.cos(var4_4 * 0.017453292);
                var22_13 = -Math.sin((var4_4 + var6_5) * 0.017453292);
                var24_14 = Math.cos(var2_3 * 0.017453292) * Math.cos(var4_4 * 0.017453292);
                
                break block8;
lbl26:
                // 1 sources

                v0 = var4_4;
            
            }
            v3 = new Object[2];
            v3[1] = Float.valueOf((float)var2_3);
            v3[0] = Float.valueOf((float)v0 - 90.0f);
            var26_15 = VectorHelper7.a(v3);
            var27_16 = new Quaterniond().setAngleAxis(var10_7, var26_15.x, var26_15.y, var26_15.z);
            v4 = new Object[2];
            v4[1] = Float.valueOf((float)var2_3);
            v4[0] = Float.valueOf((float)var4_4);
            var28_17 = VectorHelper7.a(v4);
            var29_18 = new Vector3d(var28_17.x, var28_17.y, var28_17.z);
            var29_18.rotate((Quaterniondc)var27_16);
            var20_12 = var29_18.x;
            var22_13 = var29_18.y;
            var24_14 = var29_18.z;
        }
        this.e.set(var20_12, var22_13, var24_14).normalize().mul(var8_6);
        var26_15 = var18_2.getDeltaMovement();
        
        v5 = this.e;
        v6 = var26_15.x;
        v7 = var18_2.onGround() != false ? 0.0 : var26_15.y;
    
        v5.add(v6, v7, var26_15.z);
        this.f = var12_8;
        this.g = 0.99;
        this.h = var16_10;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] var1_1) {
        block85: {
            block93: {
                block92: {
                    block91: {
                        block90: {
                            block89: {
                                block88: {
                                    block87: {
                                        block86: {
                                            block84: {
                                                block82: {
                                                    block83: {
                                                        var5_2 = (Long)var1_1[0];
                                                        var4_3 = (Entity)var1_1[1];
                                                        var2_4 = (Double)var1_1[2];
                                                        var7_5 = (var5_2 = ClientComponent101.i ^ var5_2) ^ 34950391473466L;
                                                        var9_6 = ZkmStringPool.a("r", (long)-7691799609837138349L, (long)var5_2);
                                                        
                                                        v0 = var4_3 instanceof AbstractArrow;
                                                        if (var9_6 == null) break block82;
                                                        if (v0 == 0) break block83;
                                                        ** GOTO lbl16
                                                    
                                                    }
                                                    v0 = var4_3 instanceof Arrow;
                                                }
                                                
                                                v2 = var9_6;
lbl39:
                                                // 2 sources

                                                if (var5_2 < 0L) ** GOTO lbl70
                                                if (v2 == null) break block84;
                                                if (v0 != 0) {
                                                }
                                                ** GOTO lbl63
                                            
                                                var10_7 = (Arrow)var4_3;
                                                
                                                v7 = new Object[6];
                                                v7[5] = var2_4;
                                                v7[4] = 0.6;
                                                v7[3] = 0.05000000074505806;
                                                v7[2] = var10_7.getDeltaMovement().length();
                                                v7[1] = var7_5;
                                                v7[0] = var4_3;
                                                this.d(v7);
                                                if (var5_2 < 0L || var9_6 != null) break block85;
lbl63:
                                                // 2 sources

                                                v0 = var4_3 instanceof ThrownEnderpearl;
                                            
                                            }
                                            
                                            v2 = var9_6;
lbl70:
                                            // 2 sources

                                            if (var5_2 < 0L) ** GOTO lbl84
                                            if (v2 == null) break block86;
                                            if (v0 != 0) ** GOTO lbl105
                                            ** GOTO lbl77
                                        
                                        }
                                        
                                        v2 = var9_6;
lbl84:
                                        // 2 sources

                                        if (var5_2 < 0L) ** GOTO lbl98
                                        if (v2 == null) break block87;
                                        if (v0 != 0) ** GOTO lbl105
                                        ** GOTO lbl91
                                    
                                    }
                                    
                                    v2 = var9_6;
lbl98:
                                    // 2 sources

                                    if (var5_2 <= 0L) ** GOTO lbl131
                                    if (v2 == null) break block88;
                                    if (v0 == 0) ** GOTO lbl124
                                    ** GOTO lbl105
                                
                                }
                                
                                v2 = var9_6;
lbl131:
                                // 2 sources

                                if (var5_2 < 0L) ** GOTO lbl164
                                if (v2 == null) break block89;
                                if (v0 == 0) ** GOTO lbl157
                                ** GOTO lbl138
                            
                            }
                            
                            v2 = var9_6;
lbl164:
                            // 2 sources

                            if (var5_2 <= 0L) ** GOTO lbl197
                            if (v2 == null) break block90;
                            if (v0 == 0) ** GOTO lbl190
                            ** GOTO lbl171
                        
                        }
                        
                        v2 = var9_6;
lbl197:
                        // 2 sources

                        if (var5_2 < 0L) ** GOTO lbl230
                        if (v2 == null) break block91;
                        if (v0 == 0) ** GOTO lbl223
                        ** GOTO lbl204
                    
                    }
                    
                    v2 = var9_6;
lbl230:
                    // 2 sources

                    if (var5_2 <= 0L) ** GOTO lbl244
                    if (v2 == null) break block92;
                    if (v0 != 0) ** GOTO lbl270
                    ** GOTO lbl237
                
                }
                
                v2 = var9_6;
lbl244:
                // 2 sources

                if (var5_2 < 0L) ** GOTO lbl258
                if (v2 == null) break block93;
                if (v0 != 0) ** GOTO lbl270
                ** GOTO lbl251
            
            }
            
            v2 = var9_6;
lbl258:
            // 2 sources

            if (v2 == null) return (boolean)v0;
            if (v0 == 0) return (boolean)0;
            ** GOTO lbl270
        
        }
        
        v37 = var4_3.isNoGravity();
        if (var9_6 == null) return v37;
        if (v37 == false) return true;
        ** GOTO lbl294
    
    }

    public void d(Object[] objectArray) {
        double d;
        double d2;
        Vector3d vector3d;
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        l = i ^ l;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d6;
        objectArray2[1] = entity;
        objectArray2[0] = this.d;
        EntityHelper12.b(objectArray2);
        this.e.set(entity.getDeltaMovement().x, entity.getDeltaMovement().y, entity.getDeltaMovement().z).normalize().mul(d3);
        Vec3 vec3 = entity.getDeltaMovement();
        
        vector3d = this.e;
        d2 = vec3.x;
        d = entity.onGround() ? 0.0 : vec3.y;
    
        vector3d.add(d2, d, vec3.z);
        this.f = d4;
        this.g = 0.99;
        this.h = d5;
    }

    public void e(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        l = i ^ l;
        double d2 = Mth.lerp((double)d, (double)entity.yRotO, (double)entity.getYRot());
        double d3 = Mth.lerp((double)d, (double)entity.xRotO, (double)entity.getXRot());
        double d4 = Math.cos(-d2 * 0.01745329238474369 - 3.1415927410125732);
        double d5 = Math.sin(-d2 * 0.01745329238474369 - 3.1415927410125732);
        CallSite callSite = ZkmStringPool.a("r", (long)7091880524001425785L, (long)l);
        double d6 = -Math.cos(-d3 * 0.01745329238474369);
        double d7 = Math.sin(-d3 * 0.01745329238474369);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d;
        objectArray2[1] = entity;
        objectArray2[0] = this.d;
        EntityHelper12.b(objectArray2).sub(d5 * 0.3, 0.0, d4 * 0.3).add(0.0, (double)entity.getEyeHeight(entity.getPose()), 0.0);
        this.e.set(-d5, Mth.clamp((double)(-(d7 / d6)), (double)-5.0, (double)5.0), -d4);
        double d8 = this.e.length();
        
        this.e.mul(0.6 / d8 + 0.5, 0.6 / d8 + 0.5, 0.6 / d8 + 0.5);
        this.f = 0.03;
        this.g = 0.92;
        this.h = 0.0;
        if (ZkmStringPool.a("r", (long)6949844899889517254L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"OyktRb", (long)6940125627566382059L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public HitResult a(Object[] objectArray) {
        long l;
        long l2;
        block22: {
            block23: {
                int n;
                CallSite callSite;
                block20: {
                    block21: {
                        double d;
                        Vector3d vector3d;
                        block24: {
                            ClientComponent101 clientComponent101;
                            block18: {
                                block19: {
                                    l2 = (Long)objectArray[0];
                                    long l3 = l2 = i ^ l2;
                                    long l4 = l3 ^ 0x393FE2FE2A6EL;
                                    l = l3 ^ 0x5DC5D07FA1F9L;
                                    CallSite callSite2 = ZkmStringPool.a("r", (long)-4039993871434638083L, (long)l2);
                                    ((IVec3d)c).set(this.d);
                                    callSite = callSite2;
                                    
                                    this.d.add((Vector3dc)this.e);
                                    vector3d = this.e;
                                    clientComponent101 = this;
                                    if (callSite == null) break block18;
                                
                                    {
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l4;
                                        if (!clientComponent101.d(objectArray2)) break block19;
                                    }
                                    d = this.h;
                                    break block24;
                                }
                                clientComponent101 = this;
                            }
                            d = clientComponent101.g;
                        }
                        
                        vector3d.mul(d);
                        this.e.sub(0.0, this.f, 0.0);
                        double d2 = this.d.y - (double)ClientComponent101.l.level.getMinY();
                        n = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                        if (callSite == null) break block20;
                    
                        {
                            if (n >= 0) break block21;
                            return VectorHelper16.a;
                        }
                    }
                    n = (int)(this.d.x / 16.0);
                }
                double d = n;
                int n2 = (int)(this.d.z / 16.0);
                
                if (callSite == null) break block22;
            
                {
                    if (ClientComponent101.l.level.getChunkSource().hasChunk((int)d, n2)) break block23;
                    return VectorHelper16.a;
                }
            }
            ((IVec3d)b).set(this.d);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        HitResult hitResult = this.b(objectArray3);
        
        if (hitResult.getType() == HitResult.Type.MISS) {
            return null;
        }
    
        HitResult hitResult2 = hitResult;
        return hitResult2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        double d;
        block12: {
            FluidState fluidState;
            CallSite callSite;
            long l;
            block11: {
                FlowingFluid flowingFluid;
                Fluid fluid;
                block10: {
                    l = (Long)objectArray[0];
                    l = i ^ l;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)1757817712933258103L, (long)l);
                    a.set(this.d.x, this.d.y, this.d.z);
                    callSite = callSite2;
                    fluidState = ClientComponent101.l.level.getFluidState((BlockPos)a);
                    
                    fluid = fluidState.getType();
                    flowingFluid = Fluids.WATER;
                    if (callSite == null) break block10;
                
                    {
                        if (fluid == flowingFluid) break block11;
                    }
                    fluid = fluidState.getType();
                    flowingFluid = Fluids.FLOWING_WATER;
                }
                
                if (fluid != flowingFluid) {
                    return false;
                }
            
            }
            
            double d2 = this.d.y - (double)((int)this.d.y) - (double)fluidState.getOwnHeight();
            d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
            if (callSite == null) return (boolean)d;
            if (d > 0) break block12;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private HitResult b(Object[] objectArray) {
        EntityHitResult entityHitResult;
        block11: {
            BlockHitResult blockHitResult;
            block12: {
                CallSite callSite;
                Vec3 vec3;
                long l;
                block10: {
                    BlockHitResult blockHitResult2;
                    block9: {
                        ClipContext.Fluid fluid;
                        ClipContext.Block block;
                        Vec3 vec32;
                        Vec3 vec33;
                        ClipContext clipContext;
                        ClipContext clipContext2;
                        ClientLevel clientLevel;
                        l = (Long)objectArray[0];
                        l = i ^ l;
                        vec3 = c;
                        callSite = ZkmStringPool.a("r", (long)-7786054016948549408L, (long)l);
                        
                        ClipContext clipContext3;
                        clientLevel = ClientComponent101.l.level;
                        clipContext2 = clipContext3;
                        clipContext = clipContext3;
                        vec33 = vec3;
                        vec32 = b;
                        block = ClipContext.Block.COLLIDER;
                        fluid = this.h == 0.0 ? ClipContext.Fluid.ANY : ClipContext.Fluid.NONE;
                    
                        clipContext2(vec33, vec32, block, fluid, (Entity)ClientComponent101.l.player);
                        blockHitResult = clientLevel.clip(clipContext);
                        
                        blockHitResult2 = blockHitResult;
                        if (callSite == null) break block9;
                    
                        {
                            if (blockHitResult2.getType() == HitResult.Type.MISS) break block10;
                        }
                        blockHitResult2 = blockHitResult;
                    }
                    vec3 = blockHitResult2.getLocation();
                }
                EntityHitResult entityHitResult2 = ProjectileUtil.getEntityHitResult((Level)ClientComponent101.l.level, (Entity)ClientComponent101.l.player, (Vec3)vec3, (Vec3)b, (AABB)new AABB(this.d.x, this.d.y, this.d.z, this.d.x, this.d.y, this.d.z).expandTowards(ClientComponent101.l.player.getDeltaMovement()).inflate(1.0), entity -> {
                    boolean bl;
                    CallSite callSite;
                    long l;
                    block13: {
                        block12: {
                            l = i ^ 0x25066E1329BEL;
                            callSite = ZkmStringPool.a("r", (long)-2630285771493408659L, (long)l);
                            
                            bl = entity.isSpectator();
                            if (callSite == null) break block12;
                        
                            {
                                if (bl) return false;
                            }
                            bl = entity.isAlive();
                        }
                        
                        if (callSite == null) break block13;
                    
                        {
                            if (!bl) return false;
                        }
                        bl = entity.isPickable();
                    }
                    
                    if (callSite == null) return bl;
                    if (!bl) return false;
                    return true;
                
                }, (float)0.0f);
                
                entityHitResult = entityHitResult2;
                if (callSite == null) break block11;
                if (entityHitResult == null) break block12;
            
                blockHitResult = entityHitResult2;
            }
            entityHitResult = blockHitResult;
        }
        return entityHitResult;
    }

    static {
        i = 55116977337828L;
        a = new BlockPos.MutableBlockPos();
        b = new Vec3(0.0, 0.0, 0.0);
        c = new Vec3(0.0, 0.0, 0.0);
    }
}

