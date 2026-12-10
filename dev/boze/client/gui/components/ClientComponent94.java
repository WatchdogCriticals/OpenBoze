/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Plane
 *  net.minecraft.core.Position
 *  net.minecraft.core.Vec3i
 *  net.minecraft.util.Mth
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.Projectile
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.AnvilBlock
 *  net.minecraft.world.level.block.BaseEntityBlock
 *  net.minecraft.world.level.block.BasePressurePlateBlock
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.ButtonBlock
 *  net.minecraft.world.level.block.CakeBlock
 *  net.minecraft.world.level.block.ComposterBlock
 *  net.minecraft.world.level.block.CraftingTableBlock
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.EnderChestBlock
 *  net.minecraft.world.level.block.FenceGateBlock
 *  net.minecraft.world.level.block.FlowerPotBlock
 *  net.minecraft.world.level.block.LeverBlock
 *  net.minecraft.world.level.block.NoteBlock
 *  net.minecraft.world.level.block.RepeaterBlock
 *  net.minecraft.world.level.block.RespawnAnchorBlock
 *  net.minecraft.world.level.block.TrapDoorBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.api.utility.WorldHelper;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeyInputMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.BlockHitResultAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.systems.modules.combat.Reach;
import dev.boze.client.systems.modules.movement.AutoWalk;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent94
implements MinecraftAccessor {
    private static final double a;
    private static String b;
    private static final long c;
    private static final Map f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static HitResult a(Object[] var0) {
        block32: {
            block31: {
                var5_1 = (Double)var0[0];
                var2_2 = (ClientComponent11)var0[1];
                var3_3 = (Long)var0[2];
                var1_4 = (Boolean)var0[3];
                v0 = var3_3 = ClientComponent94.c ^ var3_3;
                var7_5 = v0 ^ 101176492534574L;
                var9_6 = v0 ^ 127430636474436L;
                var12_7 = ClientComponent94.l.getCameraEntity();
                var11_8 = ZkmStringPool.a("r", (long)-4693838941022069893L, (long)var3_3);
                
                if (var12_7 == null) {
                    return null;
                }
            
                
                if (ClientComponent94.l.level == null) {
                    return null;
                }
            
                v3 = new Object[1];
                v3[0] = var7_5;
                var13_9 = ZkmStringPool.a("r", (Object)v3, (long)-4686566758489469259L, (long)var3_3);
                
                v4 = var1_4 != false ? null : var12_7.pick(var5_1, 1.0f, false);
            
                var15_10 = v4;
                var16_11 = var12_7.getEyePosition(1.0f);
                var17_12 = false;
                var19_13 /* !! */  = var13_9;
                
                if (!(var19_13 /* !! */  > 3.0)) break block31;
            
                var17_12 = true;
            }
            var13_9 = var19_13 /* !! */ ;
            var19_13 /* !! */  *= var19_13 /* !! */ ;
            
            if (var15_10 == null) break block32;
        
            var19_13 /* !! */  = (reference)var15_10.getLocation().distanceToSqr(var16_11);
        }
        var21_14 = var2_2.a(new Object[0]);
        var22_15 = var16_11.add(var21_14.x * var13_9, var21_14.y * var13_9, var21_14.z * var13_9);
        var23_16 = 1.0f;
        var24_17 = var12_7.getBoundingBox().expandTowards(var21_14.scale((double)var13_9)).inflate(1.0, 1.0, 1.0);
        var25_18 = ProjectileUtil.getEntityHitResult((Entity)var12_7, (Vec3)var16_11, (Vec3)var22_15, (AABB)var24_17, (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$getTargetedEntity$0(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Z)(), (double)var19_13 /* !! */ );
        
        if (var25_18 == null) return var15_10;
    
        var26_19 = var25_18.getLocation();
        if (ZkmStringPool.a("\u00fd", (Object)Reach.x, (Object)new Object[0], (long)-4838314005678680761L, (long)var3_3) != false) {
            v9 = new Object[1];
            v9[0] = var9_6;
            var27_20 = Math.pow(var16_11.distanceTo(var26_19) / ZkmStringPool.a("r", (Object)v9, (long)-4884279778921534823L, (long)var3_3) * 3.0, 2.0);
        } else {
            var27_20 = var16_11.distanceToSqr(var26_19);
        }
        
        v10 = var17_12;
    
        {
            if (!v10 || !(var27_20 > 9.0)) ** GOTO lbl85
        }
        var15_10 = BlockHitResult.miss((Vec3)var26_19, (Direction)Direction.getApproximateNearest((double)var21_14.x, (double)var21_14.y, (double)var21_14.z), (BlockPos)BlockPos.containing((Position)var26_19));
        
        return var15_10;
lbl85:
        // 1 sources

        v14 = var27_20 == var19_13 /* !! */  ? 0 : (var27_20 < var19_13 /* !! */  ? -1 : 1);
    
        
        if (v14 < 0) return var25_18;
    
        {
            if (ClientComponent94.l.hitResult != null) return var15_10;
        }
        return var25_18;
    }

    public static void a(Object[] objectArray) {
        double d = (double)Mth.floor((double)ClientComponent94.l.player.getX()) + 0.5;
        double d2 = (double)Mth.floor((double)ClientComponent94.l.player.getZ()) + 0.5;
        ClientComponent94.l.player.absSnapTo(d, ClientComponent94.l.player.getY(), d2);
        ((IClientPlayerEntity)ClientComponent94.l.player).sendMovementPackets(ClientComponent94.l.player.getX(), ClientComponent94.l.player.getY(), ClientComponent94.l.player.getZ(), ClientComponent94.l.player.onGround());
    }

    public static boolean a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x5465081DC93AL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ClientComponent94.l.player;
        objectArray2[1] = bl;
        objectArray2[0] = l2;
        return ClientComponent94.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] var0) {
        var1_1 = (Long)var0[0];
        var4_2 = (Boolean)var0[1];
        var3_3 = (Entity)var0[2];
        var5_4 = (var1_1 = ClientComponent94.c ^ var1_1) ^ 113883495581049L;
        var7_5 = ZkmStringPool.a("r", (long)1006598128409536607L, (long)var1_1);
        
        v0 = new Object[1];
        v0[0] = var5_4;
        v1 = ClientComponent80.a(v0);
        if (var7_5 == null) return v1;
    
        {
            if (v1 == false) return false;
            ** if (var3_3 != null) goto lbl26
        }
lbl25:
        // 1 sources

        return false;
lbl26:
        // 1 sources

        var8_6 = var3_3.blockPosition();
        return WorldHelper.isHole(var8_6, var4_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] var0) {
        block49: {
            block47: {
                var4_1 = (Boolean)var0[0];
                var1_2 = (Entity)var0[1];
                var2_3 = (Long)var0[2];
                v0 = var2_3 = ClientComponent94.c ^ var2_3;
                var5_4 = v0 ^ 50360856196374L;
                var7_5 = v0 ^ 73150700287961L;
                var9_6 = ZkmStringPool.a("r", (long)9049822872017639472L, (long)var2_3);
                
                v1 = new Object[1];
                v1[0] = var5_4;
                v2 = ClientComponent80.a(v1);
            
                {
                    if (v2 == false) return false;
                    ** if (var1_2 != null) goto lbl27
                }
lbl26:
                // 1 sources

                return false;
lbl27:
                // 1 sources

                var10_7 = var1_2.blockPosition();
                var11_8 = new BlockPos.MutableBlockPos();
                
                var11_8.set((Vec3i)var10_7).move(Direction.DOWN);
                v6 = new Object[2];
                v6[1] = var11_8;
                v6[0] = var7_5;
                v7 = ClientComponent129.e(v6);
            
                {
                    if (v7) break block47;
                    return false;
                }
            }
            var12_9 = 0;
            var13_10 = null;
            for (Object var15_12 : Direction.Plane.HORIZONTAL) {
                
                
                var11_8.set((Vec3i)var10_7).move((Direction)var15_12);
                v10 = new Object[2];
                v10[1] = var11_8;
                v10[0] = var7_5;
                v11 = ClientComponent129.e(v10);
            
                if (v11) continue;
            
                ++var12_9;
                var13_10 = var15_12;
                
                
                if (var12_9 <= 1) continue;
                return false;
            
            
            }
            
            
            if (var12_9 == 0) {
                return true;
            }
        
        
            
            
            if (var4_1 == false) return false;
        
        
            {
                if (var13_10 != null) break block49;
            }
            return false;
        }
        var14_11 = var10_7.relative(var13_10);
        
        var11_8.set((Vec3i)var14_11).move(Direction.DOWN);
        v21 = new Object[2];
        v21[1] = var11_8;
        v21[0] = var7_5;
        if (!ClientComponent129.e(v21)) {
            return false;
        }
    
        var15_12 = Direction.Plane.HORIZONTAL.iterator();
        while (var15_12.hasNext() != false) {
            var16_13 = (Direction)var15_12.next();
            
            
            if (var16_13 == var13_10.getOpposite()) {
                continue;
            }
        
        
            var11_8.set((Vec3i)var14_11).move(var16_13);
            v25 = new Object[2];
            v25[1] = var11_8;
            v25[0] = var7_5;
            if (!ClientComponent129.e(v25)) return false;
        }
        return true;
        catch (MatchException v26) {
            throw ZkmStringPool.a("r", (Object)v26, (long)8997744684915825413L, (long)var2_3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] var0) {
        block22: {
            var1_1 = (Entity)var0[0];
            var2_2 = (Long)var0[1];
            var4_3 = (var2_2 = ClientComponent94.c ^ var2_2) ^ 96487531169886L;
            var6_4 = ZkmStringPool.a("r", (long)-9160576759049624200L, (long)var2_2);
            
            v0 = new Object[1];
            v0[0] = var4_3;
            v1 = ClientComponent80.a(v0);
            if (var6_4 == null) return v1;
        
            {
                if (v1 == false) return false;
                ** if (var1_1 != null) goto lbl25
            }
lbl24:
            // 1 sources

            return false;
lbl25:
            // 1 sources

            var7_5 = BlockPos.containing((double)var1_1.getX(), (double)var1_1.getY(), (double)var1_1.getZ());
            var8_6 = ClientComponent94.l.level.getBlockState(var7_5);
            
            v5 = var8_6;
        
            {
                if (!v5.isCollisionShapeFullBlock((BlockGetter)ClientComponent94.l.level, var7_5)) break block22;
                return true;
            }
        }
        var9_7 = var8_6.getBlock();
        
        v8 = var9_7 instanceof EnderChestBlock;
    
        {
            if (v8 != false) return true;
            if (var9_7 instanceof AnvilBlock == false) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List a(Object[] var0) {
        block30: {
            block29: {
                block28: {
                    block27: {
                        block26: {
                            var3_1 = (Vec3)var0[0];
                            var1_2 = (Long)var0[1];
                            v0 = var1_2 = ClientComponent94.c ^ var1_2;
                            var4_3 = v0 ^ 76624264800622L;
                            var6_4 = v0 ^ 27420893656668L;
                            var9_5 = BlockPos.containing((Position)var3_1);
                            var10_6 = new ArrayList<BlockPos>();
                            var11_7 = Math.abs(var3_1.x()) - Math.floor(Math.abs(var3_1.x()));
                            var13_8 = Math.abs(var3_1.z()) - Math.floor(Math.abs(var3_1.z()));
                            var8_9 = ZkmStringPool.a("r", (long)6505864931207626734L, (long)var1_2);
                            v1 = new Object[3];
                            v1[2] = false;
                            v1[1] = var4_3;
                            v1[0] = var11_7;
                            var15_10 = ClientComponent94.a(v1);
                            v2 = new Object[3];
                            v2[2] = true;
                            v2[1] = var4_3;
                            v2[0] = var11_7;
                            var16_11 = ClientComponent94.a(v2);
                            v3 = new Object[3];
                            v3[2] = false;
                            v3[1] = var4_3;
                            v3[0] = var13_8;
                            var17_12 = ClientComponent94.a(v3);
                            v4 = new Object[3];
                            v4[2] = true;
                            v4[1] = var4_3;
                            v4[0] = var13_8;
                            var18_13 = ClientComponent94.a(v4);
                            for (var19_14 = 1; var19_14 < var15_10 + 1; ++var19_14) {
                                
                                v5 = new Object[5];
                                v5[4] = (double)(1 + var17_12);
                                v5[3] = 0.0;
                                v5[2] = (double)var19_14;
                                v5[1] = var6_4;
                                v5[0] = var9_5;
                                var10_6.add(ClientComponent94.a(v5));
                                v6 = new Object[5];
                                v6[4] = (double)(-(1 + var18_13));
                                v6[3] = 0.0;
                                v6[2] = (double)var19_14;
                                v6[1] = var6_4;
                                v6[0] = var9_5;
                                var10_6.add(ClientComponent94.a(v6));
                                if (var1_2 > 0L && var8_9 != null) {
                                    continue;
                                }
                                break block26;
                            
                            }
                            var19_14 = 0;
                        }
                        while (true) {
                            
                            v8 = var19_14;
                            if (var1_2 < 0L) break block27;
                            if (v8 > var16_11) break;
                        
                            {
                                v11 = new Object[5];
                                v11[4] = (double)(1 + var17_12);
                                v11[3] = 0.0;
                                v11[2] = (double)(-var19_14);
                                v11[1] = var6_4;
                                v11[0] = var9_5;
                                var10_6.add(ClientComponent94.a(v11));
                                v12 = new Object[5];
                                v12[4] = (double)(-(1 + var18_13));
                                v12[3] = 0.0;
                                v12[2] = (double)(-var19_14);
                                v12[1] = var6_4;
                                v12[0] = var9_5;
                                var10_6.add(ClientComponent94.a(v12));
                                ++var19_14;
                                if (var1_2 >= 0L && var8_9 != null) {
                                    continue;
                                }
                                break block28;
                            }
                            break;
                        }
                        v8 = 1;
                    }
                    var19_14 = v8;
                }
                while (true) {
                    
                    v13 = var19_14;
                    if (var1_2 < 0L) break block29;
                    if (v13 >= var17_12 + 1) break;
                
                    {
                        v16 = new Object[5];
                        v16[4] = (double)var19_14;
                        v16[3] = 0.0;
                        v16[2] = (double)(1 + var15_10);
                        v16[1] = var6_4;
                        v16[0] = var9_5;
                        var10_6.add(ClientComponent94.a(v16));
                        v17 = new Object[5];
                        v17[4] = (double)var19_14;
                        v17[3] = 0.0;
                        v17[2] = (double)(-(1 + var16_11));
                        v17[1] = var6_4;
                        v17[0] = var9_5;
                        var10_6.add(ClientComponent94.a(v17));
                        ++var19_14;
                        if (var1_2 > 0L && var8_9 != null) {
                            continue;
                        }
                        break block30;
                    }
                    break;
                }
                v13 = 0;
            }
            var19_14 = v13;
        }
        while (true) {
            
            v18 = var19_14;
            if (var1_2 > 0L) {
                if (v18 > var18_13) break;
            }
            ** GOTO lbl187
        
            {
                v21 = new Object[5];
                v21[4] = (double)(-var19_14);
                v21[3] = 0.0;
                v21[2] = (double)(1 + var15_10);
                v21[1] = var6_4;
                v21[0] = var9_5;
                v18 = (int)var10_6.add(ClientComponent94.a(v21));
lbl187:
                // 2 sources

                v22 = var10_6;
                if (var8_9 == null) return v22;
            }
            v23 = new Object[5];
            v23[4] = (double)(-var19_14);
            v23[3] = 0.0;
            v23[2] = (double)(-(1 + var16_11));
            v23[1] = var6_4;
            v23[0] = var9_5;
            v22.add(ClientComponent94.a(v23));
            ++var19_14;
        }
        v22 = var10_6;
        return v22;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block10: {
            double d;
            block11: {
                d = (Double)objectArray[0];
                l = (Long)objectArray[1];
                int n2 = ((Boolean)objectArray[2]).booleanValue();
                l = c ^ l;
                callSite = ZkmStringPool.a("r", (long)5827151417059194233L, (long)l);
                
                n = n2;
                if (callSite == null) break block10;
            
                {
                    if (n == 0) break block11;
                    double d2 = d - 0.3;
                    if ((d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1)) > 0) return 0;
                }
                return 1;
            }
            double d3 = d - 0.7;
            n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        }
        
        if (callSite == null) return n;
        if (n < 0) return 0;
        return 1;
    
    }

    public static BlockPos a(Object[] objectArray) {
        int n;
        double d;
        double d2;
        double d3;
        BlockPos blockPos;
        block9: {
            long l;
            block10: {
                CallSite callSite;
                block7: {
                    block8: {
                        blockPos = (BlockPos)objectArray[0];
                        l = (Long)objectArray[1];
                        d3 = (Double)objectArray[2];
                        d2 = (Double)objectArray[3];
                        d = (Double)objectArray[4];
                        l = c ^ l;
                        callSite = ZkmStringPool.a("r", (long)-3464272968080709045L, (long)l);
                        
                        n = blockPos.getX();
                        if (callSite == null) break block7;
                        if (n >= 0) break block8;
                    
                        d3 = -d3;
                    }
                    n = blockPos.getY();
                }
                
                if (callSite == null) break block9;
                if (n >= 0) break block10;
            
                d2 = -d2;
            }
            
            n = blockPos.getZ();
        
        }
        if (n < 0) {
            d = -d;
        }
        return blockPos.offset((Vec3i)BlockPos.containing((double)d3, (double)d2, (double)d));
    }

    public static boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x5DA237DC99E0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ClientComponent94.l.level.getBlockState(blockPos).getBlock();
        objectArray2[0] = l2;
        return ClientComponent94.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean f(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        Block block = (Block)objectArray[1];
        l = c ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)5591052475698260016L, (long)l);
        
        bl = block instanceof EnderChestBlock;
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (block instanceof RespawnAnchorBlock) return true;
        }
        if (block instanceof BedBlock) return true;
        if (block instanceof AnvilBlock) return true;
        if (block instanceof ButtonBlock) return true;
        if (block instanceof BasePressurePlateBlock) return true;
        if (block instanceof BaseEntityBlock) return true;
        if (block instanceof CraftingTableBlock) return true;
        if (block instanceof DoorBlock) return true;
        if (block instanceof FenceGateBlock) return true;
        if (block instanceof NoteBlock) return true;
        if (block instanceof TrapDoorBlock) return true;
        if (block instanceof LeverBlock) return true;
        if (block instanceof RepeaterBlock) return true;
        if (block instanceof CakeBlock) return true;
        if (block instanceof ComposterBlock) return true;
        if (!(block instanceof FlowerPotBlock)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Object[] var0) {
        block53: {
            block51: {
                block52: {
                    block50: {
                        block49: {
                            var1_1 = (Long)var0[0];
                            v0 = var1_1 = ClientComponent94.c ^ var1_1;
                            var3_2 = v0 ^ 23415546383632L;
                            var5_3 = v0 ^ 44052702812502L;
                            var7_4 = ZkmStringPool.a("r", (long)960242953195251956L, (long)var1_1);
                            
                            v1 = ClientComponent94.l.player.isHandsBusy();
                            if (var7_4 == null) break block49;
                        
                            {
                                if (v1 != false) return "player is busy using an item or mining";
                            }
                            v1 = ClientComponent94.l.player.isUsingItem();
                        }
                        
                        if (var7_4 == null) break block50;
                    
                        {
                            if (v1 != false) return "player is busy using an item or mining";
                            v1 = ClientComponent94.l.gameMode.isDestroying();
                        }
                    }
                    
                    if (v1) {
                        return "player is busy using an item or mining";
                    }
                
                    var8_5 = ClientComponent94.l.hitResult;
                    
                    v8 = var8_5 instanceof EntityHitResult;
                    if (var7_4 == null) break block51;
                    if (!v8) break block52;
                
                    var9_6 = (EntityHitResult)var8_5;
                    
                    v10 = var9_6.getEntity() instanceof Player;
                
                    {
                        if (v10) break block52;
                        ** if (var9_6.getEntity() instanceof Projectile) goto lbl79
                    }
lbl-1000:
                    // 1 sources

                    {
                        v17 = ClientComponent94.l.player.isWithinEntityInteractionRange(var9_6.getEntity(), 0.0);
                        if (v17) {
                            v18 = new Object[2];
                            v18[1] = var5_3;
                            v18[0] = var8_5;
                            return "crosshair on " + ClientComponent94.b(v18);
                        }
                    }
                }
                
                v8 = var8_5 instanceof BlockHitResult;
            
            }
            if (v8 == false) return null;
            var9_6 = (BlockHitResult)var8_5;
            
            if (var8_5.getType() != HitResult.Type.BLOCK) return null;
        
            {
                v23 = ClientComponent94.l.player.isSecondaryUseActive();
                if (var7_4 == null) break block53;
                if (v23 != false) return null;
            }
            v24 = new Object[3];
            v24[2] = var3_2;
            v24[1] = var9_6;
            v24[0] = ClientComponent94.l.level.getBlockState(var9_6.getBlockPos());
            v23 = ClientComponent94.g(v24);
        }
        
        if (v23 == false) return null;
        v25 = new Object[2];
        v25[1] = var5_3;
        v25[0] = var8_5;
        return "crosshair on " + ClientComponent94.b(v25);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean g(Object[] objectArray) {
        BlockState blockState;
        CallSite callSite;
        long l;
        long l2;
        block7: {
            BlockState blockState2 = (BlockState)objectArray[0];
            BlockHitResult blockHitResult = (BlockHitResult)objectArray[1];
            l2 = (Long)objectArray[2];
            l = (l2 = c ^ l2) ^ 0xA319E854DD4L;
            callSite = ZkmStringPool.a("r", (long)-6648881077773941219L, (long)l2);
            
            blockState = blockState2;
            if (callSite == null) break block7;
        
            {
                if (blockState.getMenuProvider((Level)ClientComponent94.l.level, blockHitResult.getBlockPos()) != null) return true;
            }
            blockState = blockState2;
        }
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockState.getBlock();
        objectArray2[0] = l;
        boolean bl = ClientComponent94.f(objectArray2);
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Exception decompiling
     */
    public static String b(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean h(Object[] objectArray) {
        Entity entity;
        Entity entity2;
        block5: {
            long l = (Long)objectArray[0];
            entity2 = (Entity)objectArray[1];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-8454304618393374965L, (long)l);
            
            entity = entity2;
            if (callSite == null) return entity.position().equals((Object)new Vec3(entity2.xo, entity2.yo, entity2.zo));
        
            if (entity != null) break block5;
            return true;
        }
        entity = entity2;
        return entity.position().equals((Object)new Vec3(entity2.xo, entity2.yo, entity2.zo));
    }

    public static boolean i(Object[] objectArray) {
        return ClientComponent94.l.player.position().equals((Object)new Vec3(ClientComponent94.l.player.xo, ClientComponent94.l.player.yo, ClientComponent94.l.player.zo));
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean j(Object[] var0) {
        block31: {
            block32: {
                block29: {
                    block30: {
                        block27: {
                            block28: {
                                block25: {
                                    block26: {
                                        var1_1 = (Long)var0[0];
                                        var1_1 = ClientComponent94.c ^ var1_1;
                                        var3_2 = ZkmStringPool.a("r", (long)3140553883690683954L, (long)var1_1);
                                        
                                        v0 = ClientComponent94.l.options.keyJump.isDown();
                                        if (var3_2 == null) break block25;
                                    
                                        if (!v0) break block26;
                                        return false;
                                    }
                                    v0 = ClientComponent94.l.options.keyUp.isDown();
                                }
                                
                                v3 = var3_2;
                                if (var1_1 < 0L) ** GOTO lbl36
                                if (v3 == null) break block27;
                            
                                if (!v0) break block28;
                                return false;
                            }
                            v0 = ClientComponent94.l.options.keyDown.isDown();
                        }
                        
                        v3 = var3_2;
lbl36:
                        // 2 sources

                        if (var1_1 <= 0L) ** GOTO lbl51
                        if (v3 == null) break block29;
                    
                        if (!v0) break block30;
                        return false;
                    }
                    v0 = ClientComponent94.l.options.keyLeft.isDown();
                }
                
                v3 = var3_2;
lbl51:
                // 2 sources

                if (var1_1 <= 0L) ** GOTO lbl66
                if (v3 == null) break block31;
            
                if (!v0) break block32;
                return false;
            }
            v0 = ClientComponent94.l.options.keyRight.isDown();
        }
        
        v3 = var3_2;
lbl66:
        // 2 sources

        if (v3 == null) return v0;
    
        if (v0 == false) return true;
        return false;
    }

    public static boolean k(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5158766336908075569L, (long)l);
                
                bl = ClientComponent94.i(new Object[0]);
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean l(Object[] objectArray) {
        AABB aABB;
        Block block;
        long l;
        block17: {
            AABB aABB2;
            block16: {
                l = (Long)objectArray[0];
                block = (Block)objectArray[1];
                long l2 = (l = c ^ l) ^ 0x20AF67F7C02EL;
                CallSite callSite = ZkmStringPool.a("r", (long)625825074176814344L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                if (ClientComponent80.a(objectArray2)) break block16;
                return false;
            
            }
            aABB = ClientComponent94.l.player.getBoundingBox();
            
            aABB2 = aABB;
        
            if (aABB2 != null) break block17;
            return false;
        }
        BlockPos blockPos = BlockPos.containing((double)(aABB.minX + 0.001), (double)(aABB.minY + 0.001), (double)(aABB.minZ + 0.001));
        BlockPos blockPos2 = BlockPos.containing((double)(aABB.maxX - 0.001), (double)(aABB.maxY - 0.001), (double)(aABB.maxZ - 0.001));
        
        if (!ClientComponent94.l.level.hasChunksAt(blockPos, blockPos2)) return false;
    
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i = blockPos.getX(); i <= blockPos2.getX(); ++i) {
            for (int j = blockPos.getY(); j <= blockPos2.getY(); ++j) {
                for (int k = blockPos.getZ(); k <= blockPos2.getZ(); ++k) {
                    mutableBlockPos.set(i, j, k);
                    BlockState blockState = ClientComponent94.l.level.getBlockState((BlockPos)mutableBlockPos);
                    
                    
                    if (blockState.getBlock() != block) continue;
                    return true;
                
                
                }
            }
        }
        return false;
    }

    public static boolean m(Object[] objectArray) {
        float f;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7562784987989216595L, (long)l);
                
                float f2 = ClientComponent94.l.player.input.getMoveVector().lengthSquared() - 0.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == null) break block2;
                if (f == false) break block3;
            
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        double d;
        block10: {
            int n;
            int n2;
            block9: {
                CallSite callSite;
                long l;
                block7: {
                    block8: {
                        l = (Long)objectArray[0];
                        l = c ^ l;
                        d = 0.2873;
                        callSite = ZkmStringPool.a("r", (long)7162834189616678592L, (long)l);
                        
                        n2 = ClientComponent94.l.player.hasEffect(MobEffects.SPEED);
                        if (callSite == null) break block7;
                        if (n2 == 0) break block8;
                    
                        n = ClientComponent94.l.player.getEffect(MobEffects.SPEED).getAmplifier();
                        d *= 1.0 + 0.2 * (double)(n + 1);
                    }
                    n2 = ClientComponent94.l.player.hasEffect(MobEffects.SLOWNESS);
                }
                
                if (callSite == null) break block9;
            
                {
                    if (n2 == 0) break block10;
                }
                n2 = ClientComponent94.l.player.getEffect(MobEffects.SLOWNESS).getAmplifier();
            }
            n = n2;
            d /= 1.0 + 0.2 * (double)(n + 1);
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean n(Object[] objectArray) {
        boolean bl;
        BlockHitResult blockHitResult;
        CallSite callSite;
        BlockHitResult blockHitResult2;
        long l;
        block10: {
            Vec3 vec3 = (Vec3)objectArray[0];
            l = (Long)objectArray[1];
            Vec3 vec32 = (Vec3)objectArray[2];
            l = c ^ l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = vec32;
            objectArray2[0] = vec3;
            blockHitResult2 = ClientComponent94.a(objectArray2);
            callSite = ZkmStringPool.a("r", (long)1273709720674923530L, (long)l);
            
            blockHitResult = blockHitResult2;
            if (callSite == null) break block10;
            if (blockHitResult == null) return true;
        
            blockHitResult = blockHitResult2;
        }
        
        bl = blockHitResult instanceof BlockHitResult;
        if (callSite == null) return bl;
    
        {
            if (!bl) return true;
            if (!((BlockHitResultAccessor)blockHitResult2).isMiss()) return false;
        }
        return true;
    }

    public static boolean o(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Class clazz = (Class)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x2BE1263F0E5DL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = (int)Math.floor(ClientComponent94.l.player.getLocalBoundsForPose((Pose)ClientComponent94.l.player.getPose()).minY);
        objectArray2[0] = clazz;
        return ClientComponent94.p(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean p(Object[] objectArray) {
        Class clazz = (Class)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        l = c ^ l;
        int n2 = Mth.floor((double)ClientComponent94.l.player.getLocalBoundsForPose((Pose)ClientComponent94.l.player.getPose()).minX);
        CallSite callSite = ZkmStringPool.a("r", (long)-4170785770295286855L, (long)l);
        while (n2 < Mth.ceil((double)ClientComponent94.l.player.getLocalBoundsForPose((Pose)ClientComponent94.l.player.getPose()).maxX)) {
            for (int i = Mth.floor((double)ClientComponent94.l.player.getLocalBoundsForPose((Pose)ClientComponent94.l.player.getPose()).minZ); i < Mth.ceil((double)ClientComponent94.l.player.getLocalBoundsForPose((Pose)ClientComponent94.l.player.getPose()).maxZ); ++i) {
                boolean bl;
                BlockState blockState = ClientComponent94.l.level.getBlockState(new BlockPos(n2, n, i));
                
                
                if (blockState == null) continue;
            
            
                {
                    bl = clazz.isInstance(blockState.getBlock());
                }
                if (!bl) continue;
                return true;
            }
            ++n2;
        }
        return false;
    }

    public static Vec3 a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x10397BDBF8A2L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = false;
        objectArray2[0] = d;
        return ClientComponent94.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 b(Object[] var0) {
        block62: {
            block64: {
                block67: {
                    block65: {
                        block66: {
                            block63: {
                                block61: {
                                    block60: {
                                        var4_1 = (Double)var0[0];
                                        var1_2 = (Boolean)var0[1];
                                        var2_3 = (Long)var0[2];
                                        var2_3 = ClientComponent94.c ^ var2_3;
                                        var11_4 = ClientComponent94.l.player.input.getMoveVector().y;
                                        var6_5 = ZkmStringPool.a("r", (long)-8563192431082017650L, (long)var2_3);
                                        
                                        if (!(var11_4 <= 0.0)) break block60;
                                        ** GOTO lbl14
                                    
                                        var11_4 = 1.0;
                                    }
                                    
                                    v4 = ZkmStringPool.a("\u00fd", (Object)AutoWalk.x, (Object)new Object[0], (long)-8417345851817942350L, (long)var2_3);
                                
                                    if (v4 != false) {
                                        
                                        
                                        if (AutoWalk.x.z.a() == KeyInputMode.Baritone) break block61;
                                    
                                        v7 = AutoWalk.x;
                                    
                                        
                                        v9 = v7.y.a() != false ? -1.0 : 1.0;
                                    
                                        var11_4 = v9;
                                    }
                                }
                                var13_6 = ClientComponent94.l.player.input.getMoveVector().x;
                                var15_7 = ClientComponent94.l.player.getYRot();
                                
                                if (var11_4 != 0.0) ** GOTO lbl72
                                ** GOTO lbl56
                            
                                var7_8 = 0.0;
                                var9_9 = 0.0;
                                
                                return new Vec3(var7_8, 0.0, var9_9);
lbl72:
                                // 2 sources

                                v15 = var11_4;
                                v16 = 0.0;
                                ** GOTO lbl78
                            
                                
                                if (v18 == false) break block62;
                                cfr_temp_2 = var13_6 - 0.0;
                                v20 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                ** GOTO lbl91
                            
                                v27 = -45;
                                break block66;
                            }
                            v27 = 45;
                        }
                        var15_7 = v23 + (float)v27;
                        
                        break block64;
lbl117:
                        // 1 sources

                        cfr_temp_4 = var13_6 - 0.0;
                        v28 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                    
                        
                        
                        if (v28 >= 0) break block64;
                    
                        v31 = var15_7;
                        cfr_temp_5 = var11_4 - 0.0;
                        v32 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                        ** GOTO lbl135
                    
                        v35 = 45;
                        break block67;
                    }
                    v35 = -45;
                }
                var15_7 = v31 + (float)v35;
            }
            var13_6 = 0.0;
            
            if (var11_4 > 0.0) {
            }
            ** GOTO lbl156
        
            var11_4 = 1.0;
            
            break block62;
lbl156:
            // 1 sources

            v37 = var11_4;
            v38 = 0.0;
            ** GOTO lbl162
        
            if (v40 < 0) {
                var11_4 = -1.0;
            }
        }
        var7_8 = var11_4 * var4_1 * Math.cos(Math.toRadians(var15_7 + 90.0f)) + var13_6 * var4_1 * Math.sin(Math.toRadians(var15_7 + 90.0f));
        var9_9 = var11_4 * var4_1 * Math.sin(Math.toRadians(var15_7 + 90.0f)) - var13_6 * var4_1 * Math.cos(Math.toRadians(var15_7 + 90.0f));
        return new Vec3(var7_8, 0.0, var9_9);
    }

    public static Vec3 c(Object[] objectArray) {
        Vec3 vec3;
        double d;
        double d2;
        long l;
        block23: {
            boolean bl;
            block22: {
                boolean bl2;
                CallSite callSite;
                block20: {
                    boolean bl3;
                    block21: {
                        Vec3 vec32;
                        double d3;
                        block18: {
                            block19: {
                                boolean bl4;
                                block16: {
                                    block17: {
                                        Vec3 vec33;
                                        block14: {
                                            block15: {
                                                l = (Long)objectArray[0];
                                                d3 = (Double)objectArray[1];
                                                l = c ^ l;
                                                float f = ClientComponent94.l.player.getYRot();
                                                callSite = ZkmStringPool.a("r", (long)-3869390093445320726L, (long)l);
                                                vec33 = Vec3.directionFromRotation((float)0.0f, (float)f);
                                                vec32 = Vec3.directionFromRotation((float)0.0f, (float)(f + 90.0f));
                                                d2 = 0.0;
                                                d = 0.0;
                                                bl3 = false;
                                                
                                                bl4 = ClientComponent94.l.player.input.keyPresses.forward();
                                                if (callSite == null) break block14;
                                                if (!bl4) break block15;
                                            
                                                d2 += vec33.x / 20.0 * d3;
                                                d += vec33.z / 20.0 * d3;
                                                bl3 = true;
                                            }
                                            bl4 = ClientComponent94.l.player.input.keyPresses.backward();
                                        }
                                        
                                        if (callSite == null) break block16;
                                        if (!bl4) break block17;
                                    
                                        d2 -= vec33.x / 20.0 * d3;
                                        d -= vec33.z / 20.0 * d3;
                                        bl3 = true;
                                    }
                                    bl4 = false;
                                }
                                bl2 = bl4;
                                
                                bl = ClientComponent94.l.player.input.keyPresses.right();
                                if (callSite == null) break block18;
                                if (!bl) break block19;
                            
                                d2 += vec32.x / 20.0 * d3;
                                d += vec32.z / 20.0 * d3;
                                bl2 = true;
                            }
                            bl = ClientComponent94.l.player.input.keyPresses.left();
                        }
                        
                        if (callSite == null) break block20;
                        if (!bl) break block21;
                    
                        d2 -= vec32.x / 20.0 * d3;
                        d -= vec32.z / 20.0 * d3;
                        bl2 = true;
                    }
                    bl = bl3;
                }
                
                if (callSite == null) break block22;
                if (!bl) break block23;
            
                bl = bl2;
            }
            if (bl) {
                d2 *= a;
                d *= a;
            }
        }
        
        vec3 = new Vec3(d2, 0.0, d);
        if (ZkmStringPool.a("r", (long)-3753507575063496356L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"AGgaBc", (long)-3834514285961280022L, (long)l);
        }
    
        return vec3;
    }

    public static BlockHitResult a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        return ClientComponent94.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (Entity)ClientComponent94.l.player));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$getTargetedEntity$0(Entity entity) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = c ^ 0x53E82D85EB3FL;
            callSite = ZkmStringPool.a("r", (long)5503188551267330552L, (long)l);
            
            bl = entity.isSpectator();
            if (callSite == null) break block7;
        
            {
                if (bl) return false;
            }
            bl = entity.isPickable();
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    static {
        c = 16802270847993L;
        long l = c ^ 0x29EE329C77D8L;
        f = new HashMap(13);
        ZkmStringPool.a("r", (Object)"Y4bSj", (long)-3441874409562300641L, (long)l);
        a = 1.0 / Math.sqrt(2.0);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

