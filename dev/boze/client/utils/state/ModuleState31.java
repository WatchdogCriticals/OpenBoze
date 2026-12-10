/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.ModuleState29;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class ModuleState31
extends ModuleState29 {
    private static final ModuleState31 h;
    public boolean i = false;
    public boolean j = false;
    private static final long k;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ModuleState31 a(Object[] objectArray) {
        ModuleState31 moduleState31;
        block5: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            Direction direction = (Direction)objectArray[1];
            int n = (Integer)objectArray[2];
            long l = (Long)objectArray[3];
            float f = ((Float)objectArray[4]).floatValue();
            boolean bl = (Boolean)objectArray[5];
            l = k ^ l;
            ModuleState31.h.c = blockPos;
            ModuleState31.h.d = direction;
            ModuleState31.h.e = n;
            CallSite callSite = ZkmStringPool.a("r", (long)4858571762288114020L, (long)l);
            
            ModuleState31.h.f = f;
            ModuleState31.h.i = false;
            ModuleState31.h.j = bl;
            h.b(new Object[]{false});
            moduleState31 = h;
            if (callSite != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)4691677808134429332L, (long)l) == false ? (byte)1 : 0) != 0, (long)4738786963362300738L, (long)l);
            }
        }
        return moduleState31;
    }

    static {
        k = 71145103711805L;
        h = new ModuleState31();
    }
}

