/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.Shapes
 *  org.joml.Vector3fc
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import org.joml.Vector3fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent129
implements MinecraftAccessor {
    public static boolean a;
    public static boolean b;
    private static final long c;

    @EventHandler(priority=200)
    private static void a(SingletonHolder5 singletonHolder5) {
        b = false;
    }

    @EventHandler(priority=-200)
    private static void a(SingletonHolder7 singletonHolder7) {
        block5: {
            boolean bl;
            block6: {
                CallSite callSite;
                long l;
                block4: {
                    l = c ^ 0x60E245A0A724L;
                    callSite = ZkmStringPool.a("r", (long)-5460470302467915307L, (long)l);
                    
                    bl = b;
                    if (callSite == null) break block4;
                    if (bl) break block5;
                
                    bl = a;
                }
                
                if (callSite == null) break block6;
                if (!bl) break block5;
            
                bl = false;
            }
            a = bl;
        }
    }

    public static Vec3 a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        boolean bl = (Boolean)objectArray[3];
        long l2 = (l = c ^ l) ^ 0x21D8166CF221L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = false;
        objectArray2[3] = bl;
        objectArray2[2] = l2;
        objectArray2[1] = d;
        objectArray2[0] = blockPos;
        return ClientComponent129.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Vec3 b(Object[] objectArray) {
        BlockPos blockPos;
        long l;
        long l2;
        boolean bl;
        boolean bl2;
        long l3;
        double d;
        BlockPos blockPos2;
        block8: {
            block9: {
                blockPos2 = (BlockPos)objectArray[0];
                d = (Double)objectArray[1];
                l3 = (Long)objectArray[2];
                bl2 = (Boolean)objectArray[3];
                bl = (Boolean)objectArray[4];
                long l4 = l3 = c ^ l3;
                l2 = l4 ^ 0x78DD85C54E49L;
                l = l4 ^ 0x20F28A6E760BL;
                long l5 = l4 ^ 0x58A11F61E3A5L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8464916751606825109L, (long)l3);
                
                blockPos = blockPos2;
                if (callSite == null) break block8;
            
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = ClientComponent129.l.level.getBlockState(blockPos2);
                objectArray2[1] = blockPos;
                objectArray2[0] = l5;
                if (ClientComponent129.a(objectArray2)) break block9;
                return null;
            }
            blockPos = blockPos2;
        }
        double d2 = d;
        boolean bl3 = bl2;
        BlockPos blockPos3 = blockPos;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d2;
        objectArray3[2] = bl3;
        objectArray3[1] = blockPos3;
        objectArray3[0] = l;
        Direction direction = ClientComponent129.a(objectArray3);
        
        if (direction == null) {
            return null;
        }
    
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l2;
        objectArray4[2] = bl;
        objectArray4[1] = direction;
        objectArray4[0] = blockPos2;
        return ClientComponent129.c(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 c(Object[] objectArray) {
        BlockPos blockPos;
        long l;
        Direction direction;
        block35: {
            int n;
            block34: {
                boolean bl;
                boolean bl2;
                block33: {
                    block32: {
                        block31: {
                            block30: {
                                BlockPos blockPos2;
                                BlockPos blockPos3 = (BlockPos)objectArray[0];
                                direction = (Direction)objectArray[1];
                                bl2 = (Boolean)objectArray[2];
                                l = (Long)objectArray[3];
                                long l2 = (l = c ^ l) ^ 0x230D358AD949L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-3353817804327689063L, (long)l);
                                
                                blockPos2 = blockPos3;
                            
                                {
                                    blockPos = blockPos2 instanceof BlockPos.MutableBlockPos ? new BlockPos((Vec3i)blockPos3) : blockPos3;
                                }
                                n = -1;
                                
                                if (bl2) break block30;
                            
                                BlockPos blockPos4 = blockPos;
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = SilentAltMode.Normal;
                                objectArray2[1] = itemStack -> {
                                    long l = c ^ 0x60AB6BC98DAAL;
                                    long l2 = l ^ 0x3585E075574FL;
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = ClientComponent129.l.level.getBlockState(blockPos4);
                                    objectArray[1] = itemStack;
                                    objectArray[0] = l2;
                                    return Float.valueOf((float)ZkmStringPool.a("r", (Object)objectArray, (long)-7121737872105662060L, (long)l));
                                };
                                objectArray2[0] = l2;
                                int n2 = ClientComponent118.h(objectArray2);
                                
                                if (n2 == -1) break block30;
                            
                                n = ClientComponent129.l.player.getInventory().getSelectedSlot();
                                ClientComponent129.l.player.getInventory().setSelectedSlot(n2);
                                ((ClientPlayerInteractionManagerAccessor)ClientComponent129.l.gameMode).callEnsureHasSentCarriedItem();
                            }
                            b = true;
                            
                            
                            if (!bl2) break block31;
                        
                            BooleanState4.m = true;
                        
                        }
                        
                        
                        if (!ClientComponent129.l.gameMode.isDestroying()) break block32;
                    
                        ClientComponent129.l.gameMode.continueDestroyBlock(blockPos, direction);
                        break block33;
                    
                    }
                    ClientComponent129.l.gameMode.startDestroyBlock(blockPos, direction);
                }
                
                bl = bl2;
            
                {
                    if (!bl) break block34;
                }
                BooleanState4.m = false;
            }
            ClientComponent129.l.getConnection().send((Packet)new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
            
            
            if (n == -1) break block35;
        
            ClientComponent129.l.player.getInventory().setSelectedSlot(n);
        
        }
        
        a = true;
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5).add(new Vec3((Vector3fc)direction.step()).scale(0.5));
        if (ZkmStringPool.a("r", (long)-3183968979048134568L, (long)l) == false) return vec3;
        ZkmStringPool.a("r", (Object)new Module[2], (long)-3412558257100523646L, (long)l);
        return vec3;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        BlockState blockState;
        BlockPos blockPos;
        long l;
        block14: {
            int n;
            block13: {
                l = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                blockState = (BlockState)objectArray[2];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8978198559418370421L, (long)l);
                
                n = ClientComponent129.l.player.isCreative();
                if (callSite == null) break block13;
            
                {
                    if (n != 0) break block14;
                    float f = blockState.getDestroySpeed((BlockGetter)ClientComponent129.l.level, blockPos) - 0.0f;
                    n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                }
            }
            
            if (n < 0) {
                return false;
            }
        
        }
        
        if (blockState.getShape((BlockGetter)ClientComponent129.l.level, blockPos) == Shapes.empty()) return false;
        return true;
    
    }

    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x57C450BF8F7DL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ClientComponent129.l.level.getBlockState(blockPos);
        objectArray2[1] = blockPos;
        objectArray2[0] = l2;
        return ClientComponent129.a(objectArray2);
    }

    public static Direction a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        double d = (Double)objectArray[3];
        long l2 = (l = c ^ l) ^ 0x10BF7F2EE063L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = ClipContext.Block.COLLIDER;
        objectArray2[3] = d;
        objectArray2[2] = bl;
        objectArray2[1] = blockPos;
        objectArray2[0] = l2;
        return ClientComponent129.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Direction b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        double d = (Double)objectArray[3];
        ClipContext.Block block = (ClipContext.Block)objectArray[4];
        l = c ^ l;
        Vec3 vec3 = ClientComponent102.a(new Object[]{ClientComponent129.l.player});
        Direction direction = null;
        double d2 = 999.0;
        Direction[] directionArray = Direction.values();
        int n = directionArray.length;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)2084783300743276803L, (long)l);
        while (true) {
            block31: {
                double d3;
                Vec3 vec32;
                Direction direction2;
                block32: {
                    if (n2 >= n) {
                        return direction;
                    }
                    direction2 = directionArray[n2];
                    vec32 = new Vec3((double)blockPos.getX() + 0.5 + (double)direction2.getUnitVec3i().getX() * 0.5, (double)blockPos.getY() + 0.5 + (double)direction2.getUnitVec3i().getY() * 0.5, (double)blockPos.getZ() + 0.5 + (double)direction2.getUnitVec3i().getZ() * 0.5);
                    d3 = vec3.distanceTo(vec32);
                    
                    if (d3 > d) {
                        break block31;
                    }
                
                    {
                        if (direction == null) break block32;
                        if ((d3 == d2 ? 0 : (d3 > d2 ? 1 : -1)) > 0) break block31;
                    }
                }
                if (bl) {
                    direction = direction2;
                    d2 = d3;
                } else {
                    BlockHitResult blockHitResult = ClientComponent129.l.level.clip(new ClipContext(vec3, vec32, block, ClipContext.Fluid.NONE, (Entity)ClientComponent129.l.player));
                    
                    
                    if (blockHitResult == null) break block31;
                
                
                    if (blockHitResult.getType() == HitResult.Type.BLOCK && blockHitResult.getBlockPos().equals((Object)blockPos)) {
                        direction = direction2;
                        d2 = d3;
                    }
                }
            }
            ++n2;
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
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockState blockState = (BlockState)objectArray[1];
        long l = (Long)objectArray[2];
        l = c ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)8562611877244257081L, (long)l);
        
        bl = ClientComponent129.l.player.isCreative();
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            float f = blockState.getDestroyProgress((Player)ClientComponent129.l.player, (BlockGetter)ClientComponent129.l.level, blockPos) - 1.0f;
            if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) < 0) return false;
        }
        return true;
    }

    public static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x78C50150E29FL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = ClientComponent129.l.level.getBlockState(blockPos);
        objectArray2[0] = blockPos;
        return ClientComponent129.c(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        block5: {
            long l2 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            long l3 = l2 = c ^ l2;
            long l4 = l3 ^ 0x5CFE6427D774L;
            l = l3 ^ 0x4DCE7BE3119CL;
            CallSite callSite = ZkmStringPool.a("r", (long)2147039263345748006L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            bl = ClientComponent80.a(objectArray2);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ClientComponent129.l.level.getBlockState(blockPos);
        objectArray3[0] = l;
        bl = ClientComponent129.f(objectArray3);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean f(Object[] objectArray) {
        float f;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                BlockState blockState = (BlockState)objectArray[1];
                l = c ^ l;
                callSite = ZkmStringPool.a("r", (long)1868060014380198913L, (long)l);
                
                float f2 = blockState.getBlock().getExplosionResistance() - 600.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == null) break block7;
            
                {
                    if (f < 0) break block8;
                }
                f = (float)blockState.blocksMotion();
            }
            
            if (callSite == null) return (boolean)f;
            if (f == false) break block8;
        
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean g(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        block5: {
            long l2 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            long l3 = l2 = c ^ l2;
            long l4 = l3 ^ 0x4175CFF5E76BL;
            l = l3 ^ 0x1F48A2B9E65BL;
            CallSite callSite = ZkmStringPool.a("r", (long)3302490230536804409L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            bl = ClientComponent80.a(objectArray2);
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ClientComponent129.l.level.getBlockState(blockPos);
        objectArray3[0] = l;
        bl = ClientComponent129.h(objectArray3);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean h(Object[] objectArray) {
        float f;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                BlockState blockState = (BlockState)objectArray[1];
                l = c ^ l;
                callSite = ZkmStringPool.a("r", (long)-2435073408393352231L, (long)l);
                
                float f2 = blockState.getBlock().getExplosionResistance() - 3600000.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == null) break block7;
            
                {
                    if (f < 0) break block8;
                }
                f = (float)blockState.blocksMotion();
            }
            
            if (callSite == null) return (boolean)f;
            if (f == false) break block8;
        
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    static {
        c = 56849551791547L;
    }
}

