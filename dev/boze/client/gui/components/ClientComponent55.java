/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.VectorHelper6;
import dev.boze.client.utils.access.ClientAccessor20;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent55
implements ClientAccessor20,
MinecraftAccessor {
    private static final long a = 71047437722475L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public BlockHitResult a(Object[] var1_1) {
        block29: {
            block27: {
                block28: {
                    block26: {
                        block24: {
                            block25: {
                                var2_2 = (BlockPos)var1_1[0];
                                var3_3 = (Long)var1_1[1];
                                v0 = var3_3;
                                var5_4 = v0 ^ 3811550631251L;
                                var7_5 = v0 ^ 19262844325231L;
                                v1 = new Object[2];
                                v1[1] = var5_4;
                                v1[0] = var2_2;
                                var10_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-4540650529161029276L, (long)var3_3);
                                var9_7 = ZkmStringPool.a("r", (long)-4490726976763811100L, (long)var3_3);
                                
                                v2 = var10_6.isEmpty();
                                if (var9_7 != false) break block24;
                                if (v2 != 0) break block25;
                            
                                v4 = new Object[3];
                                v4[2] = var7_5;
                                v4[1] = var10_6;
                                v4[0] = var2_2;
                                var11_8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-4541629035641206054L, (long)var3_3);
                                
                                if (var11_8 != null) {
                                    return var11_8;
                                }
                            
                            }
                            v2 = var2_2.getY();
                        }
                        
                        v6 /* !! */  = var9_7;
                        if (var3_3 >= 0L) {
                            if (v6 /* !! */  != false) break block26;
                        }
                        ** GOTO lbl48
                    
                        {
                            v6 /* !! */  = (CallSite)(ClientComponent55.l.level.getMaxY() - 1);
lbl48:
                            // 2 sources

                            v2 = v2 == v6 /* !! */  ? 1 : 0;
                        }
                    }
                    var11_9 = v2;
                    var12_10 = new AABB((double)var2_2.getX() + 0.01, (double)var2_2.getY() + 0.01, (double)var2_2.getZ() + 0.01, (double)var2_2.getX() + 0.99, (double)var2_2.getY() + 0.99, (double)var2_2.getZ() + 0.99);
                    var13_11 = ClientComponent55.l.player.position();
                    var14_12 = var13_11.add(0.0, (double)ClientComponent55.l.player.getEyeHeight(ClientComponent55.l.player.getPose()), 0.0);
                    v9 = new Object[2];
                    v9[1] = var14_12;
                    v9[0] = var12_10;
                    var15_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-4436785429272227177L, (long)var3_3);
                    
                    v10 = var14_12.distanceTo((Vec3)var15_13);
                    v11 = AutoCrystal.x.G.b.a(new Object[0]).floatValue();
                    if (var9_7 != false) break block27;
                
                    {
                        if (!(v10 > v11)) break block28;
                        return null;
                    }
                }
                v10 = var14_12.x - var15_13.x;
                v11 = var14_12.y - var15_13.y;
            }
            var16_14 = Direction.getApproximateNearest((double)v10, (double)v11, (double)(var14_12.z - var15_13.z));
            
            if (var11_9 == 0) return new BlockHitResult((Vec3)var15_13, var16_14, var2_2, var12_10.contains(var14_12));
        
            {
                v17 = var16_14;
                if (var9_7 != false) break block29;
                if (v17 != Direction.UP) return new BlockHitResult((Vec3)var15_13, var16_14, var2_2, var12_10.contains(var14_12));
            }
            v17 = Direction.DOWN;
        }
        var16_14 = v17;
        return new BlockHitResult((Vec3)var15_13, var16_14, var2_2, var12_10.contains(var14_12));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Set a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x51FA55661E2AL;
        HashSet<Direction> hashSet = new HashSet<Direction>();
        CallSite callSite = ZkmStringPool.a("r", (long)8611691867793535444L, (long)l);
        Direction[] directionArray = Direction.values();
        int n = directionArray.length;
        int n2 = 0;
        while (n2 < n) {
            CallSite callSite2;
            block6: {
                block7: {
                    block8: {
                        Direction direction = directionArray[n2];
                        
                        callSite2 = callSite;
                        if (l <= 0L) break block6;
                        if (callSite2 == false) break block7;
                    
                        {
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = (boolean)AutoCrystal.x.C.f.a();
                            objectArray2[2] = direction;
                            objectArray2[1] = l2;
                            objectArray2[0] = blockPos;
                            if (!ClientComponent96.a.l(objectArray2)) break block8;
                        }
                        hashSet.add(direction);
                    }
                    ++n2;
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) continue;
        }
        return hashSet;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHitResult b(Object[] objectArray) {
        BlockHitResult blockHitResult;
        BlockPos blockPos = (BlockPos)objectArray[0];
        Set set = (Set)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x3326901D79CDL;
        long l4 = l2 ^ 0x671C88056D4CL;
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
        AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
        CallSite callSite = ZkmStringPool.a("r", (long)3440454153645943272L, (long)l);
        BlockHitResult blockHitResult2 = null;
        double d = Double.MAX_VALUE;
        AABB aABB2 = new AABB(blockPos);
        Vec3 vec32 = ClientComponent55.l.player.position();
        Vec3 vec33 = vec32.add(0.0, (double)ClientComponent55.l.player.getEyeHeight(ClientComponent55.l.player.getPose()), 0.0);
        Iterator iterator = set.iterator();
        block20: while (true) {
            int n = iterator.hasNext();
            block21: while (n != 0) {
                blockHitResult = (BlockHitResult)iterator.next();
                do {
                    int n2;
                    Vec3[] vec3Array;
                    Direction direction = (Direction)blockHitResult;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = 0.01;
                    objectArray2[2] = direction;
                    objectArray2[1] = l3;
                    objectArray2[0] = blockPos;
                    Vec3[] vec3Array2 = vec3Array = VectorHelper6.a(objectArray2);
                    int n3 = vec3Array2.length;
                    int n4 = n2 = 0;
                    while (n2 < n3) {
                        CallSite callSite2;
                        block29: {
                            block30: {
                                block27: {
                                    Vec3 vec34;
                                    block26: {
                                        vec34 = vec3Array2[n2];
                                        double d2 = vec33.distanceTo(vec34) - (double)AutoCrystal.x.G.b.a(new Object[0]).floatValue();
                                        n = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                        if (callSite == false) continue block21;
                                        
                                        if (l <= 0L) continue;
                                        if (n <= 0) break block26;
                                        break block27;
                                    
                                    }
                                    Object[] objectArray3 = new Object[4];
                                    objectArray3[3] = vec34;
                                    objectArray3[2] = vec32;
                                    objectArray3[1] = aABB;
                                    objectArray3[0] = l4;
                                    CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)3234745791483672595L, (long)l);
                                    
                                    
                                    if (callSite3 == null) break block27;
                                
                                
                                    if (callSite3.getFirst() != null && callSite3.getSecond() != null) {
                                        double d3;
                                        double d4 = vec33.distanceTo((Vec3)callSite3.getFirst());
                                        
                                        callSite2 = callSite;
                                        if (l <= 0L) break block29;
                                        if (callSite2 == false) break block30;
                                    
                                        {
                                            if (!(d4 < d)) break block27;
                                            d3 = d4;
                                        }
                                        if (d3 <= 3.0) {
                                            blockHitResult2 = new BlockHitResult(vec34, direction, blockPos, aABB2.contains(vec33));
                                            d = d4;
                                        }
                                    }
                                }
                                ++n2;
                            }
                            callSite2 = callSite;
                        }
                        if (callSite2 != false) continue;
                    }
                    n = callSite;
                    if (l <= 0L) continue block21;
                    if (n != 0) continue block20;
                    blockHitResult = blockHitResult2;
                } while (l <= 0L);
            }
            break;
        }
        return blockHitResult;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Vec3 a(Object[] objectArray) {
        Vec3 vec3;
        Object object;
        CallSite callSite;
        Vec3 vec32;
        long l;
        block10: {
            Vec3 vec33;
            AABB aABB;
            block11: {
                l = (Long)objectArray[0];
                Vec3 vec34 = (Vec3)objectArray[1];
                aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec34);
                vec33 = ClientComponent55.l.player.position();
                vec32 = vec33.add(0.0, (double)ClientComponent55.l.player.getEyeHeight(ClientComponent55.l.player.getPose()), 0.0);
                callSite = ZkmStringPool.a("r", (long)-6827842200948323721L, (long)l);
                
                object = vec32;
                if (callSite != false) break block10;
            
                {
                    if (!(object.distanceTo(vec34) <= 3.0)) break block11;
                    return vec34;
                }
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = vec33.add(0.0, (double)ClientComponent55.l.player.getEyeHeight(ClientComponent55.l.player.getPose()), 0.0);
            objectArray2[0] = aABB;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6701843317649378812L, (long)l);
        }
        Vec3 vec35 = object;
        
        vec3 = vec32;
        if (callSite != false) return vec3;
    
        {
            if (!(vec3.distanceTo(vec35) <= 3.0)) return null;
        }
        vec3 = vec35;
        return vec3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean c(Object[] objectArray) {
        Object object;
        block5: {
            Vec3 vec3 = (Vec3)objectArray[0];
            long l = (Long)objectArray[1];
            long l2 = l ^ 0x5A3C77D8FE19L;
            ClientPlayerEntityAccessor clientPlayerEntityAccessor = (ClientPlayerEntityAccessor)ClientComponent55.l.player;
            Vec3 vec32 = new Vec3(clientPlayerEntityAccessor.getLastXClient(), clientPlayerEntityAccessor.getLastYClient(), clientPlayerEntityAccessor.getLastZClient());
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(clientPlayerEntityAccessor.getLastYawClient());
            objectArray2[0] = Float.valueOf(clientPlayerEntityAccessor.getLastPitchClient());
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5911185409456844423L, (long)l);
            AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = callSite;
            objectArray3[2] = vec32;
            objectArray3[1] = aABB;
            objectArray3[0] = l2;
            reference var12_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5932866406865075652L, (long)l);
            CallSite callSite2 = ZkmStringPool.a("r", (long)5874055596511729618L, (long)l);
            
            reference cfr_temp_0 = var12_9 - 3.0;
            object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
            if (callSite2 == false) return (boolean)object;
        
            if (object <= 0) break block5;
            return false;
        }
        object = true;
        return (boolean)object;
    }

    @Override
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float[] fArray = (float[])objectArray[2];
        long l2 = l ^ 0x252A0C1DA209L;
        Vec3 vec32 = ClientComponent55.l.player.position();
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = fArray;
        objectArray2[2] = vec32;
        objectArray2[1] = vec3;
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-826908142224624242L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean f(Object[] objectArray) {
        Object object;
        block5: {
            long l = (Long)objectArray[0];
            Vec3 vec3 = (Vec3)objectArray[1];
            Vec3 vec32 = (Vec3)objectArray[2];
            float[] fArray = (float[])objectArray[3];
            long l2 = l ^ 0x7C921F7CF819L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(fArray[0]);
            objectArray2[0] = Float.valueOf(fArray[1]);
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6055258344321558663L, (long)l);
            CallSite callSite2 = ZkmStringPool.a("r", (long)6306430219001401810L, (long)l);
            AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = callSite;
            objectArray3[2] = vec32;
            objectArray3[1] = aABB;
            objectArray3[0] = l2;
            reference var12_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)6077009830469336004L, (long)l);
            
            reference cfr_temp_0 = var12_10 - 3.0;
            object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
            if (callSite2 == false) return (boolean)object;
        
            if (object <= 0) break block5;
            return false;
        }
        object = true;
        return (boolean)object;
    }

    @Override
    public boolean d(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                Vec3 vec3 = (Vec3)objectArray[0];
                long l = (Long)objectArray[1];
                Vec3 vec32 = (Vec3)objectArray[2];
                AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
                Vec3 vec33 = vec32.add(0.0, (double)ClientComponent55.l.player.getEyeHeight(ClientComponent55.l.player.getPose()), 0.0);
                CallSite callSite = ZkmStringPool.a("r", (long)2660709805925360314L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = vec33;
                objectArray2[0] = aABB;
                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2826925320763832257L, (long)l);
                
                double d2 = vec33.distanceTo((Vec3)callSite2) - 3.0;
                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (callSite == false) break block2;
                if (d > 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    private Vec3 b(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = vec3;
        return EntityHelper12.a(objectArray2);
    }

    private double a(Object[] objectArray) {
        block6: {
            Vec3 vec3;
            Vec3 vec32;
            block5: {
                long l = (Long)objectArray[0];
                AABB aABB = (AABB)objectArray[1];
                Vec3 vec33 = (Vec3)objectArray[2];
                Vec3 vec34 = (Vec3)objectArray[3];
                long l2 = l = a ^ l;
                long l3 = l2 ^ 0x39F87A4F4273L;
                long l4 = l2 ^ 0x591C907B4E04L;
                Vec3 vec35 = vec33.add(0.0, (double)ClientComponent55.l.player.getEyeHeight(ClientComponent55.l.player.getPose()), 0.0);
                Vec3 vec36 = vec35.add(vec34.x() * 6.0, vec34.y() * 6.0, vec34.z() * 6.0);
                CallSite callSite = ZkmStringPool.a("r", (long)934159179712252576L, (long)l);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = vec36;
                objectArray2[2] = vec35;
                objectArray2[1] = aABB;
                objectArray2[0] = l4;
                vec32 = (Vec3)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1129310766536383323L, (long)l).getFirst();
                
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = vec35;
                objectArray3[1] = aABB;
                objectArray3[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)881976819722186761L, (long)l) != false) {
                    return 0.0;
                }
            
                
                vec3 = vec32;
                if (callSite == false) break block5;
                if (vec3 == null) break block6;
            
                vec3 = vec35;
            }
            return vec3.distanceTo(vec32);
        }
        return Double.MAX_VALUE;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block32: {
            block36: {
                block35: {
                    block34: {
                        block33: {
                            block31: {
                                var3_2 = (Long)var1_1[0];
                                var5_3 = (AABB)var1_1[1];
                                var2_4 = (Vec3)var1_1[2];
                                var3_2 = ClientComponent55.a ^ var3_2;
                                var6_5 = ZkmStringPool.a("r", (long)-1301903451500991560L, (long)var3_2);
                                
                                cfr_temp_0 = var2_4.x() - var5_3.minX;
                                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                if (var6_5 == false) break block31;
                            
                                {
                                    if (v0 <= 0) break block32;
                                }
                                cfr_temp_1 = var2_4.x() - var5_3.maxX;
                                v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                            }
                            
                            v3 = var6_5;
                            if (var3_2 >= 0L) {
                                if (v3 == false) break block33;
                            }
                            ** GOTO lbl38
                        
                            {
                                if (v0 >= 0) break block32;
                            }
                            cfr_temp_2 = var2_4.y() - var5_3.minY;
                            v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                        }
                        
                        v3 = var6_5;
lbl38:
                        // 2 sources

                        if (var3_2 > 0L) {
                            if (v3 == false) break block34;
                        }
                        ** GOTO lbl53
                    
                        {
                            if (v0 <= 0) break block32;
                        }
                        cfr_temp_3 = var2_4.y() - var5_3.maxY;
                        v0 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                    }
                    
                    v3 = var6_5;
lbl53:
                    // 2 sources

                    if (var3_2 >= 0L) {
                        if (v3 == false) break block35;
                    }
                    ** GOTO lbl68
                
                    {
                        if (v0 >= 0) break block32;
                    }
                    cfr_temp_4 = var2_4.z() - var5_3.minZ;
                    v0 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                }
                
                v3 = var6_5;
lbl68:
                // 2 sources

                if (var3_2 >= 0L) {
                    if (v3 == false) break block36;
                }
                ** GOTO lbl83
            
                {
                    if (v0 <= 0) break block32;
                }
                cfr_temp_5 = var2_4.z() - var5_3.maxZ;
                v0 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
            }
            
            v3 = var6_5;
lbl83:
            // 2 sources

            if (v3 == false) return (boolean)v0;
            if (v0 >= 0) break block32;
        
            v0 = (double)true;
            return (boolean)v0;
        }
        v0 = (double)false;
        return (boolean)v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Pair a(Object[] var1_1) {
        block158: {
            block159: {
                block160: {
                    block169: {
                        block170: {
                            block155: {
                                block156: {
                                    block157: {
                                        block167: {
                                            block168: {
                                                block152: {
                                                    block153: {
                                                        block154: {
                                                            block165: {
                                                                block166: {
                                                                    block149: {
                                                                        block150: {
                                                                            block151: {
                                                                                block163: {
                                                                                    block164: {
                                                                                        block146: {
                                                                                            block147: {
                                                                                                block148: {
                                                                                                    block161: {
                                                                                                        block162: {
                                                                                                            block145: {
                                                                                                                block144: {
                                                                                                                    block133: {
                                                                                                                        block142: {
                                                                                                                            block143: {
                                                                                                                                block140: {
                                                                                                                                    block141: {
                                                                                                                                        block138: {
                                                                                                                                            block139: {
                                                                                                                                                block136: {
                                                                                                                                                    block137: {
                                                                                                                                                        block134: {
                                                                                                                                                            block135: {
                                                                                                                                                                block132: {
                                                                                                                                                                    var4_2 = (Long)var1_1[0];
                                                                                                                                                                    var3_3 = (AABB)var1_1[1];
                                                                                                                                                                    var6_4 = (Vec3)var1_1[2];
                                                                                                                                                                    var2_5 = (Vec3)var1_1[3];
                                                                                                                                                                    v0 = var4_2 = ClientComponent55.a ^ var4_2;
                                                                                                                                                                    v1 = v0 ^ 37958365391035L;
                                                                                                                                                                    var7_6 = (int)(v1 >>> 32);
                                                                                                                                                                    var8_7 = (int)(v1 << 32 >>> 48);
                                                                                                                                                                    var9_8 = (int)(v1 << 48 >>> 48);
                                                                                                                                                                    var10_9 = v0 ^ 117314826903002L;
                                                                                                                                                                    var12_10 = v0 ^ 13079730012660L;
                                                                                                                                                                    var14_11 = v0 ^ 43010920933262L;
                                                                                                                                                                    var16_12 = v0 ^ 92870875550497L;
                                                                                                                                                                    var18_13 = v0 ^ 130892811932797L;
                                                                                                                                                                    v2 = new Object[4];
                                                                                                                                                                    v2[3] = var3_3.minX;
                                                                                                                                                                    v2[2] = var2_5;
                                                                                                                                                                    v2[1] = var14_11;
                                                                                                                                                                    v2[0] = var6_4;
                                                                                                                                                                    var21_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-2082172261189063847L, (long)var4_2);
                                                                                                                                                                    v3 = new Object[4];
                                                                                                                                                                    v3[3] = var3_3.maxX;
                                                                                                                                                                    v3[2] = var2_5;
                                                                                                                                                                    v3[1] = var14_11;
                                                                                                                                                                    v3[0] = var6_4;
                                                                                                                                                                    var22_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-2082172261189063847L, (long)var4_2);
                                                                                                                                                                    v4 = new Object[6];
                                                                                                                                                                    v4[5] = var9_8;
                                                                                                                                                                    v4[4] = var3_3.minY;
                                                                                                                                                                    v4[3] = var8_7;
                                                                                                                                                                    v4[2] = var2_5;
                                                                                                                                                                    v4[1] = var7_6;
                                                                                                                                                                    v4[0] = var6_4;
                                                                                                                                                                    var23_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-2127594579605550547L, (long)var4_2);
                                                                                                                                                                    v5 = new Object[6];
                                                                                                                                                                    v5[5] = var9_8;
                                                                                                                                                                    v5[4] = var3_3.maxY;
                                                                                                                                                                    v5[3] = var8_7;
                                                                                                                                                                    v5[2] = var2_5;
                                                                                                                                                                    v5[1] = var7_6;
                                                                                                                                                                    v5[0] = var6_4;
                                                                                                                                                                    var24_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-2127594579605550547L, (long)var4_2);
                                                                                                                                                                    v6 = new Object[4];
                                                                                                                                                                    v6[3] = var3_3.minZ;
                                                                                                                                                                    v6[2] = var2_5;
                                                                                                                                                                    v6[1] = var12_10;
                                                                                                                                                                    v6[0] = var6_4;
                                                                                                                                                                    var25_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-1999312903848599604L, (long)var4_2);
                                                                                                                                                                    v7 = new Object[4];
                                                                                                                                                                    v7[3] = var3_3.maxZ;
                                                                                                                                                                    v7[2] = var2_5;
                                                                                                                                                                    v7[1] = var12_10;
                                                                                                                                                                    v7[0] = var6_4;
                                                                                                                                                                    var26_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-1999312903848599604L, (long)var4_2);
                                                                                                                                                                    var27_20 = null;
                                                                                                                                                                    var20_21 = ZkmStringPool.a("r", (long)-2190485197666277425L, (long)var4_2);
                                                                                                                                                                    
                                                                                                                                                                    v8 /* !! */  = AutoCrystal.x.C.f.a();
                                                                                                                                                                    if (var20_21 == false) break block132;
                                                                                                                                                                
                                                                                                                                                                    {
                                                                                                                                                                        if (!v8 /* !! */ ) break block133;
                                                                                                                                                                    }
                                                                                                                                                                    v11 = new Object[3];
                                                                                                                                                                    v11[2] = var10_9;
                                                                                                                                                                    v11[1] = var21_14;
                                                                                                                                                                    v11[0] = var3_3;
                                                                                                                                                                    v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-2093173983789334982L, (long)var4_2);
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                v12 = var20_21;
                                                                                                                                                                if (var4_2 >= 0L) {
                                                                                                                                                                    if (v12 == false) break block134;
                                                                                                                                                                    if (v8 /* !! */ ) break block135;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl109
                                                                                                                                                            
                                                                                                                                                                var21_14 = null;
                                                                                                                                                            }
                                                                                                                                                            v14 = new Object[3];
                                                                                                                                                            v14[2] = var10_9;
                                                                                                                                                            v14[1] = var22_15;
                                                                                                                                                            v14[0] = var3_3;
                                                                                                                                                            v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-2093173983789334982L, (long)var4_2);
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v12 = var20_21;
lbl109:
                                                                                                                                                        // 2 sources

                                                                                                                                                        if (var4_2 >= 0L) {
                                                                                                                                                            if (v12 == false) break block136;
                                                                                                                                                            if (v8 /* !! */ ) break block137;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl127
                                                                                                                                                    
                                                                                                                                                        var22_15 = null;
                                                                                                                                                    }
                                                                                                                                                    v16 = new Object[3];
                                                                                                                                                    v16[2] = var23_16;
                                                                                                                                                    v16[1] = var16_12;
                                                                                                                                                    v16[0] = var3_3;
                                                                                                                                                    v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-2147624338892126022L, (long)var4_2);
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                v12 = var20_21;
lbl127:
                                                                                                                                                // 2 sources

                                                                                                                                                if (var4_2 > 0L) {
                                                                                                                                                    if (v12 == false) break block138;
                                                                                                                                                    if (v8 /* !! */ ) break block139;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl145
                                                                                                                                            
                                                                                                                                                var23_16 = null;
                                                                                                                                            }
                                                                                                                                            v18 = new Object[3];
                                                                                                                                            v18[2] = var24_17;
                                                                                                                                            v18[1] = var16_12;
                                                                                                                                            v18[0] = var3_3;
                                                                                                                                            v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-2147624338892126022L, (long)var4_2);
                                                                                                                                        }
                                                                                                                                        
                                                                                                                                        v12 = var20_21;
lbl145:
                                                                                                                                        // 2 sources

                                                                                                                                        if (var4_2 > 0L) {
                                                                                                                                            if (v12 == false) break block140;
                                                                                                                                            if (v8 /* !! */ ) break block141;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl163
                                                                                                                                    
                                                                                                                                        var24_17 = null;
                                                                                                                                    }
                                                                                                                                    v20 = new Object[3];
                                                                                                                                    v20[2] = var18_13;
                                                                                                                                    v20[1] = var25_18;
                                                                                                                                    v20[0] = var3_3;
                                                                                                                                    v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-2174485253039916040L, (long)var4_2);
                                                                                                                                }
                                                                                                                                
                                                                                                                                v12 = var20_21;
lbl163:
                                                                                                                                // 2 sources

                                                                                                                                if (v12 == false) break block142;
                                                                                                                                if (v8 /* !! */ ) break block143;
                                                                                                                            
                                                                                                                                var25_18 = null;
                                                                                                                            }
                                                                                                                            v22 = new Object[3];
                                                                                                                            v22[2] = var18_13;
                                                                                                                            v22[1] = var26_19;
                                                                                                                            v22[0] = var3_3;
                                                                                                                            v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-2174485253039916040L, (long)var4_2);
                                                                                                                        }
                                                                                                                        if (!v8 /* !! */ ) {
                                                                                                                            var26_19 = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var28_22 = null;
                                                                                                                    
                                                                                                                    v23 = var21_14;
                                                                                                                    if (var20_21 == false) break block144;
                                                                                                                    if (v23 == null) break block145;
                                                                                                                
                                                                                                                    v23 = var21_14;
                                                                                                                }
                                                                                                                var28_22 = v23;
                                                                                                                var27_20 = Direction.WEST;
                                                                                                            }
                                                                                                            
                                                                                                            v25 = var22_15;
                                                                                                            if (var20_21 == false) break block146;
                                                                                                        
                                                                                                            {
                                                                                                                if (v25 == null) break block147;
                                                                                                                if (var4_2 < 0L) break block148;
                                                                                                                v32 = var28_22;
                                                                                                            }
                                                                                                            if (var4_2 < 0L) break block161;
                                                                                                            if (v32 == null) break block162;
                                                                                                            v25 = var6_4;
                                                                                                            v33 = var20_21;
                                                                                                            if (var4_2 < 0L) ** GOTO lbl235
                                                                                                            if (v33 == false) break block146;
                                                                                                            if (!(v25.distanceTo((Vec3)var22_15) < var6_4.distanceTo((Vec3)var28_22))) break block147;
                                                                                                        }
                                                                                                        v32 = var22_15;
                                                                                                    }
                                                                                                    var28_22 = v32;
                                                                                                }
                                                                                                var27_20 = Direction.EAST;
                                                                                            }
                                                                                            v25 = var23_16;
                                                                                        }
                                                                                        
                                                                                        v33 = var20_21;
lbl235:
                                                                                        // 2 sources

                                                                                        if (v33 == false) break block149;
                                                                                    
                                                                                        {
                                                                                            if (v25 == null) break block150;
                                                                                            if (var4_2 < 0L) break block151;
                                                                                            v40 = var28_22;
                                                                                        }
                                                                                        if (var20_21 == false || var4_2 < 0L) break block163;
                                                                                        if (v40 == null) break block164;
                                                                                        v25 = var6_4;
                                                                                        v41 = var20_21;
                                                                                        if (var4_2 <= 0L) ** GOTO lbl275
                                                                                        if (v41 == false) break block149;
                                                                                        if (!(v25.distanceTo((Vec3)var23_16) < var6_4.distanceTo((Vec3)var28_22))) break block150;
                                                                                    }
                                                                                    v40 = var23_16;
                                                                                }
                                                                                var28_22 = v40;
                                                                            }
                                                                            var27_20 = Direction.DOWN;
                                                                        }
                                                                        v25 = var24_17;
                                                                    }
                                                                    
                                                                    v41 = var20_21;
lbl275:
                                                                    // 2 sources

                                                                    if (v41 == false) break block152;
                                                                
                                                                    {
                                                                        if (v25 == null) break block153;
                                                                        if (var4_2 <= 0L) break block154;
                                                                        v48 = var28_22;
                                                                    }
                                                                    if (var20_21 == false || var4_2 <= 0L) break block165;
                                                                    if (v48 == null) break block166;
                                                                    v25 = var6_4;
                                                                    v49 = var20_21;
                                                                    if (var4_2 < 0L) ** GOTO lbl315
                                                                    if (v49 == false) break block152;
                                                                    if (!(v25.distanceTo((Vec3)var24_17) < var6_4.distanceTo((Vec3)var28_22))) break block153;
                                                                }
                                                                v48 = var24_17;
                                                            }
                                                            var28_22 = v48;
                                                        }
                                                        var27_20 = Direction.UP;
                                                    }
                                                    v25 = var25_18;
                                                }
                                                
                                                v49 = var20_21;
lbl315:
                                                // 2 sources

                                                if (v49 == false) break block155;
                                            
                                                {
                                                    if (v25 == null) break block156;
                                                    if (var4_2 <= 0L) break block157;
                                                    v56 = var28_22;
                                                }
                                                if (var20_21 == false || var4_2 < 0L) break block167;
                                                if (v56 == null) break block168;
                                                v25 = var6_4;
                                                v57 = var20_21;
                                                if (var4_2 <= 0L) ** GOTO lbl355
                                                if (v57 == false) break block155;
                                                if (!(v25.distanceTo((Vec3)var25_18) < var6_4.distanceTo((Vec3)var28_22))) break block156;
                                            }
                                            v56 = var25_18;
                                        }
                                        var28_22 = v56;
                                    }
                                    var27_20 = Direction.NORTH;
                                }
                                v25 = var26_19;
                            }
                            
                            v57 = var20_21;
lbl355:
                            // 2 sources

                            if (v57 == false) break block158;
                        
                            {
                                if (v25 == null) break block159;
                                if (var4_2 < 0L) break block160;
                                v64 = var28_22;
                            }
                            if (var20_21 == false || var4_2 < 0L) break block169;
                            if (v64 == null) break block170;
                            v65 = var6_4;
                            if (!(v65.distanceTo((Vec3)var26_19) < var6_4.distanceTo((Vec3)var28_22))) break block159;
                        }
                        v64 = var26_19;
                    }
                    var28_22 = v64;
                }
                var27_20 = Direction.SOUTH;
            }
            v25 = var28_22;
        }
        return Pair.of((Object)v25, (Object)var27_20);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 c(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        long l;
        Vec3 vec3;
        block14: {
            double d6;
            double d7;
            CallSite callSite;
            block12: {
                double d8;
                block13: {
                    vec3 = (Vec3)objectArray[0];
                    l = (Long)objectArray[1];
                    Vec3 vec32 = (Vec3)objectArray[2];
                    d8 = (Double)objectArray[3];
                    l = a ^ l;
                    d5 = vec32.x() - vec3.x();
                    callSite = ZkmStringPool.a("r", (long)-6522141546320895190L, (long)l);
                    d4 = vec32.y() - vec3.y();
                    d3 = vec32.z() - vec3.z();
                    
                    d7 = d5 * d5;
                    d6 = 1.0E-7f;
                    if (callSite == false) break block12;
                
                    {
                        if (!(d7 < d6)) break block13;
                        return null;
                    }
                }
                d7 = d8 - vec3.x();
                d6 = d5;
            }
            d2 = d7 / d6;
            
            double d9 = d2 - 0.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (l < 0L || callSite == false) break block14;
        
            {
                if (d < 0) return null;
            }
            double d10 = d2 - 1.0;
            d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
        }
        
        if (d > 0) return null;
        Vec3 vec33 = new Vec3(vec3.x() + d5 * d2, vec3.y() + d4 * d2, vec3.z() + d3 * d2);
        return vec33;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 d(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        long l;
        Vec3 vec3;
        block14: {
            double d6;
            double d7;
            CallSite callSite;
            int n;
            block12: {
                double d8;
                block13: {
                    vec3 = (Vec3)objectArray[0];
                    int n2 = (Integer)objectArray[1];
                    Vec3 vec32 = (Vec3)objectArray[2];
                    int n3 = (Integer)objectArray[3];
                    d8 = (Double)objectArray[4];
                    n = (Integer)objectArray[5];
                    l = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n << 48 >>> 48) ^ a;
                    d5 = vec32.x() - vec3.x();
                    d4 = vec32.y() - vec3.y();
                    callSite = ZkmStringPool.a("r", (long)-1558615902605639401L, (long)l);
                    d3 = vec32.z() - vec3.z();
                    
                    d7 = d4 * d4;
                    d6 = 1.0E-7f;
                    if (callSite != false) break block12;
                
                    {
                        if (!(d7 < d6)) break block13;
                        return null;
                    }
                }
                d7 = d8 - vec3.y();
                d6 = d4;
            }
            d2 = d7 / d6;
            
            double d9 = d2 - 0.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (n <= 0 || callSite != false) break block14;
        
            {
                if (d < 0) return null;
            }
            double d10 = d2 - 1.0;
            d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
        }
        
        if (d > 0) return null;
        Vec3 vec33 = new Vec3(vec3.x() + d5 * d2, vec3.y() + d4 * d2, vec3.z() + d3 * d2);
        return vec33;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 e(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        long l;
        Vec3 vec3;
        block14: {
            double d6;
            double d7;
            CallSite callSite;
            block12: {
                double d8;
                block13: {
                    vec3 = (Vec3)objectArray[0];
                    l = (Long)objectArray[1];
                    Vec3 vec32 = (Vec3)objectArray[2];
                    d8 = (Double)objectArray[3];
                    l = a ^ l;
                    d5 = vec32.x() - vec3.x();
                    callSite = ZkmStringPool.a("r", (long)218035538869437776L, (long)l);
                    d4 = vec32.y() - vec3.y();
                    d3 = vec32.z() - vec3.z();
                    
                    d7 = d3 * d3;
                    d6 = 1.0E-7f;
                    if (callSite == false) break block12;
                
                    {
                        if (!(d7 < d6)) break block13;
                        return null;
                    }
                }
                d7 = d8 - vec3.z();
                d6 = d3;
            }
            d2 = d7 / d6;
            
            double d9 = d2 - 0.0;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (l <= 0L || callSite == false) break block14;
        
            {
                if (d < 0) return null;
            }
            double d10 = d2 - 1.0;
            d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
        }
        
        if (d > 0) return null;
        Vec3 vec33 = new Vec3(vec3.x() + d5 * d2, vec3.y() + d4 * d2, vec3.z() + d3 * d2);
        return vec33;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block25: {
            block24: {
                block23: {
                    block22: {
                        var4_2 = (AABB)var1_1[0];
                        var5_3 = (Vec3)var1_1[1];
                        var2_4 = (Long)var1_1[2];
                        var2_4 = ClientComponent55.a ^ var2_4;
                        var6_5 = ZkmStringPool.a("r", (long)-2359913488293448586L, (long)var2_4);
                        
                        v0 = var5_3;
                        if (var6_5 != false) break block22;
                        if (v0 == null) return (boolean)0;
                    
                        v0 = var5_3;
                    }
                    
                    cfr_temp_0 = v0.y() - var4_2.minY;
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v3 = var6_5;
                    if (var2_4 >= 0L) {
                        if (v3 != false) break block23;
                    }
                    ** GOTO lbl35
                
                    {
                        if (v2 < 0) return (boolean)0;
                    }
                    cfr_temp_1 = var5_3.y() - var4_2.maxY;
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v3 = var6_5;
lbl35:
                // 2 sources

                if (var2_4 >= 0L) {
                    if (v3 != false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (v2 > 0) return (boolean)0;
                }
                cfr_temp_2 = var5_3.z() - var4_2.minZ;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_5;
lbl50:
            // 2 sources

            if (var2_4 > 0L) {
                if (v3 != false) break block25;
            }
            ** GOTO lbl65
        
            {
                if (v2 < 0) return (boolean)0;
            }
            cfr_temp_3 = var5_3.z() - var4_2.maxZ;
            v2 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
        }
        
        v3 = var6_5;
lbl65:
        // 2 sources

        if (v3 != false) return (boolean)v2;
        if (v2 > 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] var1_1) {
        block25: {
            block24: {
                block23: {
                    block22: {
                        var2_2 = (AABB)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        var5_4 = (Vec3)var1_1[2];
                        var3_3 = ClientComponent55.a ^ var3_3;
                        var6_5 = ZkmStringPool.a("r", (long)5892073815286233741L, (long)var3_3);
                        
                        v0 = var5_4;
                        if (var6_5 != false) break block22;
                        if (v0 == null) return (boolean)0;
                    
                        v0 = var5_4;
                    }
                    
                    cfr_temp_0 = v0.x() - var2_2.minX;
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v3 = var6_5;
                    if (var3_3 >= 0L) {
                        if (v3 != false) break block23;
                    }
                    ** GOTO lbl35
                
                    {
                        if (v2 < 0) return (boolean)0;
                    }
                    cfr_temp_1 = var5_4.x() - var2_2.maxX;
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v3 = var6_5;
lbl35:
                // 2 sources

                if (var3_3 >= 0L) {
                    if (v3 != false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (v2 > 0) return (boolean)0;
                }
                cfr_temp_2 = var5_4.z() - var2_2.minZ;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_5;
lbl50:
            // 2 sources

            if (var3_3 > 0L) {
                if (v3 != false) break block25;
            }
            ** GOTO lbl65
        
            {
                if (v2 < 0) return (boolean)0;
            }
            cfr_temp_3 = var5_4.z() - var2_2.maxZ;
            v2 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
        }
        
        v3 = var6_5;
lbl65:
        // 2 sources

        if (v3 != false) return (boolean)v2;
        if (v2 > 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] var1_1) {
        block25: {
            block24: {
                block23: {
                    block22: {
                        var2_2 = (AABB)var1_1[0];
                        var5_3 = (Vec3)var1_1[1];
                        var3_4 = (Long)var1_1[2];
                        var3_4 = ClientComponent55.a ^ var3_4;
                        var6_5 = ZkmStringPool.a("r", (long)6240012806587366865L, (long)var3_4);
                        
                        v0 = var5_3;
                        if (var6_5 != false) break block22;
                        if (v0 == null) return (boolean)0;
                    
                        v0 = var5_3;
                    }
                    
                    cfr_temp_0 = v0.x() - var2_2.minX;
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v3 = var6_5;
                    if (var3_4 >= 0L) {
                        if (v3 != false) break block23;
                    }
                    ** GOTO lbl35
                
                    {
                        if (v2 < 0) return (boolean)0;
                    }
                    cfr_temp_1 = var5_3.x() - var2_2.maxX;
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v3 = var6_5;
lbl35:
                // 2 sources

                if (var3_4 > 0L) {
                    if (v3 != false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (v2 > 0) return (boolean)0;
                }
                cfr_temp_2 = var5_3.y() - var2_2.minY;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_5;
lbl50:
            // 2 sources

            if (var3_4 > 0L) {
                if (v3 != false) break block25;
            }
            ** GOTO lbl65
        
            {
                if (v2 < 0) return (boolean)0;
            }
            cfr_temp_3 = var5_3.y() - var2_2.maxY;
            v2 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
        }
        
        v3 = var6_5;
lbl65:
        // 2 sources

        if (v3 != false) return (boolean)v2;
        if (v2 > 0) return (boolean)0;
        return (boolean)1;
    
    }

    private Vec3 f(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = ((Float)objectArray[1]).floatValue();
        float f3 = f * ((float)Math.PI / 180);
        float f4 = -f2 * ((float)Math.PI / 180);
        float f5 = Mth.cos((double)f4);
        float f6 = Mth.sin((double)f4);
        float f7 = Mth.cos((double)f3);
        float f8 = Mth.sin((double)f3);
        return new Vec3((double)(f6 * f7), (double)(-f8), (double)(f5 * f7));
    }
}

