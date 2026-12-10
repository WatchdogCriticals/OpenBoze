/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent86
implements MinecraftAccessor {
    private static final ConcurrentHashMap a;
    private static final long b;
    private static final Map e;

    public static void a(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        long l2 = l = System.currentTimeMillis();
        a.entrySet().removeIf(entry -> {
            long l2;
            block2: {
                block3: {
                    long l3 = b ^ 0x784A43197736L;
                    CallSite callSite = ZkmStringPool.a("r", (long)654545649408240818L, (long)l3);
                    
                    long l4 = l2 - (Long)entry.getValue() - 10000L;
                    l2 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                    if (callSite == null) break block2;
                    if (l2 <= 0) break block3;
                
                    l2 = 1;
                    break block2;
                }
                l2 = 0;
            }
            return (boolean)l2;
        });
        a.put(n, l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        int n2 = (Integer)objectArray[1];
        l = b ^ l;
        Long l2 = (Long)a.get(n2);
        CallSite callSite = ZkmStringPool.a("r", (long)5923374941619173267L, (long)l);
        
        if (l2 == null) return 0 != 0;
    
        {
            long l3 = System.currentTimeMillis() - l2 - 10000L;
            n = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
            if (callSite == null) return n != 0;
        }
        if (n > 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        var2_1 = (Long)var0[0];
        var1_2 = (Vec3)var0[1];
        var2_1 = ClientComponent86.b ^ var2_1;
        var5_3 = ClientComponent86.l.level.entitiesForRendering().iterator();
        var4_4 = ZkmStringPool.a("r", (long)5837569076291318948L, (long)var2_1);
        while (true) {
            block19: {
                if (!var5_3.hasNext()) {
                    return;
                }
                var6_5 = (Entity)var5_3.next();
                
                v0 = var6_5 instanceof EndCrystal;
            
                {
                    if (!v0) continue;
                    cfr_temp_0 = var6_5.position().distanceTo(var1_2) - 6.0;
                    if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1)) > 0) continue;
                }
                
                if (var6_5 == null) continue;
            
                var7_6 = (IEndCrystalEntity)var6_5;
                
                
                if ((double)(System.currentTimeMillis() - var7_6.getLastAttackTime()) > ZkmStringPool.a("r", (Object)new Object[0], (long)5804968446322492905L, (long)var2_1).c.a) {
                }
                ** GOTO lbl44
            
                var7_6.setHitsSinceLastAttack(1);
            
                
                break block19;
lbl44:
                // 1 sources

                var7_6.setHitsSinceLastAttack(var7_6.getHitsSinceLastAttack() + 1);
            
            }
            var7_6.setLastAttackTime(System.currentTimeMillis());
        }
    }

    static {
        b = 15333770820282L;
        e = new HashMap(13);
        a = new ConcurrentHashMap();
    }
}

