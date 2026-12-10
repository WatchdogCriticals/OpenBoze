/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.RespawnAnchorBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  org.joml.Vector3fc
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.PacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.joml.Vector3fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent37
implements MinecraftAccessor {
    public static ConcurrentHashMap a;
    private static final long b;
    private static final Map e;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static PacketHelper a(Object[] objectArray) {
        BlockPos blockPos;
        int n;
        int n2;
        int n3;
        long l;
        long l2;
        int n4;
        long l3;
        int n5;
        InteractionHand interactionHand;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        BlockPos blockPos2;
        block8: {
            block9: {
                blockPos2 = (BlockPos)objectArray[0];
                bl4 = (Boolean)objectArray[1];
                bl3 = (Boolean)objectArray[2];
                bl2 = (Boolean)objectArray[3];
                bl = (Boolean)objectArray[4];
                interactionHand = (InteractionHand)objectArray[5];
                n5 = (Integer)objectArray[6];
                l3 = (Long)objectArray[7];
                long l4 = l3 = b ^ l3;
                long l5 = l4 ^ 0x1D61CEFE2810L;
                long l6 = l4 ^ 0x21AE15DE443AL;
                n4 = (int)(l6 >>> 56);
                l2 = l6 << 8 >>> 8;
                l = l4 ^ 0x7CCB0A702229L;
                long l7 = l4 ^ 0x34B1E48614BDL;
                n3 = (int)(l7 >>> 48);
                n2 = (int)(l7 << 16 >>> 48);
                n = (int)(l7 << 32 >>> 32);
                CallSite callSite = ZkmStringPool.a("r", (long)-9081582575246581647L, (long)l3);
                
                blockPos = blockPos2;
                if (callSite == false) break block8;
            
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = blockPos;
                objectArray2[0] = l5;
                if (ClientComponent37.a(objectArray2)) break block9;
                return null;
            }
            blockPos = blockPos2;
        }
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = bl;
        objectArray3[4] = n;
        objectArray3[3] = (int)((short)n2);
        objectArray3[2] = (int)((short)n3);
        objectArray3[1] = bl2;
        objectArray3[0] = blockPos;
        Direction direction = ClientComponent37.a(objectArray3);
        
        if (direction == null) {
            return null;
        }
    
        BlockPos blockPos3 = blockPos2.relative(direction);
        Direction direction2 = direction.getOpposite();
        Vec3 vec3 = new Vec3((double)blockPos3.getX() + 0.5, (double)blockPos3.getY() + 0.5, (double)blockPos3.getZ() + 0.5).add(new Vec3((Vector3fc)direction2.step()).scale(0.5));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = vec3;
        float[] fArray = ClientComponent102.a(objectArray4);
        return new PacketHelper(blockPos3, direction2, fArray[0], fArray[1], interactionHand, (byte)n4, bl3, l2, bl4, n5);
    }

    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x4D1BD3AAB591L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = false;
        objectArray2[1] = blockPos;
        objectArray2[0] = l2;
        return ClientComponent37.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        int n;
        int n2;
        int n3;
        boolean bl2;
        boolean bl3;
        BlockPos blockPos;
        long l;
        block49: {
            block50: {
                boolean bl4;
                block48: {
                    boolean bl5;
                    boolean bl6;
                    l = (Long)objectArray[0];
                    blockPos = (BlockPos)objectArray[1];
                    bl3 = (Boolean)objectArray[2];
                    bl2 = (Boolean)objectArray[3];
                    long l2 = (l = b ^ l) ^ 0x64CBF9D2893CL;
                    n3 = (int)(l2 >>> 48);
                    n2 = (int)(l2 << 16 >>> 48);
                    n = (int)(l2 << 32 >>> 32);
                    CallSite callSite = ZkmStringPool.a("r", (long)2051086961797004784L, (long)l);
                    
                    bl6 = BooleanState4.e;
                
                    {
                        if (bl6) break block48;
                        bl5 = a.containsKey(blockPos);
                    }
                    if (bl5) {
                        long l3 = System.currentTimeMillis() - (Long)a.get(blockPos) - 500L;
                        if ((l3 == 0L ? 0 : (l3 < 0L ? -1 : 1)) <= 0) return false;
                        a.remove(blockPos);
                    }
                }
                
                
                if (BooleanState4.f) break block49;
            
                bl4 = ClientComponent37.l.level.getBlockState(blockPos).canBeReplaced();
            
                
                if (bl4) break block49;
            
                
                
                if (!BooleanState4.g) break block50;
            
            
                {
                    if (ClientComponent37.l.level.getBlockState(blockPos).getBlock() instanceof BedBlock) break block49;
                }
            }
            
            
            if (!BooleanState4.k) return false;
        
        
            {
                if (!(ClientComponent37.l.level.getBlockState(blockPos).getBlock() instanceof RespawnAnchorBlock)) return false;
            }
        }
        
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = bl2;
        objectArray2[4] = n;
        objectArray2[3] = (int)((short)n2);
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = bl3;
        objectArray2[0] = blockPos;
        if (ClientComponent37.a(objectArray2) == null) {
            return false;
        }
    
        
        bl = BooleanState4.a;
    
        {
            if (!bl) return ClientComponent37.l.level.isUnobstructed(Blocks.DIRT.defaultBlockState(), blockPos, CollisionContext.empty());
            return true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block93: {
            BlockState blockState;
            block91: {
                block92: {
                    block89: {
                        block90: {
                            block87: {
                                block88: {
                                    boolean bl2;
                                    block85: {
                                        block86: {
                                            boolean bl3;
                                            BlockPos blockPos;
                                            block81: {
                                                Object object;
                                                block84: {
                                                    block83: {
                                                        block82: {
                                                            block80: {
                                                                blockPos = (BlockPos)objectArray[0];
                                                                l = (Long)objectArray[1];
                                                                long l2 = (l = b ^ l) ^ 0x1CF185194593L;
                                                                callSite = ZkmStringPool.a("r", (long)-6464925834430136703L, (long)l);
                                                                
                                                                object = BooleanState4.h;
                                                                if (callSite != false) break block80;
                                                            
                                                                {
                                                                    if (object == 0) break block81;
                                                                }
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l2;
                                                                object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-6506196400260861772L, (long)l);
                                                            }
                                                            
                                                            if (callSite != false) break block82;
                                                        
                                                            {
                                                                if (object != 0) break block81;
                                                            }
                                                            object = AntiCheat.x.I.a();
                                                        }
                                                        
                                                        if (callSite != false) break block83;
                                                    
                                                        {
                                                            if (object == 0) break block81;
                                                        }
                                                        object = a.containsKey(blockPos);
                                                    }
                                                    
                                                    if (callSite != false) break block84;
                                                
                                                    {
                                                        if (object == 0) break block81;
                                                    }
                                                    long l3 = System.currentTimeMillis() - (Long)a.get(blockPos) - 500L;
                                                    object = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                                }
                                                
                                                if (object > 0) {
                                                    a.remove(blockPos);
                                                }
                                            
                                            }
                                            blockState = ClientComponent37.l.level.getBlockState(blockPos);
                                            
                                            bl = BooleanState4.i;
                                            if (callSite != false) break block85;
                                        
                                            {
                                                if (bl) break block86;
                                                bl3 = blockState.getBlock() instanceof BedBlock;
                                            }
                                            if (bl3) {
                                                return false;
                                            }
                                        }
                                        bl = blockState.isAir();
                                    }
                                    
                                    if (callSite != false) break block87;
                                
                                    {
                                        if (bl) break block88;
                                        bl2 = blockState.getFluidState().isEmpty();
                                    }
                                    if (bl2) {
                                        boolean bl4 = blockState.canBeReplaced();
                                        if (bl4) {
                                            return false;
                                        }
                                    }
                                }
                                bl = BooleanState4.c;
                            }
                            
                            if (callSite != false) break block89;
                        
                            {
                                if (!bl) break block90;
                                if (blockState.isAir()) return true;
                            }
                        }
                        bl = BooleanState4.d;
                    }
                    
                    if (callSite != false) break block91;
                
                    {
                        if (!bl) break block92;
                        if (!blockState.getFluidState().isEmpty()) return true;
                    }
                }
                bl = blockState.isAir();
            }
            
            if (callSite != false) break block93;
        
            {
                if (bl) return false;
            }
            bl = blockState.getFluidState().isEmpty();
        }
        
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Direction a(Object[] objectArray) {
        long l;
        BlockPos blockPos = (BlockPos)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[3];
        int n3 = (Integer)objectArray[4];
        boolean bl2 = (Boolean)objectArray[5];
        long l2 = l = ((long)n << 48 | (long)n2 << 48 >>> 16 | (long)n3 << 32 >>> 32) ^ b;
        long l3 = l2 ^ 0x4BA56A413009L;
        long l4 = l2 ^ 0x4EC4B3FDA399L;
        long l5 = l2 ^ 0x29A0D2EA421EL;
        ArrayList<Direction> arrayList = new ArrayList<Direction>();
        Direction[] directionArray = Direction.values();
        int n4 = directionArray.length;
        int n5 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)7376847699481624217L, (long)l);
        while (true) {
            block32: {
                Direction direction2;
                block34: {
                    boolean bl3;
                    Direction direction3;
                    Direction direction4;
                    double d;
                    ArrayList arrayList2;
                    ArrayList arrayList3;
                    block41: {
                        block38: {
                            boolean bl4;
                            Direction direction5;
                            Direction direction6;
                            double d2;
                            ArrayList arrayList4;
                            boolean bl5;
                            Vec3 vec3;
                            Vec3 vec32;
                            block40: {
                                block37: {
                                    boolean bl6;
                                    block39: {
                                        block36: {
                                            block35: {
                                                BlockState blockState;
                                                BlockPos blockPos2;
                                                block33: {
                                                    boolean bl7;
                                                    BlockPos blockPos3;
                                                    if (n5 >= n4) {
                                                        BlockPos blockPos4 = blockPos;
                                                        return arrayList.stream().min(Comparator.comparing(direction -> ClientComponent102.a(new Object[]{ClientComponent37.l.player}).distanceTo(new Vec3((double)blockPos4.getX() + 0.5, (double)blockPos4.getY() + 0.5, (double)blockPos4.getZ() + 0.5).add(new Vec3((Vector3fc)direction.step()).scale(0.5))))).orElse(null);
                                                    }
                                                    direction2 = directionArray[n5];
                                                    blockPos2 = blockPos.relative(direction2);
                                                    
                                                    blockPos3 = blockPos2;
                                                
                                                    {
                                                        Object[] objectArray2 = new Object[2];
                                                        objectArray2[1] = l3;
                                                        objectArray2[0] = blockPos3;
                                                        if (!ClientComponent37.c(objectArray2)) break block32;
                                                    }
                                                    vec32 = ClientComponent102.a(new Object[]{ClientComponent37.l.player});
                                                    
                                                    if (!bl2) break block33;
                                                
                                                    vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5).add(new Vec3((Vector3fc)direction2.step()).scale(0.5));
                                                    
                                                    Object[] objectArray3 = new Object[2];
                                                    objectArray3[1] = l4;
                                                    objectArray3[0] = vec3;
                                                    bl7 = ClientComponent151.b(objectArray3);
                                                
                                                    {
                                                        if (!bl7 && vec32.distanceTo(vec3) > (double)BooleanState4.j) break block32;
                                                    }
                                                }
                                                
                                                if (!bl) break block34;
                                            
                                                vec3 = new Vec3((double)blockPos2.getX() + 0.5, (double)blockPos2.getY() + 0.5, (double)blockPos2.getZ() + 0.5);
                                                BlockState blockState2 = ClientComponent37.l.level.getBlockState(blockPos2);
                                                
                                                blockState = blockState2;
                                            
                                                {
                                                    if (blockState.getBlock() == Blocks.AIR) break block35;
                                                }
                                                
                                                if (!blockState2.isCollisionShapeFullBlock((BlockGetter)ClientComponent37.l.level, blockPos2)) break block36;
                                            
                                            }
                                            bl6 = true;
                                            break block39;
                                        }
                                        bl6 = false;
                                    }
                                    bl5 = bl6;
                                    arrayList3 = new ArrayList();
                                    
                                    arrayList4 = arrayList3;
                                    d2 = vec32.x - vec3.x;
                                    direction6 = Direction.WEST;
                                    direction5 = Direction.EAST;
                                    if (bl5) break block37;
                                
                                    bl4 = true;
                                    break block40;
                                }
                                bl4 = false;
                            }
                            
                            Object[] objectArray4 = new Object[5];
                            objectArray4[4] = bl4;
                            objectArray4[3] = l5;
                            objectArray4[2] = direction5;
                            objectArray4[1] = direction6;
                            objectArray4[0] = d2;
                            arrayList4.addAll(ClientComponent37.a(objectArray4));
                            Object[] objectArray5 = new Object[5];
                            objectArray5[4] = true;
                            objectArray5[3] = l5;
                            objectArray5[2] = Direction.UP;
                            objectArray5[1] = Direction.DOWN;
                            objectArray5[0] = vec32.y - vec3.y;
                            arrayList3.addAll(ClientComponent37.a(objectArray5));
                            arrayList2 = arrayList3;
                            d = vec32.z - vec3.z;
                            direction4 = Direction.NORTH;
                            direction3 = Direction.SOUTH;
                            if (bl5) break block38;
                        
                            bl3 = true;
                            break block41;
                        }
                        bl3 = false;
                    }
                    
                    Object[] objectArray6 = new Object[5];
                    objectArray6[4] = bl3;
                    objectArray6[3] = l5;
                    objectArray6[2] = direction3;
                    objectArray6[1] = direction4;
                    objectArray6[0] = d;
                    arrayList2.addAll(ClientComponent37.a(objectArray6));
                    if (arrayList3.contains(direction2.getOpposite())) break block34;
                    break block32;
                
                }
                arrayList.add(direction2);
            }
            ++n5;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ArrayList a(Object[] objectArray) {
        double d;
        ArrayList<Direction> arrayList;
        long l;
        Direction direction;
        block29: {
            block30: {
                CallSite callSite;
                Direction direction2;
                block28: {
                    block26: {
                        boolean bl;
                        block27: {
                            block24: {
                                double d2;
                                double d3;
                                block25: {
                                    d3 = (Double)objectArray[0];
                                    direction2 = (Direction)objectArray[1];
                                    direction = (Direction)objectArray[2];
                                    l = (Long)objectArray[3];
                                    bl = (Boolean)objectArray[4];
                                    l = b ^ l;
                                    arrayList = new ArrayList<Direction>();
                                    callSite = ZkmStringPool.a("r", (long)-2930539531337681198L, (long)l);
                                    
                                    double d4 = d3 - -0.5;
                                    d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                    if (callSite == false) break block24;
                                
                                    {
                                        if (d >= 0) break block25;
                                    }
                                    arrayList.add(direction2);
                                }
                                d = (d2 = d3 - 0.5) == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                            }
                            
                            if (callSite == false) break block26;
                        
                            {
                                if (d <= 0) break block27;
                            }
                            arrayList.add(direction);
                        }
                        d = (double)bl;
                    }
                    
                    if (callSite == false) break block28;
                
                    {
                        if (d == false) return arrayList;
                    }
                    d = (double)arrayList.contains(direction2);
                }
                
                if (callSite == false) break block29;
            
                {
                    if (d != false) break block30;
                }
                arrayList.add(direction2);
            }
            
            d = (double)arrayList.contains(direction);
        
        }
        
        if (d != false) return arrayList;
        arrayList.add(direction);
        return arrayList;
    
    }

    static {
        b = 106066902315025L;
        e = new HashMap(13);
        a = new ConcurrentHashMap();
    }
}

