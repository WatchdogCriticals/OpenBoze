/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Plane
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.LevelReader
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IWorld;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NoneSingleSafeMode;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent153;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent155;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class WorldImpl
implements IWorld,
MinecraftAccessor {
    private static final long a = 86009304302230L;
    private static final Map d = new HashMap(13);

    @Override
    public boolean isHole(BlockPos blockPos, boolean bl) {
        boolean bl2;
        long l = a ^ 0x13519457A5L;
        long l2 = l ^ 0x24424735B638L;
        
        Object[] objectArray = new Object[4];
        objectArray[3] = null;
        objectArray[2] = bl;
        objectArray[1] = l2;
        objectArray[0] = blockPos;
        bl2 = this.a(objectArray) != NoneSingleSafeMode.NONE;
    
        return bl2;
    }

    @Override
    public boolean isSafeHole(BlockPos blockPos, boolean bl) {
        long l;
        long l2 = l = a ^ 0x641A8F393D31L;
        long l3 = l2 ^ 0x7D3F9C0D4AF6L;
        long l4 = l2 ^ 0x404B9998DCACL;
        Object[] objectArray = new Object[4];
        objectArray[3] = null;
        objectArray[2] = bl;
        objectArray[1] = l4;
        objectArray[0] = blockPos;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        return this.a(objectArray).a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isUnsafeHole(BlockPos blockPos, boolean bl) {
        NoneSingleSafeMode noneSingleSafeMode;
        CallSite callSite;
        long l;
        long l2;
        block7: {
            long l3 = l2 = a ^ 0x1A1854D2DD55L;
            l = l3 ^ 0x33D47E6AA92L;
            long l4 = l3 ^ 0x3E4942733CC8L;
            Object[] objectArray = new Object[4];
            objectArray[3] = null;
            objectArray[2] = bl;
            objectArray[1] = l4;
            objectArray[0] = blockPos;
            NoneSingleSafeMode noneSingleSafeMode2 = this.a(objectArray);
            callSite = ZkmStringPool.a("r", (long)1975956535429398266L, (long)l2);
            
            noneSingleSafeMode = noneSingleSafeMode2;
            if (callSite == null) break block7;
        
            {
                if (noneSingleSafeMode == NoneSingleSafeMode.NONE) return false;
            }
            noneSingleSafeMode = noneSingleSafeMode2;
        }
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        boolean bl2 = noneSingleSafeMode.a(objectArray);
        if (callSite == null) return bl2;
        if (bl2) return false;
        return true;
    
    }

    @Override
    public BlockPos findDoubleHole(BlockPos blockPos) {
        BlockPos blockPos2;
        long l;
        long l2 = l = a ^ 0x169B31A05906L;
        long l3 = l2 ^ 0x32CA2701B89BL;
        long l4 = l2 ^ 0xB90FE84C1ADL;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        Object[] objectArray = new Object[4];
        objectArray[3] = mutableBlockPos;
        objectArray[2] = true;
        objectArray[1] = l3;
        objectArray[0] = blockPos;
        NoneSingleSafeMode noneSingleSafeMode = this.a(objectArray);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        blockPos2 = noneSingleSafeMode.b(objectArray2) ? mutableBlockPos.immutable() : null;
    
        return blockPos2;
    }

    @Override
    public BlockPos findSafeDoubleHole(BlockPos blockPos) {
        BlockPos blockPos2;
        long l = a ^ 0x20846ABE2604L;
        long l2 = l ^ 0x4D57C1FC799L;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        Object[] objectArray = new Object[4];
        objectArray[3] = mutableBlockPos;
        objectArray[2] = true;
        objectArray[1] = l2;
        objectArray[0] = blockPos;
        NoneSingleSafeMode noneSingleSafeMode = this.a(objectArray);
        
        blockPos2 = noneSingleSafeMode == NoneSingleSafeMode.DOUBLE_SAFE ? mutableBlockPos.immutable() : null;
    
        return blockPos2;
    }

    @Override
    public BlockPos findUnsafeDoubleHole(BlockPos blockPos) {
        BlockPos blockPos2;
        long l = a ^ 0x719FB875502L;
        long l2 = l ^ 0x2348ED26B49FL;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        Object[] objectArray = new Object[4];
        objectArray[3] = mutableBlockPos;
        objectArray[2] = true;
        objectArray[1] = l2;
        objectArray[0] = blockPos;
        NoneSingleSafeMode noneSingleSafeMode = this.a(objectArray);
        
        blockPos2 = noneSingleSafeMode == NoneSingleSafeMode.DOUBLE_UNSAFE ? mutableBlockPos.immutable() : null;
    
        return blockPos2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private NoneSingleSafeMode a(Object[] var1_1) {
        block93: {
            block90: {
                block89: {
                    block85: {
                        block86: {
                            block84: {
                                var3_2 = (BlockPos)var1_1[0];
                                var5_3 = (Long)var1_1[1];
                                var4_4 = (Boolean)var1_1[2];
                                var2_5 = (BlockPos.MutableBlockPos)var1_1[3];
                                v0 = var5_3 = WorldImpl.a ^ var5_3;
                                var7_6 = v0 ^ 11946595049301L;
                                var9_7 = v0 ^ 25658728116042L;
                                var12_8 = 3;
                                var11_9 = ZkmStringPool.a("r", (long)-1931356430630813532L, (long)var5_3);
                                
                                if (!this.isClear(var3_2, var12_8)) {
                                    return NoneSingleSafeMode.NONE;
                                }
                            
                                var13_10 = new BlockPos.MutableBlockPos();
                                
                                var13_10.setWithOffset((Vec3i)var3_2, 0, -1, 0);
                                v2 = new Object[2];
                                v2[1] = var13_10;
                                v2[0] = var9_7;
                                v3 = ClientComponent129.e(v2);
                            
                                {
                                    if (v3) break block84;
                                    return NoneSingleSafeMode.NONE;
                                }
                            }
                            v6 = new Object[2];
                            v6[1] = var13_10;
                            v6[0] = var7_6;
                            var14_11 = ClientComponent129.g(v6);
                            var15_12 = 0;
                            var16_13 = null;
                            for (Direction var18_16 : Direction.Plane.HORIZONTAL) {
                                
                                var13_10.set((Vec3i)var3_2).move(var18_16);
                            
                                {
                                    v12 = new Object[2];
                                    v12[1] = var13_10;
                                    v12[0] = var9_7;
                                    v13 = ClientComponent129.e(v12);
                                    if (!v13) ** GOTO lbl82
                                }
                                v14 = var14_11;
                                if (!v14) continue;
                                v15 = new Object[2];
                                v15[1] = var13_10;
                                v15[0] = var7_6;
                                
                                if (ClientComponent129.g(v15)) continue;
                            
                                var14_11 = false;
                                
                                continue;
lbl82:
                                // 1 sources

                                ++var15_12;
                            
                                var16_13 = var18_16;
                            }
                            
                            
                            if (var15_12 != 0) break block85;
                        
                        
                            {
                                if (!var14_11) break block86;
                            }
                            v21 = NoneSingleSafeMode.SINGLE_SAFE;
                            return v21;
                        }
                        v21 = NoneSingleSafeMode.SINGLE_UNSAFE;
                        return v21;
                    }
                    
                    
                    if (var15_12 != true) return NoneSingleSafeMode.NONE;
                
                    v23 = var4_4;
                
                    
                    
                    if (!v23) {
                        return NoneSingleSafeMode.NONE;
                    }
                
                
                    var13_10.set((Vec3i)var3_2).move(var16_13);
                    
                    
                    if (!this.isClear((BlockPos)var13_10, var12_8)) {
                        return NoneSingleSafeMode.NONE;
                    }
                
                
                    var17_15 = var13_10.getX();
                    var18_17 = var13_10.getY();
                    var19_18 = var13_10.getZ();
                    
                    var13_10.move(Direction.DOWN);
                    v29 = new Object[2];
                    v29[1] = var13_10;
                    v29[0] = var9_7;
                    v30 = ClientComponent129.e(v29);
                
                    {
                        if (v30) break block89;
                        return NoneSingleSafeMode.NONE;
                    }
                }
                
                
                if (!var14_11) break block90;
            
                v34 = new Object[2];
                v34[1] = var13_10;
                v34[0] = var7_6;
                v35 = ClientComponent129.g(v34);
            
                
                if (v35) break block90;
            
                var14_11 = false;
            }
            for (Direction var21_20 : Direction.Plane.HORIZONTAL) {
                block92: {
                    
                    
                    if (var21_20 == var16_13.getOpposite()) {
                        continue;
                    }
                
                
                    var13_10.set(var17_15, var18_17, var19_18).move(var21_20);
                    
                    v40 = new Object[2];
                    v40[1] = var13_10;
                    v40[0] = var9_7;
                    v41 = ClientComponent129.e(v40);
                
                    {
                        if (v41) break block92;
                        return NoneSingleSafeMode.NONE;
                    }
                }
                
                
                if (!var14_11) continue;
            
                v45 = new Object[2];
                v45[1] = var13_10;
                v45[0] = var7_6;
                v46 = ClientComponent129.g(v45);
            
                
                if (v46) continue;
            
                var14_11 = false;
            }
            
            v49 = var2_5;
        
            {
                if (v49 == null) break block93;
            }
            var2_5.set(var17_15, var18_17, var19_18);
        }
        
        if (var14_11) {
            v52 = NoneSingleSafeMode.DOUBLE_SAFE;
            return v52;
        }
    
        v52 = NoneSingleSafeMode.DOUBLE_UNSAFE;
        return v52;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isAir(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x409974EA4477L;
            long l2 = l ^ 0x52EDEE634AF9L;
            CallSite callSite = ZkmStringPool.a("r", (long)-9057201200216545320L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent80.a(objectArray);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = WorldImpl.l.level.getBlockState(blockPos).isAir();
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isClear(BlockPos blockPos, int n) {
        long l = a ^ 0xD7BCFAD697AL;
        long l2 = l ^ 0x1F0F552467F4L;
        CallSite callSite = ZkmStringPool.a("r", (long)-5817781432707265835L, (long)l);
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            return false;
        }
    
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        int i = 0;
        while (i < n) {
            block12: {
                
                mutableBlockPos.set((Vec3i)blockPos).move(Direction.UP, i);
            
                {
                    if (WorldImpl.l.level.getBlockState((BlockPos)mutableBlockPos).isAir()) break block12;
                    return false;
                }
            }
            ++i;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isReplaceable(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x3B432DF3EF45L;
            long l2 = l ^ 0x2937B77AE1CBL;
            CallSite callSite = ZkmStringPool.a("r", (long)2989300143573978346L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent80.a(objectArray);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = WorldImpl.l.level.getBlockState(blockPos).canBeReplaced();
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean blocksMovement(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x7119C17DEEA4L;
            long l2 = l ^ 0x636D5BF4E02AL;
            CallSite callSite = ZkmStringPool.a("r", (long)2926612973831998731L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent80.a(objectArray);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = WorldImpl.l.level.getBlockState(blockPos).isRedstoneConductor((BlockGetter)WorldImpl.l.level, blockPos);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isSolidBlock(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x48CDABA7FDECL;
            long l2 = l ^ 0x5AB9312EF362L;
            CallSite callSite = ZkmStringPool.a("r", (long)4311443658241236547L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent80.a(objectArray);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = WorldImpl.l.level.getBlockState(blockPos).isRedstoneConductor((BlockGetter)WorldImpl.l.level, blockPos);
        return bl;
    }

    @Override
    public BlockState getBlockState(BlockPos blockPos) {
        long l = a ^ 0x53B8B5F3F56BL;
        long l2 = l ^ 0x41CC2F7AFBE5L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            return null;
        }
    
        return WorldImpl.l.level.getBlockState(blockPos);
    }

    @Override
    public Block getBlock(BlockPos blockPos) {
        long l = a ^ 0x4FC2197A2F0FL;
        long l2 = l ^ 0x5DB683F32181L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            return null;
        }
    
        return WorldImpl.l.level.getBlockState(blockPos).getBlock();
    }

    @Override
    public double getBlastResistance(BlockPos blockPos) {
        long l = a ^ 0x4A3539EE01EEL;
        long l2 = l ^ 0x5841A3670F60L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            return 0.0;
        }
    
        return WorldImpl.l.level.getBlockState(blockPos).getBlock().getExplosionResistance();
    }

    @Override
    public boolean isUnbreakable(BlockPos blockPos) {
        long l = a ^ 0x492AA58467E4L;
        long l2 = l ^ 0x7FAD1960B3EDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = blockPos;
        objectArray[0] = l2;
        return ClientComponent155.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canBreak(BlockPos blockPos) {
        boolean bl;
        long l;
        block9: {
            l = a ^ 0x1CE0D12501FEL;
            long l2 = l ^ 0xE944BAC0F70L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4051261611068448175L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            boolean bl2 = ClientComponent80.a(objectArray);
            if (callSite == null) return bl2;
            if (bl2) break block9;
            return false;
        
        }
        BlockState blockState = WorldImpl.l.level.getBlockState(blockPos);
        
        bl = blockState.isAir();
    
        {
            if (bl) return false;
        }
        
        float f = blockState.getDestroySpeed((BlockGetter)WorldImpl.l.level, blockPos) - 0.0f;
        if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) < 0) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canPlaceAt(BlockPos blockPos) {
        boolean bl;
        CallSite callSite;
        long l;
        block14: {
            block12: {
                block13: {
                    l = a ^ 0x54AE1B475855L;
                    long l2 = l ^ 0x46DA81CE56DBL;
                    callSite = ZkmStringPool.a("r", (long)-7031157740219859974L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    bl = ClientComponent80.a(objectArray);
                    if (callSite == null) break block12;
                
                    {
                        if (bl) break block13;
                        return false;
                    }
                }
                bl = WorldImpl.l.level.getBlockState(blockPos).canBeReplaced();
            }
            
            if (callSite == null) break block14;
        
            {
                if (!bl) return false;
            }
            bl = WorldImpl.l.level.getBlockState(blockPos).isRedstoneConductor((BlockGetter)WorldImpl.l.level, blockPos);
        }
        
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    @Override
    public boolean isValidPlacement(BlockPos blockPos, Block block) {
        return block.defaultBlockState().canSurvive((LevelReader)WorldImpl.l.level, blockPos);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isInWorldBounds(BlockPos blockPos) {
        boolean bl;
        block5: {
            long l = a ^ 0x2C89A88E8E36L;
            long l2 = l ^ 0x3EFD320780B8L;
            CallSite callSite = ZkmStringPool.a("r", (long)5192429841063685529L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent80.a(objectArray);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = WorldImpl.l.level.isInWorldBounds(blockPos);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isRegionLoaded(BlockPos blockPos) {
        int n;
        block5: {
            block6: {
                long l = a ^ 0x50E5AD82387AL;
                long l2 = l ^ 0x4291370B36F4L;
                CallSite callSite = ZkmStringPool.a("r", (long)-125173892662584363L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                n = ClientComponent80.a(objectArray);
                if (callSite == null) break block5;
            
                if (n != 0) break block6;
                return false;
            }
            n = blockPos.getX() >> 4;
        }
        int n2 = n;
        int n3 = blockPos.getZ() >> 4;
        return WorldImpl.l.level.getChunkSource().hasChunk(n2, n3);
    }

    @Override
    public int getRenderDistance() {
        return ClientComponent153.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isInRenderDistance(BlockPos blockPos) {
        int n;
        int n2;
        block21: {
            BlockPos blockPos2;
            int n3;
            CallSite callSite;
            long l;
            block20: {
                int n4;
                block18: {
                    block19: {
                        l = a ^ 0x1EACEBD9004BL;
                        long l2 = l ^ 0xCD871500EC5L;
                        callSite = ZkmStringPool.a("r", (long)-4147246485984336924L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        n4 = ClientComponent80.a(objectArray);
                        if (callSite == null) break block18;
                    
                        {
                            if (n4 != 0) break block19;
                            return false;
                        }
                    }
                    n4 = this.getRenderDistance();
                }
                n3 = n4;
                blockPos2 = WorldImpl.l.player.blockPosition();
                
                n2 = Math.abs(blockPos.getX() - blockPos2.getX());
                n = n3 * 16;
                if (callSite == null) break block20;
            
                {
                    if (n2 > n) return false;
                }
                n2 = Math.abs(blockPos.getY() - blockPos2.getY());
                n = n3 * 16;
            }
            
            if (callSite == null) break block21;
        
            {
                if (n2 > n) return false;
                n2 = Math.abs(blockPos.getZ() - blockPos2.getZ());
            }
            n = n3 * 16;
        }
        if (n2 > n) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canMine(BlockPos blockPos) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = a ^ 0x1D9F4356657FL;
            callSite = ZkmStringPool.a("r", (long)-6681645880692062512L, (long)l);
            
            bl = this.canBreak(blockPos);
            if (callSite == null) break block7;
        
            {
                if (!bl) return false;
            }
            bl = this.isUnbreakable(blockPos);
        }
        
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    @Override
    public float getHardness(BlockPos blockPos) {
        long l = a ^ 0x2A33DBD871CBL;
        long l2 = l ^ 0x384741517F45L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            return 0.0f;
        }
    
        return WorldImpl.l.level.getBlockState(blockPos).getDestroySpeed((BlockGetter)WorldImpl.l.level, blockPos);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isBeingMined(BlockPos blockPos, boolean bl) {
        boolean bl2;
        long l;
        block5: {
            long l2;
            long l3 = l2 = a ^ 0x9376EEC42L;
            long l4 = l3 ^ 0x127DADE7E2CCL;
            l = l3 ^ 0x1589D7473F5EL;
            CallSite callSite = ZkmStringPool.a("r", (long)3061071083334356973L, (long)l2);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            bl2 = ClientComponent80.a(objectArray);
            if (callSite == null) return bl2;
        
            if (bl2) break block5;
            return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = bl;
        objectArray[0] = l;
        bl2 = ClientComponent154.a.a(objectArray).containsKey(blockPos);
        return bl2;
    }

    @Override
    public boolean hasBlockEntity(BlockPos blockPos) {
        boolean bl;
        long l;
        block5: {
            boolean bl2;
            block4: {
                l = a ^ 0x6CC5AEC86EF4L;
                long l2 = l ^ 0x7EB13441607AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6283234917132546725L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                bl2 = ClientComponent80.a(objectArray);
                if (callSite == null) break block4;
                if (bl2) break block5;
            
                bl2 = false;
            }
            return bl2;
        }
        
        bl = WorldImpl.l.level.getBlockEntity(blockPos) != null;
    
        return bl;
    }

    @Override
    public BlockEntity getBlockEntity(BlockPos blockPos) {
        long l = a ^ 0x6B3841CA32CFL;
        long l2 = l ^ 0x794CDB433C41L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            return null;
        }
    
        return WorldImpl.l.level.getBlockEntity(blockPos);
    }

    @Override
    public Iterable getBlockEntities() {
        return ClientComponent153.a(new Object[0]);
    }

    @Override
    public Vec3 findVisiblePointOnBlock(BlockPos blockPos, Vec3 vec3) {
        Vec3 vec32;
        block3: {
            long l = a ^ 0x2463D93C933FL;
            double d = Double.MAX_VALUE;
            Vec3 vec33 = Vec3.atCenterOf((Vec3i)blockPos);
            Direction[] directionArray = Direction.values();
            CallSite callSite = ZkmStringPool.a("r", (long)6126654181199523984L, (long)l);
            for (Direction direction : directionArray) {
                Vec3 vec34;
                vec32 = vec34 = Vec3.atCenterOf((Vec3i)blockPos).add(Vec3.atLowerCornerOf((Vec3i)direction.getUnitVec3i()).scale(0.5));
                if (callSite == null) break block3;
                double d2 = vec32.distanceTo(vec3);
                
                if (!(d2 < d)) continue;
            
                d = d2;
                vec33 = vec34;
            }
            vec32 = vec33;
        }
        return vec32;
    }
}

