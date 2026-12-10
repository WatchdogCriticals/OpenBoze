/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent47;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.VectorHelper6;
import dev.boze.client.utils.access.ClientAccessor20;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent57
implements ClientAccessor20,
MinecraftAccessor {
    private final AutoCrystal a;
    private final ClientComponent47 b;
    private static final long c = 44866174461340L;

    public ClientComponent57(AutoCrystal autoCrystal, ClientComponent47 clientComponent47) {
        this.a = autoCrystal;
        this.b = clientComponent47;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public BlockHitResult a(Object[] var1_1) {
        block59: {
            block57: {
                block58: {
                    block55: {
                        block56: {
                            block54: {
                                block52: {
                                    block53: {
                                        block51: {
                                            block49: {
                                                block50: {
                                                    var4_2 = (BlockPos)var1_1[0];
                                                    var2_3 = (Long)var1_1[1];
                                                    v0 = var2_3;
                                                    var5_4 = v0 ^ 26135668548126L;
                                                    var7_5 = v0 ^ 47254287234207L;
                                                    v1 = new Object[2];
                                                    v1[1] = var7_5;
                                                    v1[0] = var4_2;
                                                    var10_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-4514761418036786818L, (long)var2_3);
                                                    var9_7 = ZkmStringPool.a("r", (long)-4487093990983563284L, (long)var2_3);
                                                    
                                                    v2 = var10_6.isEmpty();
                                                    if (var9_7 == false) break block49;
                                                    if (v2 != 0) break block50;
                                                
                                                    v4 = new Object[3];
                                                    v4[2] = var5_4;
                                                    v4[1] = var10_6;
                                                    v4[0] = var4_2;
                                                    var11_8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-4432394051894438323L, (long)var2_3);
                                                    
                                                    if (var11_8 != null) {
                                                        return var11_8;
                                                    }
                                                
                                                }
                                                v2 = var4_2.getY();
                                            }
                                            
                                            v6 /* !! */  = var9_7;
                                            if (var2_3 > 0L) {
                                                if (v6 /* !! */  == false) break block51;
                                            }
                                            ** GOTO lbl48
                                        
                                            {
                                                v6 /* !! */  = (CallSite)(ClientComponent57.l.level.getMaxY() - 1);
lbl48:
                                                // 2 sources

                                                v2 = v2 == v6 /* !! */  ? 1 : 0;
                                            }
                                        }
                                        var11_9 = v2;
                                        var12_10 = new AABB(var4_2);
                                        var13_11 = ClientComponent57.l.player.position();
                                        var14_12 = var13_11.add(0.0, (double)ClientComponent57.l.player.getEyeHeight(ClientComponent57.l.player.getPose()), 0.0);
                                        v9 = new Object[2];
                                        v9[1] = var14_12;
                                        v9[0] = var12_10;
                                        var15_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-4417596896156033658L, (long)var2_3);
                                        var16_14 = var14_12.distanceTo((Vec3)var15_13);
                                        
                                        cfr_temp_0 = var16_14 - (double)this.a.G.b.a(new Object[0]).floatValue();
                                        v10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                        if (var9_7 == false) break block52;
                                    
                                        {
                                            if (v10 <= 0) break block53;
                                            return null;
                                        }
                                    }
                                    
                                    cfr_temp_1 = var16_14 - (double)this.a.G.c.a(new Object[0]).floatValue();
                                    v10 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                
                                }
                                if (v10 <= 0) break block55;
                                var18_15 = ClientComponent57.l.level.clip(new ClipContext(var14_12, (Vec3)var15_13, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ClientComponent57.l.player));
                                
                                v14 = var18_15;
                                v15 = var9_7;
                                if (var2_3 >= 0L) {
                                    if (v15 == false) break block54;
                                    if (v14 == null) break block55;
                                }
                                ** GOTO lbl96
                            
                                v14 = var18_15;
                            }
                            
                            if (var2_3 < 0L) break block56;
                            v15 = var9_7;
lbl96:
                            // 2 sources

                            if (v15 == false) break block56;
                        
                            {
                                if (v14.getType() != HitResult.Type.BLOCK) break block55;
                            }
                            v14 = var18_15;
                        }
                        
                        if (!v14.getBlockPos().equals((Object)var4_2)) {
                            return null;
                        }
                    
                    }
                    var18_15 = Direction.getApproximateNearest((double)(var14_12.x - var15_13.x), (double)(var14_12.y - var15_13.y), (double)(var14_12.z - var15_13.z));
                    
                    v20 = var11_9;
                    if (var2_3 <= 0L || var9_7 == false) break block57;
                
                    {
                        if (v20 == 0) break block58;
                        ** if (var18_15 != Direction.UP) goto lbl132
                    }
lbl-1000:
                    // 1 sources

                    {
                        var18_15 = Direction.DOWN;
                    }
                }
                v20 = (int)this.b.f.a().booleanValue();
            }
            
            if (v20 == 0) return new BlockHitResult((Vec3)var15_13, (Direction)var18_15, var4_2, var12_10.contains(var14_12));
        
            {
                v28 = var18_15;
                if (var9_7 == false) break block59;
                if (v28 == Direction.DOWN) return new BlockHitResult((Vec3)var15_13, (Direction)var18_15, var4_2, var12_10.contains(var14_12));
            }
            v28 = Direction.UP;
        }
        var18_15 = v28;
        return new BlockHitResult((Vec3)var15_13, (Direction)var18_15, var4_2, var12_10.contains(var14_12));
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
        long l2 = (l = c ^ l) ^ 0x10272555B911L;
        HashSet<Direction> hashSet = new HashSet<Direction>();
        CallSite callSite = ZkmStringPool.a("r", (long)-3409583704423547929L, (long)l);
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
                        if (l < 0L) break block6;
                        if (callSite2 != false) break block7;
                    
                        {
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = (boolean)this.b.f.a();
                            objectArray2[2] = direction;
                            objectArray2[1] = l2;
                            objectArray2[0] = blockPos;
                            if (!ClientComponent89.a.l(objectArray2)) break block8;
                        }
                        hashSet.add(direction);
                    }
                    ++n2;
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
        return hashSet;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHitResult b(Object[] var1_1) {
        var5_2 = (BlockPos)var1_1[0];
        var2_3 = (Set)var1_1[1];
        var3_4 = (Long)var1_1[2];
        v0 = var3_4 = ClientComponent57.c ^ var3_4;
        var6_5 = v0 ^ 39534813343932L;
        var8_6 = v0 ^ 102492833828939L;
        var10_7 = v0 ^ 94668017986631L;
        var13_8 = new Vec3((double)var5_2.getX() + 0.5, (double)var5_2.getY() + 1.0, (double)var5_2.getZ() + 0.5);
        var14_9 = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(var13_8);
        var12_10 = ZkmStringPool.a("r", (long)-8775091513018564498L, (long)var3_4);
        var15_11 = null;
        var16_12 = 1.7976931348623157E308;
        var18_13 = new AABB(var5_2);
        var19_14 = ClientComponent57.l.player.position();
        var20_15 = var19_14.add(0.0, (double)ClientComponent57.l.player.getEyeHeight(ClientComponent57.l.player.getPose()), 0.0);
        var21_16 = var2_3.iterator();
        block47: while (true) {
            v1 = var21_16.hasNext();
            block48: while (v1 != 0) {
                v2 = (BlockHitResult)var21_16.next();
                do {
                    var22_17 = (Direction)v2;
                    v3 = new Object[4];
                    v3[3] = 0.05;
                    v3[2] = var22_17;
                    v3[1] = var8_6;
                    v3[0] = var5_2;
                    var24_19 = var23_18 = VectorHelper6.a(v3);
                    var25_20 = var24_19.length;
                    var26_21 = 0;
                    block50: while (true) {
                        v4 = var26_21;
                        v5 /* !! */  = var25_20;
                        while (v4 < v5 /* !! */ ) {
                            block66: {
                                block60: {
                                    block68: {
                                        block67: {
                                            block64: {
                                                block65: {
                                                    block63: {
                                                        block62: {
                                                            block61: {
                                                                block59: {
                                                                    var27_22 = var24_19[var26_21];
                                                                    var28_23 = var20_15.distanceTo(var27_22);
                                                                    cfr_temp_0 = var28_23 - (double)this.a.G.b.a(new Object[0]).floatValue();
                                                                    v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                    if (var12_10 == false) continue block48;
                                                                    
                                                                    v5 /* !! */  = (int)var12_10;
                                                                    if (var3_4 <= 0L) continue;
                                                                    if (var3_4 > 0L) {
                                                                        if (v5 /* !! */  == 0) break block59;
                                                                    }
                                                                    ** GOTO lbl64
                                                                
                                                                    {
                                                                        if (v1 > 0) break block60;
                                                                    }
                                                                    v9 = this.b.f.a();
                                                                }
                                                                
                                                                v10 = var12_10;
lbl64:
                                                                // 2 sources

                                                                if (v10 == false) break block61;
                                                            
                                                                {
                                                                    if (v9) break block62;
                                                                }
                                                                cfr_temp_1 = var28_23 - (double)this.a.G.c.a(new Object[0]).floatValue();
                                                                v9 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                            }
                                                            if (v9 <= 0) break block64;
                                                        }
                                                        var30_24 /* !! */  = ClientComponent57.l.level.clip(new ClipContext(var20_15, var27_22, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ClientComponent57.l.player));
                                                        
                                                        v13 = var30_24 /* !! */ ;
                                                        v14 = var12_10;
                                                        if (var3_4 >= 0L) {
                                                            if (v14 == false) break block63;
                                                            if (v13 == null) break block64;
                                                        }
                                                        ** GOTO lbl93
                                                    
                                                        v13 = var30_24 /* !! */ ;
                                                    }
                                                    
                                                    if (var3_4 < 0L) break block65;
                                                    v14 = var12_10;
lbl93:
                                                    // 2 sources

                                                    if (v14 == false) break block65;
                                                
                                                    {
                                                        if (v13.getType() != HitResult.Type.BLOCK) break block64;
                                                    }
                                                    v13 = var30_24 /* !! */ ;
                                                }
                                                
                                                v18 /* !! */  = v13.getBlockPos().equals((Object)var5_2);
                                                if (var3_4 >= 0L) {
                                                    if (v18 /* !! */ ) break block64;
                                                    v18 /* !! */  = var12_10;
                                                }
                                                if (v18 /* !! */ ) break block60;
                                            
                                            }
                                            v20 = new Object[4];
                                            v20[3] = var27_22;
                                            v20[2] = var6_5;
                                            v20[1] = var19_14;
                                            v20[0] = var14_9;
                                            var30_24 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-8738620413056295446L, (long)var3_4);
                                            
                                            
                                            if (var30_24 /* !! */  == null) break block60;
                                        
                                        
                                            {
                                                if (var30_24 /* !! */ .getFirst() == null) break block60;
                                            }
                                            if (var30_24 /* !! */ .getSecond() == null) break block60;
                                            var31_25 = var20_15.distanceTo((Vec3)var30_24 /* !! */ .getFirst());
                                            
                                            v25 = var12_10;
                                            if (var3_4 <= 0L) continue block50;
                                            if (v25 == false) break block66;
                                        
                                            {
                                                if (!(var31_25 < var16_12)) break block60;
                                                cfr_temp_2 = var31_25 - (double)this.a.F.b.a(new Object[0]).floatValue();
                                                v31 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                if (var3_4 < 0L) break block67;
                                            }
                                            if (v31 > 0) break block60;
                                            cfr_temp_3 = var31_25 - (double)this.a.F.c.a(new Object[0]).floatValue();
                                            v31 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                        }
                                        
                                        if (var3_4 >= 0L) {
                                            if (v31 <= 0) break block68;
                                            v32 = new Object[3];
                                            v32[2] = (Vec3)var30_24 /* !! */ .getFirst();
                                            v32[1] = var20_15;
                                            v32[0] = var10_7;
                                            v31 = (double)ClientComponent151.c(v32);
                                        }
                                        if (v31 == false) break block60;
                                    
                                    }
                                    var15_11 = new BlockHitResult(var27_22, var22_17, var5_2, var18_13.contains(var20_15));
                                    var16_12 = var31_25;
                                }
                                ++var26_21;
                            }
                            v25 = var12_10;
                            if (v25 != false) continue block50;
                        }
                        break;
                    }
                    v1 = var12_10;
                    if (var3_4 < 0L) continue block48;
                    if (v1 != 0) continue block47;
                    v2 = var15_11;
                } while (var3_4 < 0L);
            }
            break;
        }
        return v2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Vec3 a(Object[] var1_1) {
        block39: {
            block42: {
                block41: {
                    block40: {
                        block38: {
                            block36: {
                                block37: {
                                    block35: {
                                        var3_2 = (Long)var1_1[0];
                                        var2_3 = (Vec3)var1_1[1];
                                        var5_4 = var3_2 ^ 126686947134294L;
                                        var8_5 = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(var2_3);
                                        var7_6 = ZkmStringPool.a("r", (long)-6827842200948323721L, (long)var3_2);
                                        var9_7 = ClientComponent57.l.player.position();
                                        var10_8 = var9_7.add(0.0, (double)ClientComponent57.l.player.getEyeHeight(ClientComponent57.l.player.getPose()), 0.0);
                                        var11_9 = var10_8.distanceTo(var2_3);
                                        
                                        cfr_temp_0 = var11_9 - (double)this.a.F.b.a(new Object[0]).floatValue();
                                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        if (var7_6 != false) break block35;
                                    
                                        {
                                            if (v0 > 0) break block36;
                                        }
                                        cfr_temp_1 = var11_9 - (double)this.a.F.c.a(new Object[0]).floatValue();
                                        v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                    }
                                    
                                    if (var3_2 <= 0L || var7_6 != false) break block37;
                                
                                    {
                                        if (v0 <= 0) ** GOTO lbl48
                                        v6 = var10_8;
                                    }
                                    v7 = new Object[3];
                                    v7[2] = var2_3;
                                    v7[1] = v6;
                                    v7[0] = var5_4;
                                    v0 = (double)ClientComponent151.c(v7);
                                }
                                
                                if (v0 == false) break block36;
lbl48:
                                // 2 sources

                                return var2_3;
                            
                            }
                            v9 = new Object[2];
                            v9[1] = var9_7.add(0.0, (double)ClientComponent57.l.player.getEyeHeight(ClientComponent57.l.player.getPose()), 0.0);
                            v9[0] = var8_5;
                            var13_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-6763684066497184491L, (long)var3_2);
                            var14_11 = var10_8.distanceTo((Vec3)var13_10);
                            
                            cfr_temp_2 = var14_11 - (double)this.a.F.b.a(new Object[0]).floatValue();
                            v10 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                            v11 = var7_6;
                            if (var3_2 >= 0L) {
                                if (v11 != false) break block38;
                            }
                            ** GOTO lbl76
                        
                            {
                                if (v10 > 0) break block39;
                            }
                            cfr_temp_3 = var14_11 - (double)this.a.F.c.a(new Object[0]).floatValue();
                            v10 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                        }
                        
                        v11 = var7_6;
lbl76:
                        // 2 sources

                        if (v11 != false) break block40;
                    
                        {
                            if (v10 <= 0) break block41;
                            v17 = var10_8;
                            if (var7_6 != false) break block42;
                        }
                        v18 = new Object[3];
                        v18[2] = var13_10;
                        v18[1] = v17;
                        v18[0] = var5_4;
                        v10 = (double)ClientComponent151.c(v18);
                    }
                    if (v10 == false) break block39;
                }
                v17 = var13_10;
            }
            return v17;
        }
        return null;
    }

    @Override
    public boolean c(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x26AE68A40600L;
        ClientPlayerEntityAccessor clientPlayerEntityAccessor = (ClientPlayerEntityAccessor)ClientComponent57.l.player;
        Vec3 vec32 = new Vec3(clientPlayerEntityAccessor.getLastXClient(), clientPlayerEntityAccessor.getLastYClient(), clientPlayerEntityAccessor.getLastZClient());
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new float[]{clientPlayerEntityAccessor.getLastYawClient(), clientPlayerEntityAccessor.getLastPitchClient()};
        objectArray2[2] = vec32;
        objectArray2[1] = vec3;
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5987978452557616272L, (long)l);
    }

    @Override
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float[] fArray = (float[])objectArray[2];
        long l2 = l ^ 0x252A0C1DA209L;
        Vec3 vec32 = ClientComponent57.l.player.position();
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = fArray;
        objectArray2[2] = vec32;
        objectArray2[1] = vec3;
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-643855140631449447L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean f(Object[] var1_1) {
        block26: {
            block27: {
                block25: {
                    block23: {
                        block24: {
                            var5_2 = (Long)var1_1[0];
                            var3_3 = (Vec3)var1_1[1];
                            var4_4 = (Vec3)var1_1[2];
                            var2_5 = (float[])var1_1[3];
                            v0 = var5_2;
                            var7_6 = v0 ^ 4651287521149L;
                            var9_7 = v0 ^ 63790853963259L;
                            v1 = new Object[2];
                            v1[1] = Float.valueOf(var2_5[0]);
                            v1[0] = Float.valueOf(var2_5[1]);
                            var12_8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)6332816812479637403L, (long)var5_2);
                            var13_9 = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(var3_3);
                            v2 = new Object[4];
                            v2[3] = var12_8;
                            v2[2] = var7_6;
                            v2[1] = var4_4;
                            v2[0] = var13_9;
                            var14_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)6262888963298199965L, (long)var5_2);
                            var11_11 = ZkmStringPool.a("r", (long)6310643197232430298L, (long)var5_2);
                            
                            v3 = var14_10;
                            if (var11_11 != false) break block23;
                        
                            {
                                if (v3 != null) break block24;
                                return false;
                            }
                        }
                        v3 = var4_4.add(0.0, (double)ClientComponent57.l.player.getEyeHeight(ClientComponent57.l.player.getPose()), 0.0);
                    }
                    var15_12 = v3;
                    var16_13 = var15_12.distanceTo((Vec3)var14_10);
                    
                    cfr_temp_0 = var16_13 - (double)this.a.F.b.a(new Object[0]).floatValue();
                    v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    v7 = var11_11;
                    if (var5_2 > 0L) {
                        if (v7 != false) break block25;
                    }
                    ** GOTO lbl58
                
                    {
                        if (v6 > 0) break block26;
                    }
                    cfr_temp_1 = var16_13 - (double)this.a.F.c.a(new Object[0]).floatValue();
                    v6 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v7 = var11_11;
