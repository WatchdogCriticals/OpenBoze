/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Entity;

public class EntityHelper3 {
    public final Entity a;
    public final int b;
    private static final long c = 78495436411670L;

    public EntityHelper3(long l, Entity entity, int n) {
        l = c ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-6499972834172375591L, (long)l);
        this.a = entity;
        this.b = n;
        CallSite callSite2 = callSite;
        
        if (ZkmStringPool.a("r", (long)-6376234749469361141L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new String[4], (long)-6435155078365776889L, (long)l);
        }
    
    }
}

