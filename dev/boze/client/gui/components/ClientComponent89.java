/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent126;
import dev.boze.client.gui.components.ClientComponent87;
import dev.boze.client.utils.VectorHelper5;
import dev.boze.client.utils.VectorHelper6;
import dev.boze.client.utils.VectorHelper8;
import dev.boze.client.utils.access.ClientAccessor25;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent89
implements ClientAccessor25 {
    public static final ClientComponent89 a;
    private double b = 4.5;
    private double c = 0.0;
    private static final long d;
    private static final long e;

    private ClientComponent89() {
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        this.b = d;
        this.c = d2;
    }

    public void b(Object[] objectArray) {
        this.b = 4.5;
        this.c = 0.0;
    }

    @Override
    public BlockHitResult b(Object[] objectArray) {
        ArrayList arrayList = (ArrayList)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return VectorHelper5.a(new Object[]{arrayList});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public BlockHitResult c(Object[] objectArray) {
        BlockHitResult blockHitResult;
        block29: {
            Vec3 vec3;
            CallSite callSite;
            Vec3 vec32;
            long l;
            long l2;
            Direction direction;
            BlockPos blockPos;
            block27: {
                blockPos = (BlockPos)objectArray[0];
                direction = (Direction)objectArray[1];
                l2 = (Long)objectArray[2];
                long l3 = l2;
                long l4 = l3 ^ 0xB180A98CF8FL;
                long l5 = l3 ^ 0x7AE9E0564D62L;
                long l6 = l3 ^ 0x2281AC49DB5EL;
                l = l3 ^ 0xBE5EA8699D4L;
                vec32 = ClientComponent87.a(new Object[0]);
                CallSite callSite2 = ZkmStringPool.a("r", (long)-8121684212886351442L, (long)l2);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = 0.005;
                objectArray2[2] = direction;
                objectArray2[1] = l6;
                objectArray2[0] = blockPos;
                Vec3[] vec3Array = VectorHelper6.a(objectArray2);
                AABB aABB = new Vec3[vec3Array.length + 1];
                System.arraycopy(vec3Array, 0, aABB, 1, vec3Array.length);
                callSite = callSite2;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = direction;
                objectArray3[1] = l4;
                objectArray3[0] = blockPos;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = ClientComponent126.c(objectArray3);
                objectArray4[0] = vec32;
                aABB[0] = VectorHelper8.a(objectArray4);
                vec3 = null;
                double d = Double.MAX_VALUE;
                for (Vec3 vec33 : aABB) {
                    double d2;
                    double d3;
                    block28: {
                        boolean bl;
                        d3 = vec33.distanceTo(vec32);
                        
                        if (callSite != false) break block27;
                    
                        {
                            if (d3 > this.b) continue;
                        }
                        Object[] objectArray5 = new Object[4];
                        objectArray5[3] = blockPos;
                        objectArray5[2] = l5;
                        objectArray5[1] = vec33;
                        objectArray5[0] = vec32;
                        boolean bl2 = ClientComponent89.m(objectArray5);
                        
                        bl = bl2;
                    
                        {
                            if (bl) break block28;
                            if (d3 > this.c) continue;
                        }
                        d3 += 10.0;
                    }
                    
                    d2 = d3 == d ? 0 : (d3 < d ? -1 : 1);
                
                    if (d2 >= 0) continue;
                    vec3 = vec33;
                    d = d3;
                }
                
                if (vec3 == null) {
                    return null;
                }
            
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l;
            objectArray6[0] = blockPos;
            AABB aABB = ClientComponent126.d(objectArray6);
            
            blockHitResult = new BlockHitResult(vec3, direction, blockPos, aABB.contains(vec32));
            if (ZkmStringPool.a("r", (long)-8139860967733767039L, (long)l2) == false) break block29;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)-8252439357755111035L, (long)l2);
            }
        }
        return blockHitResult;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean m(Object[] objectArray) {
        boolean bl;
        BlockHitResult blockHitResult;
        CallSite callSite;
        BlockHitResult blockHitResult2;
        BlockPos blockPos;
        long l;
        block13: {
            block14: {
                Vec3 vec3 = (Vec3)objectArray[0];
                Vec3 vec32 = (Vec3)objectArray[1];
                l = (Long)objectArray[2];
                blockPos = (BlockPos)objectArray[3];
                l = d ^ l;
                blockHitResult2 = ClientComponent89.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ClientComponent89.l.player));
                callSite = ZkmStringPool.a("r", (long)1322854420373176479L, (long)l);
                
                blockHitResult = blockHitResult2;
                if (callSite == false) break block13;
            
                {
                    if (blockHitResult.getType() != HitResult.Type.MISS) break block14;
                    return true;
                }
            }
            blockHitResult = blockHitResult2;
        }
        
        bl = blockHitResult.getBlockPos().equals((Object)blockPos);
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            if (!blockHitResult2.getBlockPos().equals((Object)BlockPos.containing((Position)ClientComponent89.l.player.getEyePosition()))) return false;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean l(Object[] objectArray) {
        List list;
        boolean bl;
        long l;
        Direction direction;
        long l2;
        BlockPos blockPos;
        block15: {
            boolean bl2;
            boolean bl3;
            BlockPos blockPos2;
            long l3;
            block14: {
                long l4;
                block13: {
                    blockPos = (BlockPos)objectArray[0];
                    l2 = (Long)objectArray[1];
                    direction = (Direction)objectArray[2];
                    boolean bl4 = (Boolean)objectArray[3];
                    long l5 = l2;
                    l4 = l5 ^ 0x4B2CC519C5C9L;
                    l3 = l5 ^ 0x2C466F231B82L;
                    l = l5 ^ 0x4859CA6CF6D9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7713482828959087055L, (long)l2);
                    
                    boolean bl5 = bl4;
                    if (callSite == false) return bl5;
                    if (bl5) break block13;
                    return true;
                
                }
                blockPos2 = BlockPos.containing((double)ClientComponent89.l.player.getX(), (double)ClientComponent89.l.player.getEyeY(), (double)ClientComponent89.l.player.getZ());
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = blockPos2;
                objectArray2[0] = blockPos;
                if (!this.n(objectArray2)) break block14;
                return true;
            
            }
            VoxelShape voxelShape = ClientComponent89.l.level.getBlockState(blockPos).getCollisionShape((BlockGetter)ClientComponent89.l.level, blockPos);
            
            bl3 = voxelShape == Shapes.block();
        
            bl = bl3;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l3;
            objectArray3[2] = bl;
            objectArray3[1] = blockPos2;
            objectArray3[0] = blockPos;
            list = this.a(objectArray3);
            
            bl2 = list.contains(direction);
        
            if (bl2) break block15;
            return false;
        }
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = bl;
        objectArray4[3] = direction;
        objectArray4[2] = list;
        objectArray4[1] = blockPos;
        objectArray4[0] = l;
        
        if (this.o(objectArray4)) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean n(Object[] objectArray) {
        int n;
        int n2;
        block14: {
            CallSite callSite;
            long l;
            BlockPos blockPos;
            BlockPos blockPos2;
            block13: {
                blockPos2 = (BlockPos)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                l = (Long)objectArray[2];
                l = d ^ l;
                callSite = ZkmStringPool.a("r", (long)9129561901444178005L, (long)l);
                
                n2 = blockPos.getX();
                n = blockPos2.getX();
                if (callSite != false) break block13;
            
                {
                    if (n2 != n) return false;
                }
                n2 = blockPos.getY();
                n = blockPos2.getY();
            }
            
            if (callSite != false) break block14;
        
            {
                if (n2 != n) return false;
                n2 = blockPos.getZ();
            }
            n = blockPos2.getZ();
        }
        if (n2 != n) return false;
        return true;
    }

    private List a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockPos blockPos2 = (BlockPos)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = (l = d ^ l) ^ 0x936A85BC3D7L;
        int n = blockPos2.getX();
        int n2 = blockPos2.getY();
        int n3 = blockPos2.getZ();
        int n4 = blockPos.getX();
        int n5 = blockPos.getY();
        int n6 = blockPos.getZ();
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = bl;
        objectArray2[3] = n3 - n6;
        objectArray2[2] = l2;
        objectArray2[1] = n2 - n5;
        objectArray2[0] = n - n4;
        return this.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List b(Object[] var1_1) {
        block41: {
            block40: {
                block39: {
                    var3_2 = (Integer)var1_1[0];
                    var6_3 = (Integer)var1_1[1];
                    var4_4 = (Long)var1_1[2];
                    var2_5 = (Integer)var1_1[3];
                    var7_6 = (Boolean)var1_1[4];
                    var4_4 = ClientComponent89.d ^ var4_4;
                    var9_7 = new ArrayList<Direction>((int)ClientComponent89.e);
                    var8_8 = ZkmStringPool.a("r", (long)-5505214162635461250L, (long)var4_4);
                    
                    v0 = var7_6;
                
                    {
                        if (v0) break block39;
                        ** if (var3_2 != 0) goto lbl30
                    }
lbl-1000:
                    // 1 sources

                    {
                        var9_7.add(Direction.EAST);
                        var9_7.add(Direction.WEST);
                    }
lbl30:
                    // 2 sources

                    
                    
                    if (var2_5 != 0) break block39;
                
                    var9_7.add(Direction.SOUTH);
                    var9_7.add(Direction.NORTH);
                
                }
                
                
                if (var6_3 == 0) {
                }
                ** GOTO lbl-1000
            
                var9_7.add(Direction.UP);
                var9_7.add(Direction.DOWN);
            
                
            
lbl-1000:
                // 1 sources

                {
                    var9_7.add(var6_3 > 0 ? Direction.UP : Direction.DOWN);
                }
                
                v11 = var3_2;
            
                {
                    if (v11 == 0) break block40;
                    var9_7.add(var3_2 > 0 ? Direction.EAST : Direction.WEST);
                }
            }
            
            if (var2_5 == 0) break block41;
        
            {
                var9_7.add(var2_5 > 0 ? Direction.SOUTH : Direction.NORTH);
            }
        }
        return var9_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean o(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        List list = (List)objectArray[2];
        Direction direction = (Direction)objectArray[3];
        boolean bl = (Boolean)objectArray[4];
        l = d ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)5594239677099938629L, (long)l);
        if (bl) {
            VoxelShape voxelShape;
            BlockPos blockPos2 = blockPos.relative(direction);
            BlockState blockState = ClientComponent89.l.level.getBlockState(blockPos2);
            
            voxelShape = blockState.getCollisionShape((BlockGetter)ClientComponent89.l.level, blockPos2);
        
            {
                if (voxelShape != Shapes.block()) return false;
            }
            
            if (blockState.getCollisionShape((BlockGetter)ClientComponent89.l.level, blockPos2).isEmpty()) return false;
            return true;
        
        }
        Iterator iterator = list.iterator();
        while (true) {
            boolean bl2;
            boolean bl3;
            if (!iterator.hasNext()) return true;
            Direction direction2 = (Direction)iterator.next();
            BlockPos blockPos3 = blockPos.relative(direction2);
            BlockState blockState = ClientComponent89.l.level.getBlockState(blockPos3);
            
            bl3 = blockState.getCollisionShape((BlockGetter)ClientComponent89.l.level, blockPos3) == Shapes.block();
        
            boolean bl4 = bl3;
            
            bl2 = bl4;
        
            {
                if (!bl2) return false;
                if (blockState.getCollisionShape((BlockGetter)ClientComponent89.l.level, blockPos3).isEmpty()) continue;
            }
            break;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 99586455490743L;
        long l = d ^ 0x16101980E572L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -9173679264248713353L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new ClientComponent89();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

