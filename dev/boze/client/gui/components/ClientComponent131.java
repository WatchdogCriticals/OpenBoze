/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.shapes.CollisionContext
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.gui.components.ClientComponent141;
import dev.boze.client.systems.modules.combat.CrawlTrap;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent131
implements MinecraftAccessor {
    public static ConcurrentHashMap a;
    private static final long b;

    public static void a(Object[] objectArray) {
        a.entrySet().removeIf(entry -> {
            boolean bl;
            long l;
            block7: {
                double d;
                l = b ^ 0x3AA2147521D4L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5444034833273960311L, (long)l);
                
                double d2 = (double)(System.currentTimeMillis() - (Long)entry.getValue()) - ((double)ClientComponent141.a.b * 5.0 + 50.0);
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != false) return (boolean)d;
                if (d <= 0) break block7;
            
                d = 1.0;
                return (boolean)d;
            }
            BlockState blockState = ClientComponent131.l.level.getBlockState((BlockPos)entry.getKey());
            
            bl = blockState.canBeReplaced();
        
            if (bl) return false;
            return true;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block48: {
            block47: {
                block46: {
                    block45: {
                        var2_1 = (Long)var0[0];
                        var5_2 = (HashSet)var0[1];
                        var4_3 = (BlockPos)var0[2];
                        var1_4 = (NotCrystalsAllMode)var0[3];
                        var2_1 = ClientComponent131.b ^ var2_1;
                        var6_5 = ZkmStringPool.a("r", (long)-8637520925662509007L, (long)var2_1);
                        
                        v0 = var4_3.getY();
                        if (var6_5 == false) return (boolean)v0;
                    
                        {
                            if (v0 <= ClientComponent131.l.level.getMaxY()) break block45;
                        }
                        return (boolean)0;
                    }
                    
                    if (var5_2 != null) {
                    }
                    ** GOTO lbl38
                
                    
                    v4 = var5_2.contains(var4_3);
                
                    {
                        if (v4 != false) return false;
lbl38:
                        // 2 sources

                        v8 = ClientComponent131.a.containsKey(var4_3);
                    }
                    if (v8) {
                        return false;
                    }
                    
                    v9 = ClientComponent131.l.level.getBlockState(var4_3).canBeReplaced();
                
                    
                    if (v9) break block46;
                    v11 = ClientComponent131.l.level.getBlockState(var4_3);
                
                    
                    if (v11.getBlock() != Blocks.SNOW) {
                        return false;
                    }
                
                }
                
                if (var1_4 == NotCrystalsAllMode.Off) {
                    return true;
                }
            
                var7_6 = Blocks.DIRT.defaultBlockState().getCollisionShape((BlockGetter)ClientComponent131.l.level, var4_3, CollisionContext.empty());
                var8_7 = null;
                if (var1_4 == NotCrystalsAllMode.NotCrystals) {
                    var9_8 = ClientComponent131.l.level.getEntities((Entity)null, new AABB(var4_3), (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$isEmpty$0(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Z)());
                    
                    v15 = var9_8;
                
                    {
                        if (v15.isEmpty()) break block47;
                    }
                    var8_7 = (Entity)var9_8.get(0);
                }
            }
            
            if (CrawlTrap.W == null) break block48;
        
            
            if (var8_7 != null) break block48;
        
            var8_7 = CrawlTrap.W;
        }
        
        v20 = var7_6.isEmpty();
    
        {
            if (v20 != false) return true;
            if (ClientComponent131.l.level.isUnobstructed(var8_7, var7_6.move((double)var4_3.getX(), (double)var4_3.getY(), (double)var4_3.getZ())) == false) return false;
        }
        return true;
    }

    private static /* synthetic */ boolean lambda$isEmpty$0(Entity entity) {
        return entity instanceof EndCrystal;
    }

    static {
        b = 24902903763148L;
        a = new ConcurrentHashMap();
    }
}

