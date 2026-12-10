/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent90
implements MinecraftAccessor {
    private static final long a = 31978101309964L;

    public static Vec3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x281D3CD641E8L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = vec3;
        return ClientComponent90.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 b(Object[] var0) {
        block88: {
            var1_1 = (Vec3)var0[0];
            var3_2 = (Long)var0[1];
            var2_3 = (Integer)var0[2];
            var5_4 = (var3_2 = ClientComponent90.a ^ var3_2) ^ 108686075448747L;
            var8_5 = var1_1.x;
            var10_6 = var1_1.z;
            var7_7 = ZkmStringPool.a("r", (long)-3578475256763150159L, (long)var3_2);
            
            v0 = ClientComponent90.l.player.onGround();
            if (!v0) break block88;
            ** GOTO lbl17
        
            if (v2) break block88;
            var12_8 = 0.05;
            while (var8_5 != 0.0) {
                block89: {
                    
                    
                    v4 = new Object[4];
                    v4[3] = var2_3;
                    v4[2] = 0.0;
                    v4[1] = var5_4;
                    v4[0] = var8_5;
                    v5 = ClientComponent90.c(v4);
                
                    if (!v5) break;
                    ** GOTO lbl43
                
                    var8_5 = 0.0;
                    continue;
                }
                
                cfr_temp_1 = var8_5 - 0.0;
                v14 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
            
                if (v14 > 0) {
                    var8_5 -= var12_8;
                    continue;
                }
                var8_5 += var12_8;
            }
            while (true) {
                block90: {
                    if (var10_6 == 0.0) break;
                    {
                        catch (MatchException v16) {
                            
                            throw ZkmStringPool.a("r", (Object)v16, (long)-3503597473670735760L, (long)var3_2);
                        
                        }
                    }
                    
                    v18 = new Object[4];
                    v18[3] = var2_3;
                    v18[2] = var10_6;
                    v18[1] = var5_4;
                    v18[0] = 0.0;
                    v19 = ClientComponent90.c(v18);
                    if (!v19) break;
                    ** GOTO lbl105
                
                    var10_6 = 0.0;
                    continue;
                }
                
                cfr_temp_3 = var10_6 - 0.0;
                v27 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
            
                if (v27 > 0) {
                    var10_6 -= var12_8;
                    continue;
                }
                var10_6 += var12_8;
            }
            while (true) {
                block92: {
                    block91: {
                        
                        if (var8_5 == 0.0) break;
                        cfr_temp_4 = var10_6 - 0.0;
                        v29 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        ** GOTO lbl151
                    
                        
                        
                        if (!v33) break;
                    
                        v36 = var8_5 == var12_8 ? 0 : (var8_5 < var12_8 ? -1 : 1);
                    
                        
                        
                        if (v36 < 0) {
                        }
                        ** GOTO lbl200
                    
                        cfr_temp_5 = var8_5 - -var12_8;
                        v39 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                        ** GOTO lbl192
                    
                        var8_5 = 0.0;
                        
                        break block91;
lbl200:
                        // 2 sources

                        v42 = var8_5;
                        v43 = 0.0;
                        ** GOTO lbl206
                    
                        if (v45 <= 0) ** GOTO lbl215
                        var8_5 -= var12_8;
                        
                        break block91;
lbl215:
                        // 1 sources

                        v47 = var8_5;
                        v48 = var12_8;
                    
                        var8_5 = v47 + v48;
                    }
                    
                    if ((var10_6 == var12_8 ? 0 : (var10_6 < var12_8 ? -1 : 1)) >= 0) break block92;
                    ** GOTO lbl228
                
                    var10_6 = 0.0;
                    continue;
                }
                
                cfr_temp_8 = var10_6 - 0.0;
                v54 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 > 0.0 ? 1 : -1);
            
                if (v54 > 0) {
                    var10_6 -= var12_8;
                    continue;
                }
                var10_6 += var12_8;
            }
        }
        return new Vec3(var8_5, var1_1.y, var10_6);
    }

    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x5BBC39A5CF0BL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = n;
        return ClientComponent90.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Vec3 vec3;
        block15: {
            boolean bl;
            CallSite callSite;
            long l;
            block14: {
                long l2;
                int n;
                boolean bl2;
                block12: {
                    block13: {
                        int n2 = (Integer)objectArray[0];
                        l = (Long)objectArray[1];
                        bl2 = ((Integer)objectArray[2]).intValue();
                        long l3 = l = a ^ l;
                        long l4 = l3 ^ 0x403456A0736AL;
                        long l5 = l3 ^ 0x2CD825EA850FL;
                        n = (int)(l5 >>> 32);
                        l2 = l5 << 32 >>> 32;
                        vec3 = ClientComponent90.l.player.position();
                        callSite = ZkmStringPool.a("r", (long)5321812980596152125L, (long)l);
                        Vec3 vec32 = new Vec3(ClientComponent90.l.player.getX() - ClientComponent90.l.player.xo, ClientComponent90.l.player.getY() - ClientComponent90.l.player.yo, ClientComponent90.l.player.getZ() - ClientComponent90.l.player.zo);
                        vec3 = vec3.add(vec32.scale((double)n2));
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        bl = ClientComponent90.e(objectArray2);
                        if (callSite != false) break block12;
                    
                        {
                            if (bl) break block13;
                            return false;
                        }
                    }
                    bl = bl2;
                }
                
                if (callSite != false) break block14;
            
                {
                    if (bl <= false) break block15;
                }
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = (double)bl2;
                objectArray3[4] = vec3.y;
                objectArray3[3] = l2;
                objectArray3[2] = vec3.z;
                objectArray3[1] = n;
                objectArray3[0] = vec3.x;
                bl = ClientComponent90.d(objectArray3);
            }
            
            if (callSite != false) return bl;
            if (bl) return false;
            return true;
        
        }
        BlockPos blockPos = BlockPos.containing((double)vec3.x, (double)(vec3.y - 0.01), (double)vec3.z);
        return ClientComponent90.l.level.getBlockState(blockPos).getCollisionShape((BlockGetter)ClientComponent90.l.level, blockPos).isEmpty();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            long l2;
            int n;
            boolean bl2;
            double d;
            double d2;
            block8: {
                d2 = (Double)objectArray[0];
                l = (Long)objectArray[1];
                d = (Double)objectArray[2];
                bl2 = ((Integer)objectArray[3]).intValue();
                long l3 = (l = a ^ l) ^ 0x172A3BCD24L;
                n = (int)(l3 >>> 32);
                l2 = l3 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)140117890512609046L, (long)l);
                
                bl = bl2;
                if (callSite != false) break block7;
            
                if (bl > false) break block8;
                return ClientComponent90.l.level.noCollision((Entity)ClientComponent90.l.player, ClientComponent90.l.player.getBoundingBox().inflate(-0.15, 0.0, -0.15).move(d2, -1.0, d));
            }
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = (double)bl2;
            objectArray2[4] = ClientComponent90.l.player.getY();
            objectArray2[3] = l2;
            objectArray2[2] = ClientComponent90.l.player.getZ() + d;
            objectArray2[1] = n;
            objectArray2[0] = ClientComponent90.l.player.getX() + d2;
            bl = ClientComponent90.d(objectArray2);
        }
        
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    public static boolean d(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                double d = (Double)objectArray[0];
                int n = (Integer)objectArray[1];
                double d2 = (Double)objectArray[2];
                long l = (Long)objectArray[3];
                double d3 = (Double)objectArray[4];
                double d4 = (Double)objectArray[5];
                long l2 = ((long)n << 32 | l << 32 >>> 32) ^ a;
                AABB aABB = ClientComponent90.l.player.getBoundingBox();
                CallSite callSite = ZkmStringPool.a("r", (long)5629133572300627162L, (long)l2);
                double d5 = aABB.getXsize() / 2.0;
                double d6 = aABB.getZsize() / 2.0;
                AABB aABB2 = new AABB(d - d5, d3 - d4, d2 - d6, d + d5, d3 + 0.001, d2 + d6).inflate(-0.15, 0.0, -0.15);
                
                bl = ClientComponent90.l.level.noCollision((Entity)ClientComponent90.l.player, aABB2);
                if (callSite == false) break block2;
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
    private static boolean e(Object[] objectArray) {
        double d;
        block21: {
            CallSite callSite;
            long l;
            block19: {
                double d2;
                block20: {
                    int n;
                    block17: {
                        block18: {
                            l = (Long)objectArray[0];
                            l = a ^ l;
                            callSite = ZkmStringPool.a("r", (long)-5135021029600401829L, (long)l);
                            
                            n = ClientComponent90.l.player.onGround();
                            if (callSite != false) break block17;
                        
                            if (n == 0) break block18;
                            return true;
                        }
                        
                        double d3 = ClientComponent90.l.player.getDeltaMovement().y - 0.0;
                        n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    
                    }
                    
                    if (n > 0) {
                        return false;
                    }
                
                    d2 = ClientComponent90.l.player.maxUpStep();
                    
                    double d4 = d2 - 0.0;
                    d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                    if (callSite != false) break block19;
                
                    if (d > 0) break block20;
                    return false;
                }
                d = (double)ClientComponent90.l.level.noCollision((Entity)ClientComponent90.l.player, ClientComponent90.l.player.getBoundingBox().move(0.0, -d2, 0.0));
            }
            
            if (callSite != false) return (boolean)d;
            if (d != false) break block21;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }
}

