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

public class ModuleState30
extends ModuleState29 {
    private static final ModuleState30 h;
    private static final long i;

    /*
     * WARNING - void declaration
     */
    public static ModuleState30 a(Object[] objectArray) {
        ModuleState30 moduleState30;
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        l = i ^ l;
        ModuleState30.h.c = blockPos;
        ModuleState30.h.d = direction;
        ModuleState30.h.e = n;
        ModuleState30.h.f = f;
        CallSite callSite = ZkmStringPool.a("r", (long)-1129555721700718302L, (long)l);
        
        h.b(new Object[]{false});
        moduleState30 = h;
        if (ZkmStringPool.a("r", (long)-682664440089934798L, (long)l) == false) {
            void var7_7;
            ZkmStringPool.a("r", (int)(++var7_7), (long)-690370938601884600L, (long)l);
        }
    
        return moduleState30;
    }

    static {
        i = 90124113504606L;
        h = new ModuleState30();
    }
}

