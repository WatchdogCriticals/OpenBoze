/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Entity;

public class EntityHelper7 {
    private static final EntityHelper7 a;
    public Entity b;
    public Entity.RemovalReason c;
    public boolean d;
    private static final long e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static EntityHelper7 a(Object[] objectArray) {
        EntityHelper7 entityHelper7;
        block5: {
            Entity entity = (Entity)objectArray[0];
            Entity.RemovalReason removalReason = (Entity.RemovalReason)objectArray[1];
            boolean bl = (Boolean)objectArray[2];
            long l = (Long)objectArray[3];
            l = e ^ l;
            EntityHelper7.a.b = entity;
            EntityHelper7.a.c = removalReason;
            CallSite callSite = ZkmStringPool.a("r", (long)-7265357985529310402L, (long)l);
            
            EntityHelper7.a.d = bl;
            entityHelper7 = a;
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-7468232682041808145L, (long)l) == false ? 1 : 0) != 0, (long)-7369125131065189574L, (long)l);
            }
        }
        return entityHelper7;
    }

    static {
        e = 126015417591174L;
        a = new EntityHelper7();
    }
}