lbl58:
                // 2 sources

                if (v7 != false) return (boolean)v6;
            
                {
                    if (v6 <= 0) break block27;
                    v13 = new Object[3];
                    v13[2] = var14_10;
                    v13[1] = var15_12;
                    v13[0] = var9_7;
                    v6 = (double)ClientComponent151.c(v13);
                    if (var11_11 != false) return (boolean)v6;
                }
                if (v6 == false) break block26;
            }
            v6 = (double)true;
            return (boolean)v6;
        }
        v6 = (double)false;
        return (boolean)v6;
    }

    @Override
    public boolean d(Object[] objectArray) {
        boolean bl;
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        long l2 = l ^ 0x49B518185C5L;
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec3;
        objectArray2[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2611202112720093784L, (long)l) != null;
    
        return bl;
    }

    private Vec3 b(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = vec3;
        return EntityHelper12.a(objectArray2);
    }

    private Vec3 c(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        Vec3 vec32 = (Vec3)objectArray[3];
        long l2 = (l = c ^ l) ^ 0x631DCE17A3E1L;
        Vec3 vec33 = vec3.add(0.0, (double)ClientComponent57.l.player.getEyeHeight(ClientComponent57.l.player.getPose()), 0.0);
        Vec3 vec34 = vec33.add(vec32.x() * 6.0, vec32.y() * 6.0, vec32.z() * 6.0);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = vec34;
        objectArray2[2] = l2;
        objectArray2[1] = vec33;
        objectArray2[0] = aABB;
        return (Vec3)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6190039227961151159L, (long)l).getFirst();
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
                                                                                                                                                                    var2_2 = (AABB)var1_1[0];
                                                                                                                                                                    var6_3 = (Vec3)var1_1[1];
                                                                                                                                                                    var3_4 = (Long)var1_1[2];
                                                                                                                                                                    var5_5 = (Vec3)var1_1[3];
                                                                                                                                                                    v0 = var3_4 = ClientComponent57.c ^ var3_4;
                                                                                                                                                                    var7_6 = v0 ^ 105313613280189L;
                                                                                                                                                                    var9_7 = v0 ^ 90195616382059L;
                                                                                                                                                                    var11_8 = v0 ^ 4507518238842L;
                                                                                                                                                                    var13_9 = v0 ^ 132366441810707L;
                                                                                                                                                                    var15_10 = v0 ^ 31489508272866L;
                                                                                                                                                                    var17_11 = v0 ^ 46358621517006L;
                                                                                                                                                                    v1 = new Object[4];
                                                                                                                                                                    v1[3] = var13_9;
                                                                                                                                                                    v1[2] = var2_2.minX;
                                                                                                                                                                    v1[1] = var5_5;
                                                                                                                                                                    v1[0] = var6_3;
                                                                                                                                                                    var20_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-3262846035789575532L, (long)var3_4);
                                                                                                                                                                    v2 = new Object[4];
                                                                                                                                                                    v2[3] = var13_9;
                                                                                                                                                                    v2[2] = var2_2.maxX;
                                                                                                                                                                    v2[1] = var5_5;
                                                                                                                                                                    v2[0] = var6_3;
                                                                                                                                                                    var21_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-3262846035789575532L, (long)var3_4);
                                                                                                                                                                    v3 = new Object[4];
                                                                                                                                                                    v3[3] = var2_2.minY;
                                                                                                                                                                    v3[2] = var5_5;
                                                                                                                                                                    v3[1] = var6_3;
                                                                                                                                                                    v3[0] = var7_6;
                                                                                                                                                                    var22_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-3228031738529134767L, (long)var3_4);
                                                                                                                                                                    v4 = new Object[4];
                                                                                                                                                                    v4[3] = var2_2.maxY;
                                                                                                                                                                    v4[2] = var5_5;
                                                                                                                                                                    v4[1] = var6_3;
                                                                                                                                                                    v4[0] = var7_6;
                                                                                                                                                                    var23_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-3228031738529134767L, (long)var3_4);
                                                                                                                                                                    v5 = new Object[4];
                                                                                                                                                                    v5[3] = var9_7;
                                                                                                                                                                    v5[2] = var2_2.minZ;
                                                                                                                                                                    v5[1] = var5_5;
                                                                                                                                                                    v5[0] = var6_3;
                                                                                                                                                                    var24_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-3229963647233347212L, (long)var3_4);
                                                                                                                                                                    v6 = new Object[4];
                                                                                                                                                                    v6[3] = var9_7;
                                                                                                                                                                    v6[2] = var2_2.maxZ;
                                                                                                                                                                    v6[1] = var5_5;
                                                                                                                                                                    v6[0] = var6_3;
                                                                                                                                                                    var25_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-3229963647233347212L, (long)var3_4);
                                                                                                                                                                    var19_18 = ZkmStringPool.a("r", (long)-3235669239983598258L, (long)var3_4);
                                                                                                                                                                    var26_19 = null;
                                                                                                                                                                    
                                                                                                                                                                    v7 /* !! */  = this.a.C.f.a();
                                                                                                                                                                    if (var19_18 == false) break block132;
                                                                                                                                                                
                                                                                                                                                                    {
                                                                                                                                                                        if (!v7 /* !! */ ) break block133;
                                                                                                                                                                    }
                                                                                                                                                                    v10 = new Object[3];
                                                                                                                                                                    v10[2] = var11_8;
                                                                                                                                                                    v10[1] = var20_12;
                                                                                                                                                                    v10[0] = var2_2;
                                                                                                                                                                    v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-3334094657263783534L, (long)var3_4);
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                v11 = var19_18;
                                                                                                                                                                if (var3_4 > 0L) {
                                                                                                                                                                    if (v11 == false) break block134;
                                                                                                                                                                    if (v7 /* !! */ ) break block135;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl101
                                                                                                                                                            
                                                                                                                                                                var20_12 = null;
                                                                                                                                                            }
                                                                                                                                                            v13 = new Object[3];
                                                                                                                                                            v13[2] = var11_8;
                                                                                                                                                            v13[1] = var21_13;
                                                                                                                                                            v13[0] = var2_2;
                                                                                                                                                            v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-3334094657263783534L, (long)var3_4);
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v11 = var19_18;
lbl101:
                                                                                                                                                        // 2 sources

                                                                                                                                                        if (var3_4 > 0L) {
                                                                                                                                                            if (v11 == false) break block136;
                                                                                                                                                            if (v7 /* !! */ ) break block137;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl119
                                                                                                                                                    
                                                                                                                                                        var21_13 = null;
                                                                                                                                                    }
                                                                                                                                                    v15 = new Object[3];
                                                                                                                                                    v15[2] = var17_11;
                                                                                                                                                    v15[1] = var22_14;
                                                                                                                                                    v15[0] = var2_2;
                                                                                                                                                    v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-3446475672130697299L, (long)var3_4);
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                v11 = var19_18;
lbl119:
                                                                                                                                                // 2 sources

                                                                                                                                                if (var3_4 >= 0L) {
                                                                                                                                                    if (v11 == false) break block138;
                                                                                                                                                    if (v7 /* !! */ ) break block139;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl137
                                                                                                                                            
                                                                                                                                                var22_14 = null;
                                                                                                                                            }
                                                                                                                                            v17 = new Object[3];
                                                                                                                                            v17[2] = var17_11;
                                                                                                                                            v17[1] = var23_15;
                                                                                                                                            v17[0] = var2_2;
                                                                                                                                            v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-3446475672130697299L, (long)var3_4);
                                                                                                                                        }
                                                                                                                                        
                                                                                                                                        v11 = var19_18;
