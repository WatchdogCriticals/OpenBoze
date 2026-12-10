/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.Shapes
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent87;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent151
implements MinecraftAccessor {
    public static ClipContext.Block a;
    public static BlockPos b;
    public static BlockPos c;
    private static final long e;

    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l2 = (l = e ^ l) ^ 0x4BC788149F39L;
        Vec3 vec3 = ClientComponent87.b(new Object[]{entity});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = vec3;
        return ClientComponent151.b(objectArray2);
    }

    public static boolean b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = e ^ l) ^ 0xFB2476DD5A5L;
        Vec3 vec32 = ClientComponent87.a(new Object[0]);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = vec3;
        objectArray2[1] = vec32;
        objectArray2[0] = l2;
        return ClientComponent151.c(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(Object[] objectArray) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        block5: {
            long l = (Long)objectArray[0];
            Vec3 vec3 = (Vec3)objectArray[1];
            Vec3 vec32 = (Vec3)objectArray[2];
            l = e ^ l;
            blockHitResult2 = ClientComponent151.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ClientComponent151.l.player));
            CallSite callSite = ZkmStringPool.a("r", (long)1374157414865970940L, (long)l);
            
            blockHitResult = blockHitResult2;
            if (callSite == null) return blockHitResult.getBlockPos().equals((Object)BlockPos.containing((Position)ClientComponent151.l.player.getEyePosition()));
        
            if (blockHitResult.getType() != HitResult.Type.MISS) break block5;
            return true;
        }
        blockHitResult = blockHitResult2;
        return blockHitResult.getBlockPos().equals((Object)BlockPos.containing((Position)ClientComponent151.l.player.getEyePosition()));
    }

    public static BlockHitResult a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[2];
        long l2 = (l = e ^ l) ^ 0x430E28C16FF2L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = clientComponent11;
        objectArray2[1] = l2;
        objectArray2[0] = d;
        return ClientComponent151.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BlockHitResult b(Object[] objectArray) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        block8: {
            double d = (Double)objectArray[0];
            long l = (Long)objectArray[1];
            ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[2];
            boolean bl = (Boolean)objectArray[3];
            l = e ^ l;
            Vec3 vec3 = ClientComponent151.l.player.getEyePosition(1.0f);
            Vec3 vec32 = clientComponent11.a(new Object[0]).scale(d);
            Vec3 vec33 = vec3.add(vec32);
            blockHitResult2 = ClientComponent151.l.level.clip(new ClipContext(vec3, vec33, a, ClipContext.Fluid.NONE, (Entity)ClientComponent151.l.player));
            CallSite callSite = ZkmStringPool.a("r", (long)1803312867251530987L, (long)l);
            
            if (!bl) break block8;
        
            {
                blockHitResult = blockHitResult2;
                if (callSite == null) return blockHitResult;
            }
            if (blockHitResult.getType() != HitResult.Type.MISS) {
                AABB aABB = ClientComponent151.l.player.getBoundingBox().expandTowards(vec32).inflate(1.0, 1.0, 1.0);
                EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult((Entity)ClientComponent151.l.player, (Vec3)vec3, (Vec3)vec33, (AABB)aABB, entity -> {
                    boolean bl;
                    CallSite callSite;
                    long l;
                    block7: {
                        l = e ^ 0x7DC9666CAD42L;
                        callSite = ZkmStringPool.a("r", (long)5911961996828633062L, (long)l);
                        
                        bl = entity.isSpectator();
                        if (callSite == null) break block7;
                    
                        {
                            if (bl) return false;
                        }
                        bl = entity.isPickable();
                    }
                    
                    if (callSite == null) return bl;
                    if (!bl) return false;
                    return true;
                
                }, (double)d);
                
                if (entityHitResult != null) return BlockHitResult.miss((Vec3)blockHitResult2.getLocation(), (Direction)blockHitResult2.getDirection(), (BlockPos)blockHitResult2.getBlockPos());
                return blockHitResult2;
            
            }
        }
        blockHitResult = blockHitResult2;
        return blockHitResult;
    }

    private static /* synthetic */ BlockHitResult lambda$raycast$1(ClipContext clipContext) {
        Vec3 vec3 = clipContext.getFrom().subtract(clipContext.getTo());
        return BlockHitResult.miss((Vec3)clipContext.getTo(), (Direction)Direction.getApproximateNearest((double)vec3.x, (double)vec3.y, (double)vec3.z), (BlockPos)BlockPos.containing((Position)clipContext.getTo()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ BlockHitResult lambda$raycast$0(BlockPos var0, boolean var1_1, ClipContext var2_2, BlockPos var3_3) {
        block25: {
            block26: {
                block27: {
                    var4_4 = ClientComponent151.e ^ 136733006599100L;
                    var6_5 = ZkmStringPool.a("r", (long)7851326172350732568L, (long)var4_4);
                    if (!var3_3.equals((Object)var0)) break block27;
                    var7_6 = Blocks.OBSIDIAN.defaultBlockState();
                    break block25;
                }
                var7_6 = ClientComponent151.l.level.getBlockState(var3_3);
                
                cfr_temp_0 = var7_6.getBlock().getExplosionResistance() - 600.0f;
                v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
            
                {
                    if (v0 >= 0 || !var1_1) ** GOTO lbl24
                }
                var7_6 = Blocks.AIR.defaultBlockState();
                
                break block25;
lbl24:
                // 1 sources

                v4 = var3_3.equals((Object)ClientComponent151.b);
            
                
                
                if (v4) break block26;
            
                v7 = var3_3.equals((Object)ClientComponent151.c);
            
                if (!v7) break block25;
            }
            var7_6 = Blocks.AIR.defaultBlockState();
        }
        var8_7 = var2_2.getFrom();
        var9_8 = var2_2.getTo();
        var10_9 = var2_2.getBlockShape(var7_6, (BlockGetter)ClientComponent151.l.level, var3_3);
        var11_10 = ClientComponent151.l.level.clipWithInteractionOverride(var8_7, var9_8, var3_3, var10_9, var7_6);
        var12_11 = Shapes.empty();
        var13_12 = var12_11.clip(var8_7, var9_8, var3_3);
        
        v9 = var11_10 == null ? 1.7976931348623157E308 : var2_2.getFrom().distanceToSqr(var11_10.getLocation());
    
        var14_13 = v9;
        
        v11 = var13_12 == null ? 1.7976931348623157E308 : var2_2.getFrom().distanceToSqr(var13_12.getLocation());
    
        var16_14 = v11;
        
        if (var14_13 <= var16_14) {
            v13 = var11_10;
            return v13;
        }
    
        v13 = var13_12;
        return v13;
    }

    static {
        e = 52447370017262L;
        long l = e ^ 0x464450FB84EFL;
        a = ClipContext.Block.COLLIDER;
        b = null;
        ZkmStringPool.a("r", (Object)new Module[3], (long)8824321541645524304L, (long)l);
        c = null;
    }
}

