/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BedPart
 *  net.minecraft.world.level.block.state.properties.Property
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BlockHelper11;
import dev.boze.client.utils.BlockHelper12;
import dev.boze.client.utils.BlockHelper13;
import dev.boze.client.utils.data.CollectionHolder3;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.Property;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientHelper11 {
    private static final Comparator a;
    private static final long b;
    private static final long c;

    public static List a(Object[] objectArray) {
        Level level = (Level)objectArray[0];
        Collection collection = (Collection)objectArray[1];
        long l = (Long)objectArray[2];
        ToDoubleFunction toDoubleFunction = (ToDoubleFunction)objectArray[3];
        long l2 = (l = b ^ l) ^ 0x2D495335DFDEL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (int)c;
        objectArray2[3] = toDoubleFunction;
        objectArray2[2] = collection;
        objectArray2[1] = l2;
        objectArray2[0] = level;
        return ClientHelper11.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List b(Object[] objectArray) {
        Level level = (Level)objectArray[0];
        long l = (Long)objectArray[1];
        Collection collection = (Collection)objectArray[2];
        ToDoubleFunction toDoubleFunction = (ToDoubleFunction)objectArray[3];
        int n = (Integer)objectArray[4];
        long l2 = l = b ^ l;
        long l3 = l2 ^ 0x20DD076AC9D9L;
        long l4 = l2 ^ 0x3581BEA37E20L;
        long l5 = l2 ^ 0x466C1CE1B567L;
        List<BlockPos> list = collection.stream().map(BlockPos::immutable).distinct().sorted(a).toList();
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        ArrayList<BlockHelper11> arrayList = new ArrayList<BlockHelper11>();
        Iterator<BlockPos> iterator = list.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)7004378949692970201L, (long)l);
        while (true) {
            CollectionHolder3 collectionHolder3;
            ArrayList<BlockPos> arrayList2;
            block26: {
                CollectionHolder3 collectionHolder32;
                block25: {
                    boolean bl;
                    Direction direction;
                    BlockState blockState;
                    if (!iterator.hasNext()) {
                        return List.copyOf(arrayList);
                    }
                    BlockPos blockPos2 = iterator.next();
                    
                    if (hashSet.contains(blockPos2)) {
                        continue;
                    }
                
                    BlockState blockState2 = level.getBlockState(blockPos2);
                    
                    blockState = blockState2;
                
                    {
                        if (!(blockState.getBlock() instanceof BedBlock)) continue;
                    }
                    Direction direction2 = (Direction)blockState2.getValue((Property)BedBlock.FACING);
                    
                    direction = blockState2.getValue((Property)BedBlock.PART) == BedPart.FOOT ? direction2 : direction2.getOpposite();
                
                    Direction direction3 = direction;
                    BlockPos blockPos3 = blockPos2.relative(direction3).immutable();
                    
                    if (!(level.getBlockState(blockPos3).getBlock() instanceof BedBlock)) {
                        continue;
                    }
                
                    arrayList2 = new ArrayList<BlockPos>(List.of(blockPos2, blockPos3));
                    arrayList2.sort(a);
                    hashSet.addAll(arrayList2);
                    Level level2 = level;
                    boolean bl2 = arrayList2.stream().anyMatch(blockPos -> {
                        long l = b ^ 0x4FB2712C2EFDL;
                        long l2 = l ^ 0x4AEF51D819ACL;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l2;
                        objectArray[1] = blockPos;
                        objectArray[0] = level2;
                        return ClientHelper11.a(objectArray);
                    });
                    
                    bl = bl2;
                
                    {
                        if (!bl) break block25;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = toDoubleFunction;
                    objectArray2[1] = l4;
                    objectArray2[0] = arrayList2;
                    arrayList.add(new BlockHelper11(arrayList2, List.of(), ClientHelper11.c(objectArray2), true, false));
                    continue;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = arrayList2;
                objectArray3[1] = l3;
                objectArray3[0] = level;
                collectionHolder3 = ClientHelper11.a(objectArray3);
                
                collectionHolder32 = collectionHolder3;
            
                {
                    if (!collectionHolder32.cb()) break block26;
                }
                arrayList.add(new BlockHelper11(arrayList2, List.of(), List.of(), false, true));
                continue;
            }
            ArrayList<BlockPos> arrayList3 = arrayList2;
            List<BlockPos> list2 = collectionHolder3.ca().stream().filter(blockPos -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = b ^ 0x1CA638B083EEL;
                        CallSite callSite = ZkmStringPool.a("r", (long)-1246162585759786151L, (long)l);
                        
                        bl = arrayList3.contains(blockPos);
                        if (callSite == null) break block2;
                        if (bl) break block3;
                    
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            }).sorted(a).toList();
            ArrayList<BlockPos> arrayList4 = arrayList2;
            Level level3 = level;
            List<BlockPos> list3 = collectionHolder3.ca().stream().filter(blockPos -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = b ^ 0x5549E521E6A6L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-8359538163152667119L, (long)l);
                        
                        bl = arrayList4.contains(blockPos);
                        if (callSite == null) break block2;
                        if (bl) break block3;
                    
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            }).filter(blockPos -> {
                long l = b ^ 0xF8750FDE29L;
                long l2 = l ^ 0x5A555FBE978L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = blockPos;
                objectArray[0] = level3;
                return ClientHelper11.a(objectArray);
            }).sorted(a).toList();
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = toDoubleFunction;
            objectArray4[3] = list3;
            objectArray4[2] = arrayList2;
            objectArray4[1] = collectionHolder3.ca();
            objectArray4[0] = l5;
            List list4 = ClientHelper11.d(objectArray4);
            arrayList.add(new BlockHelper11(arrayList2, list2, list4, false, false));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static CollectionHolder3 a(Object[] objectArray) {
        Level level = (Level)objectArray[0];
        long l = (Long)objectArray[1];
        List list = (List)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = (l = b ^ l) ^ 0x22089E7A363AL;
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        HashSet<BlockPos> hashSet2 = new HashSet<BlockPos>(list);
        ArrayDeque<BlockPos> arrayDeque = new ArrayDeque<BlockPos>(list);
        CallSite callSite = ZkmStringPool.a("r", (long)-4390767547797801219L, (long)l);
        block16: while (!arrayDeque.isEmpty()) {
            BlockPos blockPos = (BlockPos)arrayDeque.remove();
            hashSet.add(blockPos);
            if (hashSet.size() > n) {
                return new CollectionHolder3(Set.of(), true);
            }
            Direction[] directionArray = Direction.values();
            int n2 = directionArray.length;
            int n3 = 0;
            while (true) {
                block21: {
                    Direction direction;
                    block20: {
                        if (n3 >= n2) continue block16;
                        direction = directionArray[n3];
                        
                        if (direction != Direction.DOWN) break block20;
                        break block21;
                    
                    }
                    BlockPos blockPos2 = blockPos.relative(direction).immutable();
                    
                    
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l2;
                    objectArray2[1] = blockPos2;
                    objectArray2[0] = level;
                    if (ClientHelper11.b(objectArray2)) break block21;
                
                
                    {
                        if (hashSet.contains(blockPos2)) break block21;
                    }
                    boolean bl = hashSet2.add(blockPos2);
                    
                    
                    if (!bl) break block21;
                
                    arrayDeque.add(blockPos2);
                
                }
                ++n3;
            }
            break;
        }
        return new CollectionHolder3(Set.copyOf(hashSet), false);
    }

    private static List c(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        ToDoubleFunction toDoubleFunction = (ToDoubleFunction)objectArray[2];
        long l2 = l = b ^ l;
        long l3 = l2 ^ 0xC221E17FD06L;
        long l4 = l2 ^ 0x1BEDC64FEF32L;
        double d = Double.POSITIVE_INFINITY;
        ArrayList<BlockHelper12> arrayList = new ArrayList<BlockHelper12>();
        Iterator iterator = list.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)8424486065409835268L, (long)l);
        while (iterator.hasNext()) {
            double d2;
            BlockPos blockPos;
            block10: {
                blockPos = (BlockPos)iterator.next();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l3;
                objectArray2[0] = toDoubleFunction.applyAsDouble(blockPos);
                d2 = ClientHelper11.a(objectArray2);
                
                if (!Double.isFinite(d2)) {
                    continue;
                }
            
                
                if (!(d2 + 1.0E-6 < d)) break block10;
            
                d = d2;
                arrayList.clear();
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d;
            objectArray3[1] = d2;
            objectArray3[0] = l4;
            
            
            if (!ClientHelper11.c(objectArray3)) continue;
        
            arrayList.add(new BlockHelper12(blockPos, List.of(blockPos), d2));
        
        }
        return List.copyOf(arrayList);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List d(Object[] var0) {
        var2_1 = (Long)var0[0];
        var4_2 = (Set)var0[1];
        var6_3 = (List)var0[2];
        var1_4 = (List)var0[3];
        var5_5 = (ToDoubleFunction)var0[4];
        v0 = var2_1 = ClientHelper11.b ^ var2_1;
        var7_6 = v0 ^ 140530194658881L;
        var9_7 = v0 ^ 114350887871605L;
        var12_8 = new HashMap<Object, Double>();
        var11_9 = ZkmStringPool.a("r", (long)-4634561784425379261L, (long)var2_1);
        var13_10 = new HashMap<BlockPos, BlockPos>();
        var14_11 = new PriorityQueue<BlockHelper13>(Comparator.comparingDouble((ToDoubleFunction<BlockHelper13>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, cd(), (Ldev/boze/client/utils/BlockHelper13;)D)()).thenComparing((Function<BlockHelper13, BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, cc(), (Ldev/boze/client/utils/BlockHelper13;)Lnet/minecraft/core/BlockPos;)(), ClientHelper11.a));
        for (Direction[] var16_14 : var6_3) {
            v1 = new Object[2];
            v1[1] = var7_6;
            v1[0] = var5_5.applyAsDouble(var16_14);
            var17_15 = ClientHelper11.a(v1);
            
            
            v2 = Double.isFinite(var17_15);
        
            if (!v2) {
                continue;
            }
        
            var12_8.put(var16_14, var17_15);
            var14_11.add(new BlockHelper13((BlockPos)var16_14, var17_15));
        }
        while (!var14_11.isEmpty()) {
            var15_12 = (BlockHelper13)var14_11.remove();
            
            v5 = var15_12.cd();
        
            {
                if (v5 > var12_8.getOrDefault(var15_12.cc(), Infinity) + 1.0E-6) continue;
            }
            for (Direction var19_20 : Direction.values()) {
                block70: {
                    var20_23 = var15_12.cc().relative(var19_20).immutable();
                    if (!var4_2.contains(var20_23)) continue;
                    v8 = new Object[2];
                    v8[1] = var7_6;
                    v8[0] = var5_5.applyAsDouble(var20_23);
                    var21_25 = ClientHelper11.a(v8);
                    
                    v9 = var21_25;
                
                    {
                        if (!Double.isFinite(v9)) continue;
                    }
                    var23_26 = var15_12.cd() + var21_25;
                    var25_28 = var12_8.getOrDefault(var20_23, Infinity);
                    var27_29 = (BlockPos)var13_10.get(var20_23);
                    
                    v12 = new Object[3];
                    v12[2] = var25_28;
                    v12[1] = var23_26;
                    v12[0] = var9_7;
                    if (ClientHelper11.c(v12)) {
                    }
                    ** GOTO lbl-1000
                
                    {
                        if (var27_29 == null) ** GOTO lbl-1000
                        ** if (ClientHelper11.a.compare(var15_12.cc(), var27_29) >= 0) goto lbl-1000
                    }
lbl-1000:
                    // 2 sources

                    {
                        v16 = true;
                        ** GOTO lbl94
                    }
lbl-1000:
                    // 2 sources

                    {
                        v16 = false;
                    }
lbl94:
                    // 2 sources

                    var28_30 = v16;
                    
                    cfr_temp_0 = var23_26 + 1.0E-6 - var25_28;
                    v17 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                
                    {
                        if (v17 < 0) break block70;
                        v22 = var28_30;
                    }
                    if (!v22) continue;
                }
                var12_8.put(var20_23, var23_26);
                var13_10.put(var20_23, var15_12.cc());
                var14_11.add(new BlockHelper13(var20_23, var23_26));
            }
        }
        var29_31 = var12_8;
        var15_13 = var1_4.stream().mapToDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$findCandidates$0(java.util.Map net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)(var29_31)).min().orElse(Infinity);
        
        if (!Double.isFinite(var15_13)) {
            return List.of();
        }
    
        var17_17 = new ArrayList<BlockHelper12>();
        var18_19 = var1_4.iterator();
        while (true) {
            if (!var18_19.hasNext()) {
                return List.copyOf(var17_17);
            }
            var19_22 = (BlockPos)var18_19.next();
            var20_24 = var12_8.getOrDefault(var19_22, Infinity);
            
            v24 = new Object[3];
            v24[2] = var15_13;
            v24[1] = var20_24;
            v24[0] = var9_7;
            if (!ClientHelper11.c(v24)) {
                continue;
            }
        
            var22_32 = new ArrayList<BlockPos>();
            var23_27 = new HashSet<BlockPos>();
            var24_33 = var19_22;
            while (var24_33 != null) {
                
                
                v26 = var23_27.add(var24_33);
            
            
                {
                    if (!v26) break;
                    var22_32.add(var24_33);
                    if (var6_3.contains(var24_33)) break;
                }
                var24_33 = (BlockPos)var13_10.get(var24_33);
            }
            
            
            if (var22_32.isEmpty()) continue;
        
            v33 = var6_3.contains(var22_32.get(var22_32.size() - 1));
        
            
            
            if (!v33) continue;
        
            var17_17.add(new BlockHelper12(var19_22, var22_32, var20_24));
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        Level level = (Level)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = b ^ l) ^ 0x2B1ECE9FC4DCL;
        Direction[] directionArray = Direction.values();
        int n = directionArray.length;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)3600299405381927963L, (long)l);
        do {
            block9: {
                if (n2 >= n) return false;
                Direction direction = directionArray[n2];
                
                if (callSite == null) continue;
            
                {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l2;
                    objectArray2[1] = blockPos.relative(direction);
                    objectArray2[0] = level;
                    boolean bl = ClientHelper11.b(objectArray2);
                    if (!bl) break block9;
                    return true;
                }
            }
            ++n2;
        } while (callSite != null);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(Object[] objectArray) {
        boolean bl;
        Level level = (Level)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l = (Long)objectArray[2];
        l = b ^ l;
        BlockState blockState = level.getBlockState(blockPos);
        CallSite callSite = ZkmStringPool.a("r", (long)-7000969458181428422L, (long)l);
        
        bl = blockState.isAir();
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (!blockState.getCollisionShape((BlockGetter)level, blockPos).isEmpty()) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double a(Object[] objectArray) {
        int n;
        double d;
        block14: {
            CallSite callSite;
            long l;
            block13: {
                d = (Double)objectArray[0];
                l = (Long)objectArray[1];
                l = b ^ l;
                callSite = ZkmStringPool.a("r", (long)-2156463183905630209L, (long)l);
                
                n = Double.isFinite(d);
                if (callSite == null) break block13;
            
                {
                    if (n == 0) return Double.POSITIVE_INFINITY;
                }
                double d2 = d - 0.0;
                n = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
            }
            
            if (callSite == null) break block14;
        
            {
                if (n <= 0) return Double.POSITIVE_INFINITY;
                double d3 = d - Double.MAX_VALUE;
                n = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
            }
        }
        if (n >= 0) return Double.POSITIVE_INFINITY;
        double d4 = d;
        return d4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] objectArray) {
        double d;
        double d2;
        long l;
        block19: {
            double d3;
            block18: {
                CallSite callSite;
                block16: {
                    block17: {
                        l = (Long)objectArray[0];
                        d2 = (Double)objectArray[1];
                        d = (Double)objectArray[2];
                        l = b ^ l;
                        callSite = ZkmStringPool.a("r", (long)-1142045242015300149L, (long)l);
                        
                        d3 = d2 == d ? 0 : (d2 > d ? 1 : -1);
                        if (callSite == null) break block16;
                    
                        {
                            if (d3 != false) break block17;
                            return true;
                        }
                    }
                    d3 = (double)Double.isFinite(d2);
                }
                
                if (callSite == null) return (boolean)d3;
            
                {
                    if (d3 == false) break block18;
                    if (Double.isFinite(d)) break block19;
                }
            }
            d3 = 0.0;
            return (boolean)d3;
        }
        
        if (!(Math.abs(d2 - d) <= 1.0E-6 * Math.max(1.0, Math.max(Math.abs(d2), Math.abs(d))))) return false;
        return true;
    
    }

    private static /* synthetic */ double lambda$findCandidates$0(Map map, BlockPos blockPos) {
        return map.getOrDefault(blockPos, Double.POSITIVE_INFINITY);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 124777154243581L;
        long l = b ^ 0x646AE6521196L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2469652280459093679L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Comparator.comparingInt(blockPos -> blockPos.getX()).thenComparingInt(blockPos -> blockPos.getY()).thenComparingInt(blockPos -> blockPos.getZ());
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