lbl137:
                                                                                                                                        // 2 sources

                                                                                                                                        if (var3_4 > 0L) {
                                                                                                                                            if (v11 == false) break block140;
                                                                                                                                            if (v7 /* !! */ ) break block141;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl155
                                                                                                                                    
                                                                                                                                        var23_15 = null;
                                                                                                                                    }
                                                                                                                                    v19 = new Object[3];
                                                                                                                                    v19[2] = var24_16;
                                                                                                                                    v19[1] = var2_2;
                                                                                                                                    v19[0] = var15_10;
                                                                                                                                    v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-3351152268415392269L, (long)var3_4);
                                                                                                                                }
                                                                                                                                
                                                                                                                                v11 = var19_18;
lbl155:
                                                                                                                                // 2 sources

                                                                                                                                if (v11 == false) break block142;
                                                                                                                                if (v7 /* !! */ ) break block143;
                                                                                                                            
                                                                                                                                var24_16 = null;
                                                                                                                            }
                                                                                                                            v21 = new Object[3];
                                                                                                                            v21[2] = var25_17;
                                                                                                                            v21[1] = var2_2;
                                                                                                                            v21[0] = var15_10;
                                                                                                                            v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-3351152268415392269L, (long)var3_4);
                                                                                                                        }
                                                                                                                        if (!v7 /* !! */ ) {
                                                                                                                            var25_17 = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var27_20 = null;
                                                                                                                    
                                                                                                                    v22 = var20_12;
                                                                                                                    if (var19_18 == false) break block144;
                                                                                                                    if (v22 == null) break block145;
                                                                                                                
                                                                                                                    v22 = var20_12;
                                                                                                                }
                                                                                                                var27_20 = v22;
                                                                                                                var26_19 = Direction.WEST;
                                                                                                            }
                                                                                                            
                                                                                                            v24 = var21_13;
                                                                                                            if (var19_18 == false) break block146;
                                                                                                        
                                                                                                            {
                                                                                                                if (v24 == null) break block147;
                                                                                                                if (var3_4 <= 0L) break block148;
                                                                                                                v31 = var27_20;
                                                                                                            }
                                                                                                            if (var3_4 < 0L) break block161;
                                                                                                            if (v31 == null) break block162;
                                                                                                            v24 = var6_3;
                                                                                                            v32 = var19_18;
                                                                                                            if (var3_4 < 0L) ** GOTO lbl227
                                                                                                            if (v32 == false) break block146;
                                                                                                            if (!(v24.distanceTo((Vec3)var21_13) < var6_3.distanceTo((Vec3)var27_20))) break block147;
                                                                                                        }
                                                                                                        v31 = var21_13;
                                                                                                    }
                                                                                                    var27_20 = v31;
                                                                                                }
                                                                                                var26_19 = Direction.EAST;
                                                                                            }
                                                                                            v24 = var22_14;
                                                                                        }
                                                                                        
                                                                                        v32 = var19_18;
