/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.world.level.chunk.LevelChunkSection
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class DataRecord5
extends Record {
    private final int be;
    private final int bf;
    private final int bg;
    private final int bh;
    private final int bi;
    private final int bj;
    private final long[] a;
    private static final long b = 20271218382177L;
    private static final Map e = new HashMap(13);

    public DataRecord5(int n, int n2, int n3, int n4, int n5, int n6, long[] lArray) {
        this.be = n;
        this.bf = n2;
        this.bg = n3;
        this.bh = n4;
        this.bi = n5;
        this.bj = n6;
        this.a = lArray;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static DataRecord5 a(Level level, AABB aABB) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        long l;
        block31: {
            l = b ^ 0x240801BEB704L;
            n9 = Mth.floor((double)aABB.minX);
            n8 = Mth.floor((double)aABB.minZ);
            CallSite callSite = ZkmStringPool.a("r", (long)-1844784596923202222L, (long)l);
            n7 = Mth.floor((double)aABB.maxX);
            n6 = Mth.floor((double)aABB.maxZ);
            n5 = Math.max(level.getMinY(), Mth.floor((double)aABB.minY));
            n4 = Math.min(level.getMaxY(), Mth.floor((double)aABB.maxY));
            n3 = n7 - n9 + 1;
            n2 = n4 - n5 + 1;
            n = n6 - n8 + 1;
            
            if (n3 <= 0) return null;
        
            
            if (n2 <= 0) return null;
        
            
            
            if (n > 0) break block31;
            return null;
        
        
        }
        long[] lArray = new long[(n3 * n2 * n + 63) / 64];
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i = n9 >> 4; i <= n7 >> 4; ++i) {
            for (int j = n8 >> 4; j <= n6 >> 4; ++j) {
                LevelChunk levelChunk = level.getChunk(i, j);
                int n10 = Math.max(n9, i << 4);
                int n11 = Math.min(n7, (i << 4) + 15);
                int n12 = Math.max(n8, j << 4);
                int n13 = Math.min(n6, (j << 4) + 15);
                for (int k = n5 >> 4; k <= n4 >> 4; ++k) {
                    int n14;
                    int n15 = levelChunk.getSectionIndex(k << 4);
                    
                    n14 = n15;
                
                    
                    if (n14 < 0) continue;
                
                    if (n15 >= levelChunk.getSections().length) {
                        continue;
                    }
                    LevelChunkSection levelChunkSection = levelChunk.getSection(n15);
                    
                    if (levelChunkSection.hasOnlyAir()) {
                        continue;
                    }
                
                    int n16 = Math.max(n5, k << 4);
                    int n17 = Math.min(n4, (k << 4) + 15);
                    for (int i2 = n16; i2 <= n17; ++i2) {
                        for (int i3 = n12; i3 <= n13; ++i3) {
                            for (int i4 = n10; i4 <= n11; ++i4) {
                                BlockState blockState = levelChunkSection.getBlockState(i4 & 0xF, i2 & 0xF, i3 & 0xF);
                                
                                if (blockState.isAir()) {
                                    continue;
                                }
                            
                                
                                if (blockState.getCollisionShape((BlockGetter)level, (BlockPos)mutableBlockPos.set(i4, i2, i3)).isEmpty()) {
                                    continue;
                                }
                            
                                int n18 = ((i2 - n5) * n + (i3 - n8)) * n3 + (i4 - n9);
                                int n19 = n18 >>> 6;
                                lArray[n19] = lArray[n19] | 1L << (n18 & 0x3F);
                            }
                        }
                    }
                }
            }
        }
        return new DataRecord5(n9, n5, n8, n3, n2, n, lArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Vec3 var1_1, Vec3 var2_2) {
        block125: {
            block133: {
                block134: {
                    block124: {
                        block123: {
                            block121: {
                                block122: {
                                    block131: {
                                        block132: {
                                            block120: {
                                                block119: {
                                                    block117: {
                                                        block118: {
                                                            block129: {
                                                                block130: {
                                                                    block116: {
                                                                        block115: {
                                                                            block113: {
                                                                                block114: {
                                                                                    block111: {
                                                                                        block112: {
                                                                                            block109: {
                                                                                                block110: {
                                                                                                    block107: {
                                                                                                        block108: {
                                                                                                            block105: {
                                                                                                                block106: {
                                                                                                                    block103: {
                                                                                                                        block104: {
                                                                                                                            block101: {
                                                                                                                                block102: {
                                                                                                                                    var3_3 = DataRecord5.b ^ 8354406837048L;
                                                                                                                                    var6_4 = var2_2.x - var1_1.x;
                                                                                                                                    var8_5 = var2_2.y - var1_1.y;
                                                                                                                                    var10_6 = var2_2.z - var1_1.z;
                                                                                                                                    var12_7 = Mth.floor((double)var1_1.x);
                                                                                                                                    var13_8 = Mth.floor((double)var1_1.y);
                                                                                                                                    var14_9 = Mth.floor((double)var1_1.z);
                                                                                                                                    var15_10 = Mth.floor((double)var2_2.x);
                                                                                                                                    var5_11 = ZkmStringPool.a("r", (long)-523832300501094188L, (long)var3_3);
                                                                                                                                    var16_12 = Mth.floor((double)var2_2.y);
                                                                                                                                    var17_13 = Mth.floor((double)var2_2.z);
                                                                                                                                    
                                                                                                                                    cfr_temp_0 = var6_4 - 0.0;
                                                                                                                                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                                    if (var5_11 != false) break block101;
                                                                                                                                
                                                                                                                                    {
                                                                                                                                        if (v0 <= 0) break block102;
                                                                                                                                    }
                                                                                                                                    v0 = (double)true;
                                                                                                                                    break block103;
                                                                                                                                }
                                                                                                                                cfr_temp_1 = var6_4 - 0.0;
                                                                                                                                v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                                                                            }
                                                                                                                            
                                                                                                                            if (var5_11 != false) break block103;
                                                                                                                            if (v0 >= 0) break block104;
                                                                                                                        
                                                                                                                            v0 = -1;
                                                                                                                            break block103;
                                                                                                                        }
                                                                                                                        v0 = (double)false;
                                                                                                                    }
                                                                                                                    var18_14 = v0;
                                                                                                                    
                                                                                                                    cfr_temp_2 = var8_5 - 0.0;
                                                                                                                    v4 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                                                                    if (var5_11 != false) break block105;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (v4 <= 0) break block106;
                                                                                                                    }
                                                                                                                    v4 = (double)true;
                                                                                                                    break block107;
                                                                                                                }
                                                                                                                cfr_temp_3 = var8_5 - 0.0;
                                                                                                                v4 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                                            }
                                                                                                            
                                                                                                            if (var5_11 != false) break block107;
                                                                                                            if (v4 >= 0) break block108;
                                                                                                        
                                                                                                            v4 = -1;
                                                                                                            break block107;
                                                                                                        }
                                                                                                        v4 = (double)false;
                                                                                                    }
                                                                                                    var19_15 = v4;
                                                                                                    
                                                                                                    cfr_temp_4 = var10_6 - 0.0;
                                                                                                    v8 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                                                                    if (var5_11 != false) break block109;
                                                                                                
                                                                                                    {
                                                                                                        if (v8 <= 0) break block110;
                                                                                                    }
                                                                                                    v8 = (double)true;
                                                                                                    break block111;
                                                                                                }
                                                                                                cfr_temp_5 = var10_6 - 0.0;
                                                                                                v8 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                                                            }
                                                                                            
                                                                                            if (var5_11 != false) break block111;
                                                                                            if (v8 >= 0) break block112;
                                                                                        
                                                                                            v8 = -1;
                                                                                            break block111;
                                                                                        }
                                                                                        v8 = (double)false;
                                                                                    }
                                                                                    var20_16 = v8;
                                                                                    
                                                                                    v12 = var18_14 == false ? Infinity : 1.0 / Math.abs(var6_4);
                                                                                
                                                                                    var21_17 = v12;
                                                                                    
                                                                                    v14 = var19_15 == false ? Infinity : 1.0 / Math.abs(var8_5);
                                                                                
                                                                                    var23_18 = v14;
                                                                                    
                                                                                    v16 = var20_16 == false ? Infinity : 1.0 / Math.abs(var10_6);
                                                                                
                                                                                    var25_19 = v16;
                                                                                    
                                                                                    v18 = var18_14;
                                                                                    if (var5_11 != false) break block113;
                                                                                
                                                                                    {
                                                                                        if (v18 != false) break block114;
                                                                                    }
                                                                                    v21 = Infinity;
                                                                                    break block129;
                                                                                }
                                                                                v18 = var18_14;
                                                                            }
                                                                            
                                                                            if (var5_11 != false) break block115;
                                                                        
                                                                            {
                                                                                if (v18 <= 0) break block116;
                                                                            }
                                                                            v18 = var12_7 + 1;
                                                                        }
                                                                        v24 = (double)v18 - var1_1.x;
                                                                        break block130;
                                                                    }
                                                                    v24 = var1_1.x - (double)var12_7;
                                                                }
                                                                v21 = v24 / Math.abs(var6_4);
                                                            }
                                                            var27_20 = v21;
                                                            
                                                            v25 = var19_15;
                                                            if (var5_11 != false) break block117;
                                                        
                                                            {
                                                                if (v25 != false) break block118;
                                                            }
                                                            v28 = Infinity;
                                                            break block131;
                                                        }
                                                        v25 = var19_15;
                                                    }
                                                    
                                                    if (var5_11 != false) break block119;
                                                
                                                    {
                                                        if (v25 <= 0) break block120;
                                                    }
                                                    v25 = var13_8 + 1;
                                                }
                                                v31 = (double)v25 - var1_1.y;
                                                break block132;
                                            }
                                            v31 = var1_1.y - (double)var13_8;
                                        }
                                        v28 = v31 / Math.abs(var8_5);
                                    }
                                    var29_21 = v28;
                                    
                                    v32 = var20_16;
                                    if (var5_11 != false) break block121;
                                
                                    {
                                        if (v32 != false) break block122;
                                    }
                                    v35 = Infinity;
                                    break block133;
                                }
                                v32 = var20_16;
                            }
                            
                            if (var5_11 != false) break block123;
                        
                            {
                                if (v32 <= 0) break block124;
                            }
                            v32 = var14_9 + 1;
                        }
                        v38 = (double)v32 - var1_1.z;
                        break block134;
                    }
                    v38 = var1_1.z - (double)var14_9;
                }
                v35 = v38 / Math.abs(var10_6);
            }
            var31_22 = v35;
            var33_23 = Math.abs(var15_10 - var12_7) + Math.abs(var16_12 - var13_8) + Math.abs(var17_13 - var14_9);
            for (var34_24 = 0; var34_24 <= var33_23; ++var34_24) {
                block127: {
                    block126: {
                        
                        
                        v39 = ZkmStringPool.a("\u00fd", (Object)this, (int)var12_7, (int)var13_8, (int)var14_9, (long)-529404435673039497L, (long)var3_3);
                        if (var5_11 != false) break block125;
                    
                    
                        {
                            if (v39 == false) break block126;
                            return true;
                        }
                    }
                    
                    
                    if (var12_7 != var15_10) break block127;
                
                
                    if (var13_8 == var16_12 && var14_9 == var17_13) {
                        return false;
                    }
                }
                
                
                if (!(var27_20 <= var29_21)) ** GOTO lbl273
            
            
                {
                    if (!(var27_20 <= var31_22)) ** GOTO lbl273
                }
                var12_7 += var18_14;
                var27_20 += var21_17;
                
                continue;
lbl273:
                // 2 sources

                v52 = var29_21 == var31_22 ? 0 : (var29_21 < var31_22 ? -1 : 1);
            
                
                if (v52 <= 0) {
                }
                ** GOTO lbl287
            
                var13_8 += var19_15;
                var29_21 += var23_18;
                
                continue;
lbl287:
                // 1 sources

                v55 = var14_9 + var20_16;
            
                var14_9 = v55;
                var31_22 += var25_19;
            }
            v39 = ZkmStringPool.a("\u00fd", (Object)this, (int)var15_10, (int)var16_12, (int)var17_13, (long)-529404435673039497L, (long)var3_3);
        }
        
        if (ZkmStringPool.a("r", (long)-331578583669274159L, (long)var3_3) != false) return (boolean)v39;
    
        {
            ZkmStringPool.a("r", (boolean)(var5_11 == false), (long)-551370952774830473L, (long)var3_3);
        }
        return (boolean)v39;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(int n, int n2, int n3) {
        int n4;
        long l = b ^ 0x1004B7FFBA7EL;
        int n5 = n - this.be;
        CallSite callSite = ZkmStringPool.a("r", (long)-1586130383830933102L, (long)l);
        int n6 = n2 - this.bf;
        int n7 = n3 - this.bg;
        
        n4 = n5;
        if (callSite != false) return n4 != 0;
    
        {
            if (n4 < 0) return 0 != 0;
            if (n6 < 0) return 0 != 0;
        }
        if (n7 < 0) return 0 != 0;
        if (n5 >= this.bh) return 0 != 0;
        if (n6 >= this.bi) return 0 != 0;
        if (n7 >= this.bj) {
            return 0 != 0;
        }
        int n8 = (n6 * this.bj + n7) * this.bh + n5;
        
        if ((this.a[n8 >>> 6] & 1L << (n8 & 0x3F)) == 0L) return false;
        return true;
    
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord5.class, "be;bf;bg;bh;bi;bj;a", "be", "bf", "bg", "bh", "bi", "bj", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord5.class, "be;bf;bg;bh;bi;bj;a", "be", "bf", "bg", "bh", "bi", "bj", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord5.class, "be;bf;bg;bh;bi;bj;a", "be", "bf", "bg", "bh", "bi", "bj", "a"}, this, object);
    }

    public int be() {
        return this.be;
    }

    public int bf() {
        return this.bf;
    }

    public int bg() {
        return this.bg;
    }

    public int bh() {
        return this.bh;
    }

    public int bi() {
        return this.bi;
    }

    public int bj() {
        return this.bj;
    }
}

