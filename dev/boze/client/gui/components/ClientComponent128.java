/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.HayBlock
 *  net.minecraft.world.level.block.HoneyBlock
 *  net.minecraft.world.level.block.SlimeBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.phys.shapes.CollisionContext
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BlockHelper14;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HayBlock;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent128
implements MinecraftAccessor {
    private static final BlockHelper14 a;
    private static final BlockHelper14 b;
    private static final long c;
    private static final long d;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BlockHelper14 a(Object[] var0) {
        block61: {
            block60: {
                var1_1 = (Long)var0[0];
                v0 = var1_1 = ClientComponent128.c ^ var1_1;
                var3_2 = v0 ^ 60023798604787L;
                var5_3 = v0 ^ 42986272356398L;
                var8_4 = ClientComponent128.l.player;
                var7_5 = ZkmStringPool.a("r", (long)2074978860665743654L, (long)var1_1);
                
                if (var8_4 == null) return ClientComponent128.b;
            
                {
                    if (ClientComponent128.l.level != null) break block60;
                    return ClientComponent128.b;
                }
            }
            
            v3 = var8_4.isInWater();
        
            {
                if (!v3) break block61;
                return ClientComponent128.a;
            }
        }
        
        
        if (var8_4.isSpectator() != false) return ClientComponent128.a;
    
        v7 = var8_4.getAbilities().flying;
    
        
        
        if (v7 != false) return ClientComponent128.a;
    
        v10 = var8_4.isPassenger();
    
        
        
        if (v10) {
            return ClientComponent128.a;
        }
    
    
        
        
        if (var8_4.hasEffect(MobEffects.SLOW_FALLING) != false) return ClientComponent128.a;
    
    
        {
            v17 = var8_4.hasEffect(MobEffects.LEVITATION);
        }
        
        if (v17) {
            return ClientComponent128.a;
        }
    
        var9_6 = var8_4.getBoundingBox();
        var10_7 = Mth.floor((double)(var9_6.minX + 1.0E-7));
        var11_8 = Mth.floor((double)(var9_6.maxX - 1.0E-7));
        var12_9 = Mth.floor((double)(var9_6.minZ + 1.0E-7));
        var13_10 = Mth.floor((double)(var9_6.maxZ - 1.0E-7));
        var14_11 = Mth.floor((double)(var9_6.minY + 1.0E-7));
        var15_12 = Math.max(ClientComponent128.l.level.getMinY(), var14_11 - (int)ClientComponent128.d);
        var16_13 = Mth.floor((double)var8_4.getX());
        var17_14 = Mth.floor((double)var8_4.getZ());
        var18_15 = CollisionContext.of((Entity)var8_4);
        var19_16 = new BlockPos.MutableBlockPos();
        var20_17 = var14_11;
        while (var20_17 >= var15_12) {
            block65: {
                block64: {
                    var21_18 = -Infinity;
                    var23_19 = null;
                    var24_20 = 0;
                    for (var25_21 = var10_7; var25_21 <= var11_8; ++var25_21) {
                        for (var26_23 = var12_9; var26_23 <= var13_10; ++var26_23) {
                            block63: {
                                var19_16.set(var25_21, var20_17, var26_23);
                                var27_24 = ClientComponent128.l.level.getBlockState((BlockPos)var19_16);
                                
                                
                                v19 = var27_24;
                                v20 = var25_21;
                                v21 = var16_13;
                            
                            
                                {
                                    if (v20 != v21) ** GOTO lbl-1000
                                    ** if (var26_23 != var17_14) goto lbl-1000
                                }
lbl-1000:
                                // 1 sources

                                {
                                    v26 = true;
                                    ** GOTO lbl121
                                }
lbl-1000:
                                // 2 sources

                                {
                                    v26 = false;
                                }
lbl121:
                                // 2 sources

                                
                                v27 = new Object[3];
                                v27[2] = var3_2;
                                v27[1] = v26;
                                v27[0] = v19;
                                if (ClientComponent128.a(v27)) {
                                    return ClientComponent128.a;
                                }
                            
                                var28_25 = var27_24.getCollisionShape((BlockGetter)ClientComponent128.l.level, (BlockPos)var19_16, var18_15);
                                
                                if (var28_25.isEmpty()) {
                                    continue;
                                }
                            
                                var29_26 = (double)var20_17 + var28_25.max(Direction.Axis.Y);
                                
                                if (!(var29_26 > var21_18)) break block63;
                            
                                var21_18 = var29_26;
                                var23_19 = var19_16.immutable();
                            }
                            v31 = new Object[3];
                            v31[2] = var5_3;
                            v31[1] = var9_6.minY - var29_26;
                            v31[0] = var27_24;
                            var24_20 = Math.max(var24_20, ClientComponent128.a(v31));
                        }
                    }
                    
                    if (var23_19 != null) break block64;
                    break block65;
                
                }
                var25_22 = var8_4.fallDistance + Math.max(0.0, var9_6.minY - var21_18);
                
                v33 = v34;
                v35 = v34;
                v36 = var24_20 <= 0;
            
                v33(v36, var23_19, var21_18, BlockPos.containing((double)var8_4.getX(), (double)var21_18, (double)var8_4.getZ()), var25_22);
                return v35;
            }
            --var20_17;
        }
        return ClientComponent128.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        block22: {
            CallSite callSite;
            long l;
            BlockState blockState;
            block20: {
                block21: {
                    boolean bl3;
                    blockState = (BlockState)objectArray[0];
                    bl2 = (Boolean)objectArray[1];
                    l = (Long)objectArray[2];
                    l = c ^ l;
                    FluidState fluidState = blockState.getFluidState();
                    callSite = ZkmStringPool.a("r", (long)-4192907912418430942L, (long)l);
                    
                    bl = fluidState.isEmpty();
                    if (callSite == null) break block20;
                
                    {
                        if (bl) break block21;
                        bl3 = fluidState.is(FluidTags.WATER);
                    }
                    if (bl3) {
                        return true;
                    }
                }
                bl = blockState.is(BlockTags.CLIMBABLE);
            }
            
            if (callSite == null) return bl;
        
            {
                if (bl) break block22;
                if (!blockState.is((Object)Blocks.POWDER_SNOW)) return blockState.is(BlockTags.FALL_DAMAGE_RESETTING);
            }
        }
        bl = bl2;
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    private static int a(Object[] var0) {
        block20: {
            block18: {
                block19: {
                    var1_1 = (BlockState)var0[0];
                    var2_2 = (Double)var0[1];
                    var4_3 = (Long)var0[2];
                    var4_3 = ClientComponent128.c ^ var4_3;
                    var7_4 = ClientComponent128.l.player;
                    var6_5 = ZkmStringPool.a("r", (long)2167038428411079679L, (long)var4_3);
                    var8_6 = var7_4.fallDistance + Math.max(0.0, var2_2);
                    var10_7 = 1.0f;
                    var11_8 = var1_1.getBlock();
                    
                    if (var11_8 instanceof SlimeBlock) {
                    }
                    ** GOTO lbl20
                
                    var10_7 = 0.0f;
                    
                    break block18;
lbl20:
                    // 1 sources

                    v1 = var11_8 instanceof HayBlock;
                
                    
                    
                    if (v1) break block19;
                
                    v4 = var11_8 instanceof HoneyBlock;
                
                    
                    if (v4) {
                    }
                    ** GOTO lbl44
                
                }
                var10_7 = 0.2f;
                
                break block18;
lbl44:
                // 1 sources

                v7 = var11_8 instanceof BedBlock;
            
                
                if (!v7) break block18;
            
                var8_6 *= 0.5;
            }
            
            if (var10_7 != 0.0f) break block20;
        
            return 0;
        }
        var12_9 = var8_6 + 1.0E-6 - var7_4.getAttributeValue(Attributes.SAFE_FALL_DISTANCE);
        return Math.max(0, Mth.floor((double)(var12_9 * (double)var10_7 * var7_4.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER))));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 57892585831159L;
        long l = c ^ 0x542122BC8C5DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6237463697732363981L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new BlockHelper14(true, null, 0.0, null, 0.0);
                b = new BlockHelper14(false, null, 0.0, null, 0.0);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