lbl227:
                                                                                        // 2 sources

                                                                                        if (v32 == false) break block149;
                                                                                    
                                                                                        {
                                                                                            if (v24 == null) break block150;
                                                                                            if (var3_4 <= 0L) break block151;
                                                                                            v39 = var27_20;
                                                                                        }
                                                                                        if (var19_18 == false || var3_4 <= 0L) break block163;
                                                                                        if (v39 == null) break block164;
                                                                                        v24 = var6_3;
                                                                                        v40 = var19_18;
                                                                                        if (var3_4 < 0L) ** GOTO lbl267
                                                                                        if (v40 == false) break block149;
                                                                                        if (!(v24.distanceTo((Vec3)var22_14) < var6_3.distanceTo((Vec3)var27_20))) break block150;
                                                                                    }
                                                                                    v39 = var22_14;
                                                                                }
                                                                                var27_20 = v39;
                                                                            }
                                                                            var26_19 = Direction.DOWN;
                                                                        }
                                                                        v24 = var23_15;
                                                                    }
                                                                    
                                                                    v40 = var19_18;
lbl267:
                                                                    // 2 sources

                                                                    if (v40 == false) break block152;
                                                                
                                                                    {
                                                                        if (v24 == null) break block153;
                                                                        if (var3_4 <= 0L) break block154;
                                                                        v47 = var27_20;
                                                                    }
                                                                    if (var19_18 == false || var3_4 <= 0L) break block165;
                                                                    if (v47 == null) break block166;
                                                                    v24 = var6_3;
                                                                    v48 = var19_18;
                                                                    if (var3_4 < 0L) ** GOTO lbl307
                                                                    if (v48 == false) break block152;
                                                                    if (!(v24.distanceTo((Vec3)var23_15) < var6_3.distanceTo((Vec3)var27_20))) break block153;
                                                                }
                                                                v47 = var23_15;
                                                            }
                                                            var27_20 = v47;
                                                        }
                                                        var26_19 = Direction.UP;
                                                    }
                                                    v24 = var24_16;
                                                }
                                                
                                                v48 = var19_18;
