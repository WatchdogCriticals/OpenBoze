/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FlatTallMode;
import dev.boze.client.enums.MinePrePlaceMode;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.TickPacketMode2;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent150
implements MinecraftAccessor {
    private static final HashSet a;
    private static final LinkedList b;
    private static final long c;
    private static final Map f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            l = (Long)objectArray[1];
            long l2 = (l = c ^ l) ^ 0x190F8A679E99L;
            callSite = ZkmStringPool.a("r", (long)-8468586323377293694L, (long)l);
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = true;
            objectArray2[0] = l2;
            bl = ClientComponent154.a.a(objectArray2).containsKey(blockPos);
            if (callSite != false) break block7;
        
            {
                if (!bl) return false;
            }
            bl = blockPos.equals((Object)((ClientPlayerInteractionManagerAccessor)ClientComponent150.l.gameMode).getDestroyBlockPos());
        }
        
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    public static HitResult[] a(Object[] objectArray) {
        AwaitPacketHelper awaitPacketHelper = (AwaitPacketHelper)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        FlatTallMode flatTallMode = (FlatTallMode)((Object)objectArray[2]);
        long l = (Long)objectArray[3];
        long l2 = (l = c ^ l) ^ 0x2EDA9C7F3C47L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = blockPos -> true;
        objectArray2[3] = flatTallMode;
        objectArray2[2] = l2;
        objectArray2[1] = aABB;
        objectArray2[0] = awaitPacketHelper;
        return ClientComponent150.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static HitResult[] b(Object[] var0) {
        block191: {
            block189: {
                block188: {
                    block184: {
                        block183: {
                            block197: {
                                block182: {
                                    var2_1 = (AwaitPacketHelper)var0[0];
                                    var3_2 = (AABB)var0[1];
                                    var4_3 = (Long)var0[2];
                                    var1_4 = (FlatTallMode)var0[3];
                                    var6_5 = (Predicate)var0[4];
                                    v0 = var4_3 = ClientComponent150.c ^ var4_3;
                                    var7_6 = v0 ^ 89267421693226L;
                                    var9_7 = v0 ^ 20907304138677L;
                                    var11_8 = v0 ^ 137412240709203L;
                                    var13_9 = v0 ^ 94561093682023L;
                                    var15_10 = v0 ^ 109112838932074L;
                                    var17_11 = v0 ^ 45083355349202L;
                                    var19_12 = v0 ^ 54067391480896L;
                                    var21_13 = v0 ^ 14037234371950L;
                                    v1 = new Object[3];
                                    v1[2] = var15_10;
                                    v1[1] = var1_4;
                                    v1[0] = var3_2;
                                    var24_14 = ClientComponent150.a(v1);
                                    var23_15 = ZkmStringPool.a("r", (long)-2499321763822755413L, (long)var4_3);
                                    
                                    v2 = var2_1.J.a();
                                    if (!v2) break block182;
                                
                                    if (var2_1.J.e(new Object[0])) break block197;
                                }
                                var25_34 /* !! */  = var24_14;
                                ** GOTO lbl53
                            }
                            var26_16 = var24_14;
                            var27_18 = var26_16.length;
                            var28_20 = 0;
                            while (true) {
                                if (var28_20 < var27_18) {
                                    var29_24 = var26_16[var28_20];
                                    var30_25 = ClientComponent150.l.level.getEntitiesOfClass(Player.class, new AABB(var29_24), (Predicate<Player>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$getNextNActions$1(net.minecraft.world.entity.player.Player ), (Lnet/minecraft/world/entity/player/Player;)Z)()).iterator();
                                } else {
                                    v5 = new Object[3];
                                    v5[2] = var15_10;
                                    v5[1] = var1_4;
                                    v5[0] = var3_2;
                                    var25_34 /* !! */  = ClientComponent150.a(v5);
lbl53:
                                    // 3 sources

                                    v6 = var2_1.K;
                                    break;
                                }
                                while (var30_25.hasNext()) {
                                    var31_28 = (Player)var30_25.next();
                                    
                                    v7 = new Object[1];
                                    v7[0] = var31_28.getY();
                                    v8 = AwaitPacketHelper.c(v7);
                                    v9 = new Object[1];
                                    v9[0] = ClientComponent150.l.player.getY();
                                    v10 = AwaitPacketHelper.c(v9);
                                
                                    if (v8 < v10) {
                                        v12 = new Object[1];
                                        v12[0] = ClientComponent150.l.player.getY();
                                        v13 = new Object[1];
                                        v13[0] = var31_28.getY();
                                        var3_2 = var3_2.minmax(var31_28.getBoundingBox().move(0.0, (double)(AwaitPacketHelper.c(v12) - AwaitPacketHelper.c(v13)), 0.0).contract(1.0E-4, 0.0, 1.0E-4));
                                        continue;
                                    }
                                    var3_2 = var3_2.minmax(var31_28.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4));
                                }
                                ++var28_20;
                            }
                            
                            if (v6.a() == MinePrePlaceMode.Mine) break block183;
                            ** GOTO lbl88
                        
                        }
                        v20 = var2_1.K;
                        
                        if (!v20.e(new Object[0])) break block184;
                    
                        var26_16 = (BlockPos[])var25_34 /* !! */ .clone();
                        var27_18 = var26_16.length;
                        block162: for (var28_20 = 0; var28_20 < var27_18; ++var28_20) {
                            var29_24 = var26_16[var28_20];
                            
                            
                            v22 = new Object[2];
                            v22[1] = var11_8;
                            v22[0] = var29_24;
                            v23 = ClientComponent150.a(v22);
                        
                            if (!v23) continue;
                        
                            var30_25 = new BlockPos[var25_34 /* !! */ .length + 5];
                            System.arraycopy(var25_34 /* !! */ , 0, var30_25, 0, var25_34 /* !! */ .length);
                            var31_29 = 0;
                            var32_35 = Direction.values();
                            var33_38 = ((HitResult)var32_35).length;
                            var34_43 = 0;
                            while (true) {
                                block187: {
                                    block186: {
                                        block185: {
                                            if (var34_43 < var33_38) {
                                                var35_49 /* !! */  = var32_35[var34_43];
                                                
                                                v26 /* !! */  = var35_49 /* !! */ ;
                                                break block185;
                                            
                                            }
                                            var25_34 /* !! */  = var30_25;
                                            continue block162;
                                        }
                                        
                                        if (v26 /* !! */  != Direction.DOWN) break block186;
                                        break block187;
                                    
                                    }
                                    var30_25[var25_34 /* !! */ .length + var31_29] = var29_24.relative(var35_49 /* !! */ );
                                    ++var31_29;
                                }
                                ++var34_43;
                            }
                        }
                    }
                    
                    v30 = MinePrePlaceMode.PrePlace;
                
                    
                    if (var2_1.K.a() == v30) break block188;
                    v32 = var2_1.K.a();
                    ** GOTO lbl179
                
                }
                var26_16 = (BlockPos[])var25_34 /* !! */ .clone();
                var27_18 = var26_16.length;
                for (var28_20 = 0; var28_20 < var27_18; ++var28_20) {
                    var29_24 = var26_16[var28_20];
                    var30_25 = new AABB(var29_24);
                    var31_30 = var30_25.move(0.0, 1.0, 0.0);
                    var32_35 = var30_25.minmax(var31_30);
                    var33_39 = ClientComponent150.l.level.getEntities((Entity)null, (AABB)var32_35, (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$getNextNActions$2(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Z)());
                    
                    
                    v36 = var33_39.isEmpty();
                
                    if (v36) continue;
                
                    var35_49 /* !! */  = var33_39.get(0);
                    
                    if (!(var35_49 /* !! */  instanceof EndCrystal)) continue;
                
                    var34_45 = (EndCrystal)var35_49 /* !! */ ;
                    var35_49 /* !! */  = new BlockPos[var25_34 /* !! */ .length + 1];
                    System.arraycopy(var25_34 /* !! */ , 0, var35_49 /* !! */ , 0, var25_34 /* !! */ .length);
                    var35_49 /* !! */ [var25_34 /* !! */ .length] = BlockPos.containing((Position)var34_45.position());
                    var25_34 /* !! */  = var35_49 /* !! */ ;
                }
            }
            var26_17 = var25_34 /* !! */ .length;
            for (var27_18 = 0; var27_18 < var25_34 /* !! */ .length; ++var27_18) {
                block190: {
                    var28_21 = var25_34 /* !! */ [var27_18];
                    
                    if (var6_5.test(var28_21)) break block190;
                
                    var25_34 /* !! */ [var27_18] = null;
                    --var26_17;
                    continue;
                }
                v43 = new Object[4];
                v43[3] = NotCrystalsAllMode.NotCrystals;
                v43[2] = var28_21;
                v43[1] = ClientComponent150.a;
                v43[0] = var19_12;
                
                if (!ClientComponent131.a(v43)) {
                    var25_34 /* !! */ [var27_18] = null;
                    --var26_17;
                    continue;
                }
            
                v45 = new Object[3];
                v45[2] = var28_21;
                v45[1] = ClientComponent150.a;
                v45[0] = var17_11;
                var29_24 = var2_1.a(v45);
                
                
                if (var29_24 == null) continue;
            
                ClientComponent150.b.add(var29_24);
                ClientComponent150.a.add(var28_21);
                var25_34 /* !! */ [var27_18] = null;
                --var26_17;
                ** GOTO lbl276
            
            }
            var27_19 = new HashSet<BlockPos>();
            
            
            if (var26_17 <= 0) break block191;
        
            v53 = ClientComponent150.b;
        
            v56 = new Object[1];
            v56[0] = var13_9;
            if (v53.size() >= var2_1.a(v56)) break block191;
            for (var28_22 = 0; var28_22 < var25_34 /* !! */ .length; ++var28_22) {
                block195: {
                    block193: {
                        var29_24 = var25_34 /* !! */ [var28_22];
                        
                        
                        if (var29_24 == null) {
                            continue;
                        }
                    
                    
                        
                        v59 = var27_19.contains(var29_24);
                        if (v59) {
                            continue;
                        }
                    
                        
                        cfr_temp_0 = (double)var29_24.getY() - var3_2.maxY;
                        if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) > 0) {
                        }
                        ** GOTO lbl-1000
                    
                        var30_25 = Direction.values();
                        var31_31 = ((BlockPos[])var30_25).length;
                        ** GOTO lbl336
lbl-1000:
                        // 1 sources

                        {
                            v64 = 1;
                            break block193;
lbl336:
                            // 4 sources

                            for (var32_36 = 0; var32_36 < var31_31; ++var32_36) {
                                var33_40 = var30_25[var32_36];
                                var34_46 = var29_24.relative((Direction)var33_40);
                                
                                
                                if (ClientComponent131.a.containsKey(var34_46)) {
                                    break;
                                }
                            
                            
                                v68 = new Object[4];
                                v68[3] = NotCrystalsAllMode.NotCrystals;
                                v68[2] = var34_46;
                                v68[1] = ClientComponent150.a;
                                v68[0] = var19_12;
                                v69 = ClientComponent131.a(v68);
                                if (!v69) continue;
                                v70 = new Object[3];
                                v70[2] = var34_46;
                                v70[1] = ClientComponent150.a;
                                v70[0] = var17_11;
                                var35_49 /* !! */  = var2_1.a(v70);
                                
                                
                                if (var35_49 /* !! */  == null) continue;
                            
                                v72 = new Object[1];
                                v72[0] = var7_6;
                                v73 = new Object[4];
                                v73[3] = (boolean)var2_1.q.a();
                                v73[2] = var33_40.getOpposite();
                                v73[1] = var9_7;
                                v73[0] = var34_46;
                                v74 = var2_1.a((Object[])v72).ac.l(v73);
                                ** GOTO lbl393
                            
                                var27_19.add(var29_24);
                                ClientComponent150.b.add(var35_49 /* !! */ );
                                ClientComponent150.a.add(var34_46);
                                
                                break;
                            
                            }
                            ** try [egrp 60[TRYBLOCK] [90 : 2020->2027)] { 
lbl406:
                            // 1 sources

                            break block195;
                        }
lbl407:
                        // 1 sources

                        catch (MatchException v79) {
                            throw ZkmStringPool.a("r", (Object)v79, (long)-2551976232368588911L, (long)var4_3);
                        }
                    }
                    for (var30_26 = v8054422; var30_26 <= 3; ++var30_26) {
                        var31_32 = var29_24.relative(Direction.DOWN, var30_26);
                        
                        v80 = new Object[4];
                        v80[3] = NotCrystalsAllMode.NotCrystals;
                        v80[2] = var31_32;
                        v80[1] = ClientComponent150.a;
                        v80[0] = var19_12;
                        v81 = ClientComponent131.a(v80);
                    
                        if (!v81) continue;
                        v83 = new Object[3];
                        v83[2] = var31_32;
                        v83[1] = ClientComponent150.a;
                        v83[0] = var17_11;
                        var32_37 = var2_1.a(v83);
                        
                        
                        if (var32_37 == null) continue;
                    
                        ClientComponent150.b.add(var32_37);
                        ClientComponent150.a.add(var31_32);
                        v85 = ClientComponent150.b.size();
                        v86 = new Object[1];
                        v86[0] = var13_9;
                        v87 = var2_1.a(v86);
                        ** GOTO lbl458
                    
                        v92 = var30_26;
                        v93 = 1;
                        for (var33_41 = (v8054528) - (v8054529); var33_41 >= 1; --var33_41) {
                            var34_47 = var29_24.relative(Direction.DOWN, var33_41);
                            
                            
                            v94 = new Object[4];
                            v94[3] = NotCrystalsAllMode.NotCrystals;
                            v94[2] = var34_47;
                            v94[1] = ClientComponent150.a;
                            v94[0] = var19_12;
                            v95 = ClientComponent131.a(v94);
                        
                            if (!v95) continue;
                        
                            v98 = new Object[3];
                            v98[2] = var34_47;
                            v98[1] = ClientComponent150.a;
                            v98[0] = var17_11;
                            var32_37 = var2_1.a(v98);
                            
                            
                            if (var32_37 == null) continue;
                        
                            ClientComponent150.b.add(var32_37);
                            ClientComponent150.a.add(var34_47);
                            ** GOTO lbl510
                        
                        }
                        
                        v105 = new Object[1];
                        v105[0] = var13_9;
                        if (ClientComponent150.b.size() < var2_1.a(v105)) continue;
                        break;
                    
                    }
                }
                v108 = new Object[3];
                v108[2] = var29_24;
                v108[1] = ClientComponent150.a;
                v108[0] = var17_11;
                var30_25 = var2_1.a(v108);
                
                
                if (var30_25 == null) continue;
            
                ClientComponent150.b.add(var30_25);
                ClientComponent150.a.add(var29_24);
                var25_34 /* !! */ [var28_22] = null;
                --var26_17;
                ** GOTO lbl558
            
            }
        }
        ClientComponent150.a.clear();
        var28_23 = ClientComponent150.b.toArray(new HitResult[0]);
        ClientComponent150.b.clear();
        var29_24 = var28_23;
        var30_27 = ((HitResult[])var29_24).length;
        var31_33 = 0;
        while (true) {
            block196: {
                if (var31_33 >= var30_27) {
                    return var28_23;
                }
                var32_35 = var29_24[var31_33];
                
                if (!(var32_35 instanceof BlockHitResult)) break block196;
            
                var33_42 = (BlockHitResult)var32_35;
                v116 = new Object[3];
                v116[2] = var33_42;
                v116[1] = var21_13;
                v116[0] = var2_1;
                var34_48 = ClientComponent150.a(v116);
                
                
                if (var34_48 == null) break block196;
            
                ((IBlockHitResult)var33_42).boze$setAttack(var34_48);
            
            }
            ++var31_33;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Vec3 a(Object[] objectArray) {
        double d;
        EndCrystal endCrystal;
        long l;
        AwaitPacketHelper awaitPacketHelper;
        block27: {
            block26: {
                double d2;
                long l2;
                block25: {
                    List list;
                    CallSite callSite;
                    block24: {
                        List list2;
                        block23: {
                            awaitPacketHelper = (AwaitPacketHelper)objectArray[0];
                            l = (Long)objectArray[1];
                            BlockHitResult blockHitResult = (BlockHitResult)objectArray[2];
                            l2 = (l = c ^ l) ^ 0x51B91FFB669EL;
                            BlockPos blockPos = blockHitResult.getBlockPos();
                            callSite = ZkmStringPool.a("r", (long)5816718112661819561L, (long)l);
                            boolean bl = ClientComponent150.l.level.getBlockState(blockPos).isAir();
                            if (!bl) {
                                blockPos = blockPos.relative(blockHitResult.getDirection());
                            }
                            List list3 = ClientComponent150.l.level.getEntities((Entity)null, new AABB(blockPos), entity -> entity instanceof EndCrystal);
                            
                            list2 = list3;
                            if (callSite == false) break block23;
                        
                            {
                                if (list2.isEmpty()) return null;
                            }
                            list2 = list3.get(0);
                        }
                        List list4 = list2;
                        
                        list = list4;
                        if (callSite == false) break block24;
                    
                        {
                            if (!(list instanceof EndCrystal)) return null;
                        }
                        list = list4;
                    }
                    endCrystal = (EndCrystal)list;
                    long l3 = ((IEndCrystalEntity)endCrystal).getLastAttackTime();
                    
                    double d3 = (double)(System.currentTimeMillis() - l3) - ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5853409378294776925L, (long)l))).c.a;
                    d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    if (callSite == false) break block25;
                
                    {
                        if (d2 <= 0) return null;
                    }
                    d2 = (double)awaitPacketHelper.G.a().booleanValue();
                }
                
                if (d2 == false) break block26;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = endCrystal.position();
                objectArray2[1] = l2;
                objectArray2[0] = ClientComponent150.l.player;
                d = ClientComponent91.c(objectArray2);
                break block27;
            
            }
            d = 0.0;
        }
        double d4 = d;
        
        if (!(d4 < (double)(ClientComponent150.l.player.getHealth() + ClientComponent150.l.player.getAbsorptionAmount()))) return null;
    
        {
            if (awaitPacketHelper.D.a() == TickPacketMode2.Off) return null;
            return endCrystal.position();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        double d;
        double d2;
        EndCrystal endCrystal;
        long l;
        long l2;
        AwaitPacketHelper awaitPacketHelper;
        block30: {
            block29: {
                double d3;
                awaitPacketHelper = (AwaitPacketHelper)objectArray[0];
                l2 = (Long)objectArray[1];
                BlockHitResult blockHitResult = (BlockHitResult)objectArray[2];
                long l3 = l2 = c ^ l2;
                long l4 = l3 ^ 0x645C85D58FA6L;
                l = l3 ^ 0x20CD108C9236L;
                BlockPos blockPos = blockHitResult.getBlockPos();
                CallSite callSite = ZkmStringPool.a("r", (long)-5153019283656784761L, (long)l2);
                boolean bl2 = ClientComponent150.l.level.getBlockState(blockPos).isAir();
                if (!bl2) {
                    blockPos = blockPos.relative(blockHitResult.getDirection());
                }
                List list = ClientComponent150.l.level.getEntities((Entity)null, new AABB(blockPos), entity -> entity instanceof EndCrystal);
                
                boolean bl3 = list.isEmpty();
                if (callSite != false) return bl3;
                if (bl3) return false;
            
                Object e = list.get(0);
                
                if (!(e instanceof EndCrystal)) return false;
            
                endCrystal = (EndCrystal)e;
                long l5 = ((IEndCrystalEntity)endCrystal).getLastAttackTime();
                
                double d4 = (double)(System.currentTimeMillis() - l5) - ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-5187221855897014939L, (long)l2))).c.a;
                d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
            
                {
                    if (d3 <= 0) return true;
                    if (!awaitPacketHelper.G.a().booleanValue()) break block29;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = endCrystal.position();
                objectArray2[1] = l4;
                objectArray2[0] = ClientComponent150.l.player;
                d2 = ClientComponent91.c(objectArray2);
                break block30;
            }
            d2 = 0.0;
        }
        double d5 = d2;
        
        double d6 = d5 - (double)(ClientComponent150.l.player.getHealth() + ClientComponent150.l.player.getAbsorptionAmount());
        d = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
    
        {
            if (d >= 0) return true;
            if (awaitPacketHelper.D.a() == TickPacketMode2.Off) return true;
        }
        ClientComponent150.l.player.connection.send((Packet)new ServerboundAttackPacket(endCrystal.getId()));
        ClientComponent150.l.player.swing(InteractionHand.MAIN_HAND);
        
        bl = awaitPacketHelper.E.a();
    
        {
            if (!bl) return true;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = endCrystal.position();
        objectArray3[0] = l;
        ClientComponent86.b(objectArray3);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static BlockPos[] a(Object[] objectArray) {
        FlatTallMode flatTallMode;
        FlatTallMode flatTallMode2;
        long l;
        AABB aABB;
        block49: {
            FlatTallMode flatTallMode3;
            block50: {
                CallSite callSite;
                block47: {
                    block48: {
                        block45: {
                            block46: {
                                block43: {
                                    block44: {
                                        block41: {
                                            block42: {
                                                block39: {
                                                    block40: {
                                                        block37: {
                                                            block38: {
                                                                aABB = (AABB)objectArray[0];
                                                                flatTallMode3 = (FlatTallMode)((Object)objectArray[1]);
                                                                l = (Long)objectArray[2];
                                                                l = c ^ l;
                                                                callSite = ZkmStringPool.a("r", (long)6610525274336844717L, (long)l);
                                                                
                                                                flatTallMode2 = flatTallMode3;
                                                                flatTallMode = FlatTallMode.Feet;
                                                                if (callSite == false) break block37;
                                                            
                                                                if (flatTallMode2 != flatTallMode) break block38;
                                                                return new BlockPos[]{BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)aABB.maxZ)};
                                                            }
                                                            flatTallMode2 = flatTallMode3;
                                                            flatTallMode = FlatTallMode.Above;
                                                        }
                                                        
                                                        if (callSite == false) break block39;
                                                    
                                                        if (flatTallMode2 != flatTallMode) break block40;
                                                        return new BlockPos[]{BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)aABB.maxZ)};
                                                    }
                                                    flatTallMode2 = flatTallMode3;
                                                    flatTallMode = FlatTallMode.Top;
                                                }
                                                
                                                if (callSite == false) break block41;
                                            
                                                if (flatTallMode2 != flatTallMode) break block42;
                                                return new BlockPos[]{BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.maxZ)};
                                            }
                                            flatTallMode2 = flatTallMode3;
                                            flatTallMode = FlatTallMode.Flat;
                                        }
                                        
                                        if (callSite == false) break block43;
                                    
                                        if (flatTallMode2 != flatTallMode) break block44;
                                        return new BlockPos[]{BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.maxZ)};
                                    }
                                    flatTallMode2 = flatTallMode3;
                                    flatTallMode = FlatTallMode.FlatCover;
                                }
                                
                                if (callSite == false) break block45;
                            
                                if (flatTallMode2 != flatTallMode) break block46;
                                return new BlockPos[]{BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.maxZ)};
                            }
                            flatTallMode2 = flatTallMode3;
                            flatTallMode = FlatTallMode.Head;
                        }
                        
                        if (callSite == false) break block47;
                    
                        if (flatTallMode2 != flatTallMode) break block48;
                        return new BlockPos[]{BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.maxZ)};
                    }
                    flatTallMode2 = flatTallMode3;
                    flatTallMode = FlatTallMode.DoubleHead;
                }
                
                if (callSite == false) break block49;
            
                if (flatTallMode2 != flatTallMode) break block50;
                return new BlockPos[]{BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 3.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 3.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 3.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 3.0), (double)aABB.maxZ)};
            }
            flatTallMode2 = flatTallMode3;
            flatTallMode = FlatTallMode.DoubleTop;
        }
        
        if (flatTallMode2 != flatTallMode) return new BlockPos[]{BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.maxZ)};
        return new BlockPos[]{BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)(aABB.minY + 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)(aABB.minZ - 1.0)), BlockPos.containing((double)(aABB.minX - 1.0), (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 1.0), (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)(aABB.maxX + 1.0), (double)(aABB.minY + 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 1.0), (double)(aABB.maxZ + 1.0)), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 2.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 3.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY + 3.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 3.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY + 3.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)(aABB.minY - 1.0), (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)(aABB.minY - 1.0), (double)aABB.maxZ)};
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BlockPos[] b(Object[] objectArray) {
        BlockPos[] blockPosArray;
        block5: {
            long l = (Long)objectArray[0];
            AABB aABB = (AABB)objectArray[1];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)2636972281741747336L, (long)l);
            
            BlockPos[] blockPosArray2 = new BlockPos[8];
            blockPosArray2[0] = BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ);
            blockPosArray2[1] = BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0));
            blockPosArray2[2] = BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ);
            blockPosArray2[3] = BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0));
            blockPosArray2[4] = BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ);
            blockPosArray2[5] = BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0));
            blockPosArray2[6] = BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ);
            blockPosArray = blockPosArray2;
            blockPosArray2[7] = BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0));
            if (ZkmStringPool.a("r", (long)2680647190822770567L, (long)l) != false) break block5;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)2594171231774229111L, (long)l);
            }
        }
        return blockPosArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BlockPos[] c(Object[] objectArray) {
        BlockPos[] blockPosArray;
        block5: {
            long l = (Long)objectArray[0];
            AABB aABB = (AABB)objectArray[1];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)9177019885440204619L, (long)l);
            
            BlockPos[] blockPosArray2 = new BlockPos[12];
            blockPosArray2[0] = BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.minZ);
            blockPosArray2[1] = BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.minZ - 1.0));
            blockPosArray2[2] = BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.minZ);
            blockPosArray2[3] = BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.minZ - 1.0));
            blockPosArray2[4] = BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)aABB.maxZ);
            blockPosArray2[5] = BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)(aABB.maxZ + 1.0));
            blockPosArray2[6] = BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)aABB.maxZ);
            blockPosArray2[7] = BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)(aABB.maxZ + 1.0));
            blockPosArray2[8] = BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)(aABB.maxZ + 1.0));
            blockPosArray2[9] = BlockPos.containing((double)(aABB.maxX + 1.0), (double)aABB.minY, (double)(aABB.minZ - 1.0));
            blockPosArray2[10] = BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)(aABB.maxZ + 1.0));
            blockPosArray = blockPosArray2;
            blockPosArray2[11] = BlockPos.containing((double)(aABB.minX - 1.0), (double)aABB.minY, (double)(aABB.minZ - 1.0));
            if (callSite != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)9146996444811267140L, (long)l) == false ? 1 : 0) != 0, (long)9156014307436625297L, (long)l);
            }
        }
        return blockPosArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$getNextNActions$2(Entity entity) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = c ^ 0x1E5BA690207AL;
            long l2 = l ^ 0x5486C006CD17L;
            callSite = ZkmStringPool.a("r", (long)-1987635489676257135L, (long)l);
            
            bl = entity instanceof EndCrystal;
            if (callSite != false) break block7;
        
            {
                if (!bl) return false;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = entity.getId();
            objectArray[0] = l2;
            bl = ClientComponent86.a(objectArray);
        }
        
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    private static /* synthetic */ boolean lambda$getNextNActions$1(Player player) {
        boolean bl;
        long l = c ^ 0x717E1823066L;
        
        bl = player != ClientComponent150.l.player;
    
        return bl;
    }

    static {
        c = 93989947031930L;
        f = new HashMap(13);
        a = new HashSet();
        b = new LinkedList();
    }
}

