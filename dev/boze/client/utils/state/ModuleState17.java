/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ModuleHelper;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;

public class ModuleState17
extends ModuleHelper {
    private static final ModuleState17 c;
    public MoverType d;
    public Vec3 e;
    public boolean f;
    private static final long g;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ModuleState17 a(Object[] objectArray) {
        ModuleState17 moduleState17;
        block5: {
            long l = (Long)objectArray[0];
            MoverType moverType = (MoverType)objectArray[1];
            Vec3 vec3 = (Vec3)objectArray[2];
            l = g ^ l;
            ModuleState17.c.d = moverType;
            ModuleState17.c.e = vec3;
            ModuleState17.c.f = false;
            CallSite callSite = ZkmStringPool.a("r", (long)-2309762486576629376L, (long)l);
            
            c.b(new Object[]{false});
            moduleState17 = c;
            if (ZkmStringPool.a("r", (long)-2555781617885575424L, (long)l) == false) break block5;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)-2446311402965240319L, (long)l);
            }
        }
        return moduleState17;
    }

    static {
        g = 39031816536584L;
        c = new ModuleState17();
    }
}