lbl307:
                                                // 2 sources

                                                if (v48 == false) break block155;
                                            
                                                {
                                                    if (v24 == null) break block156;
                                                    if (var3_4 < 0L) break block157;
                                                    v55 = var27_20;
                                                }
                                                if (var19_18 == false || var3_4 < 0L) break block167;
                                                if (v55 == null) break block168;
                                                v24 = var6_3;
                                                v56 = var19_18;
                                                if (var3_4 <= 0L) ** GOTO lbl347
                                                if (v56 == false) break block155;
                                                if (!(v24.distanceTo((Vec3)var24_16) < var6_3.distanceTo((Vec3)var27_20))) break block156;
                                            }
                                            v55 = var24_16;
                                        }
                                        var27_20 = v55;
                                    }
                                    var26_19 = Direction.NORTH;
                                }
                                v24 = var25_17;
                            }
                            
                            v56 = var19_18;
lbl347:
                            // 2 sources

                            if (v56 == false) break block158;
                        
                            {
                                if (v24 == null) break block159;
                                if (var3_4 <= 0L) break block160;
                                v63 = var27_20;
                            }
                            if (var19_18 == false || var3_4 <= 0L) break block169;
                            if (v63 == null) break block170;
                            v64 = var6_3;
                            if (!(v64.distanceTo((Vec3)var25_17) < var6_3.distanceTo((Vec3)var27_20))) break block159;
                        }
                        v63 = var25_17;
                    }
                    var27_20 = v63;
                }
                var26_19 = Direction.SOUTH;
            }
            v24 = var27_20;
        }
        return Pair.of((Object)v24, (Object)var26_19);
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
            block12: {
                double d8;
                block13: {
                    vec3 = (Vec3)objectArray[0];
                    Vec3 vec32 = (Vec3)objectArray[1];
                    d8 = (Double)objectArray[2];
                    l = (Long)objectArray[3];
                    l = c ^ l;
                    d5 = vec32.x() - vec3.x();
                    d4 = vec32.y() - vec3.y();
                    d3 = vec32.z() - vec3.z();
                    callSite = ZkmStringPool.a("r", (long)9049921144022645697L, (long)l);
                    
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
    private Vec3 e(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        Vec3 vec3;
        long l;
        block14: {
            double d6;
            double d7;
            CallSite callSite;
            block12: {
                double d8;
                block13: {
                    l = (Long)objectArray[0];
                    vec3 = (Vec3)objectArray[1];
                    Vec3 vec32 = (Vec3)objectArray[2];
                    d8 = (Double)objectArray[3];
                    l = c ^ l;
                    d5 = vec32.x() - vec3.x();
                    d4 = vec32.y() - vec3.y();
                    d3 = vec32.z() - vec3.z();
                    callSite = ZkmStringPool.a("r", (long)-8849862798912459161L, (long)l);
                    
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
            if (l < 0L || callSite != false) break block14;
        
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
    private Vec3 f(Object[] objectArray) {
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
                    Vec3 vec32 = (Vec3)objectArray[1];
                    d8 = (Double)objectArray[2];
                    l = (Long)objectArray[3];
                    l = c ^ l;
                    d5 = vec32.x() - vec3.x();
                    d4 = vec32.y() - vec3.y();
                    callSite = ZkmStringPool.a("r", (long)5399795329888816313L, (long)l);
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
    private boolean g(Object[] var1_1) {
        block25: {
            block24: {
                block23: {
                    block22: {
                        var3_2 = (AABB)var1_1[0];
                        var2_3 = (Vec3)var1_1[1];
                        var4_4 = (Long)var1_1[2];
                        var4_4 = ClientComponent57.c ^ var4_4;
                        var6_5 = ZkmStringPool.a("r", (long)-654812513432199776L, (long)var4_4);
                        
                        v0 = var2_3;
                        if (var6_5 != false) break block22;
                        if (v0 == null) return (boolean)0;
                    
                        v0 = var2_3;
                    }
                    
                    cfr_temp_0 = v0.y() - var3_2.minY;
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v3 = var6_5;
                    if (var4_4 > 0L) {
                        if (v3 != false) break block23;
                    }
                    ** GOTO lbl35
                
                    {
                        if (v2 < 0) return (boolean)0;
                    }
                    cfr_temp_1 = var2_3.y() - var3_2.maxY;
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v3 = var6_5;
lbl35:
                // 2 sources

                if (var4_4 > 0L) {
                    if (v3 != false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (v2 > 0) return (boolean)0;
                }
                cfr_temp_2 = var2_3.z() - var3_2.minZ;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_5;
lbl50:
            // 2 sources

            if (var4_4 >= 0L) {
                if (v3 != false) break block25;
            }
            ** GOTO lbl65
        
            {
                if (v2 < 0) return (boolean)0;
            }
            cfr_temp_3 = var2_3.z() - var3_2.maxZ;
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
    private boolean h(Object[] var1_1) {
        block25: {
            block24: {
                block23: {
                    block22: {
                        var3_2 = (AABB)var1_1[0];
                        var2_3 = (Vec3)var1_1[1];
                        var4_4 = (Long)var1_1[2];
                        var4_4 = ClientComponent57.c ^ var4_4;
                        var6_5 = ZkmStringPool.a("r", (long)170447726222797076L, (long)var4_4);
                        
                        v0 = var2_3;
                        if (var6_5 != false) break block22;
                        if (v0 == null) return (boolean)0;
                    
                        v0 = var2_3;
                    }
                    
                    cfr_temp_0 = v0.x() - var3_2.minX;
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v3 = var6_5;
                    if (var4_4 > 0L) {
                        if (v3 != false) break block23;
                    }
                    ** GOTO lbl35
                
                    {
                        if (v2 < 0) return (boolean)0;
                    }
                    cfr_temp_1 = var2_3.x() - var3_2.maxX;
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v3 = var6_5;
lbl35:
                // 2 sources

                if (var4_4 > 0L) {
                    if (v3 != false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (v2 > 0) return (boolean)0;
                }
                cfr_temp_2 = var2_3.z() - var3_2.minZ;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_5;
lbl50:
            // 2 sources

            if (var4_4 > 0L) {
                if (v3 != false) break block25;
            }
            ** GOTO lbl65
        
            {
                if (v2 < 0) return (boolean)0;
            }
            cfr_temp_3 = var2_3.z() - var3_2.maxZ;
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
                        var4_2 = (Long)var1_1[0];
                        var3_3 = (AABB)var1_1[1];
                        var2_4 = (Vec3)var1_1[2];
                        var4_2 = ClientComponent57.c ^ var4_2;
                        var6_5 = ZkmStringPool.a("r", (long)-7176869092793591248L, (long)var4_2);
                        
                        v0 = var2_4;
                        if (var6_5 == false) break block22;
                        if (v0 == null) return (boolean)0;
                    
                        v0 = var2_4;
                    }
                    
                    cfr_temp_0 = v0.x() - var3_3.minX;
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v3 = var6_5;
                    if (var4_2 > 0L) {
                        if (v3 == false) break block23;
                    }
                    ** GOTO lbl35
                
                    {
                        if (v2 < 0) return (boolean)0;
                    }
                    cfr_temp_1 = var2_4.x() - var3_3.maxX;
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                
                v3 = var6_5;
lbl35:
                // 2 sources

                if (var4_2 >= 0L) {
                    if (v3 == false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (v2 > 0) return (boolean)0;
                }
                cfr_temp_2 = var2_4.y() - var3_3.minY;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_5;
lbl50:
            // 2 sources

            if (var4_2 >= 0L) {
                if (v3 == false) break block25;
            }
            ** GOTO lbl65
        
            {
                if (v2 < 0) return (boolean)0;
            }
            cfr_temp_3 = var2_4.y() - var3_3.maxY;
            v2 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
        }
        
        v3 = var6_5;
lbl65:
        // 2 sources

        if (v3 == false) return (boolean)v2;
        if (v2 > 0) return (boolean)0;
        return (boolean)1;
    
    }

    private Vec3 g(Object[] objectArray) {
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

