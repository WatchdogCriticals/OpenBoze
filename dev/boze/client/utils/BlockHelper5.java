/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BomberMode;
import java.lang.invoke.CallSite;
import java.util.Objects;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public class BlockHelper5 {
    public final BlockPos a;
    public final Direction b;
    public final Vec3 c;
    public final BomberMode d;
    public final Function e;
    private static final long f = 3148281002321L;

    public BlockHelper5(BlockPos blockPos2, Direction direction, int n, BomberMode bomberMode, int n2, int n3) {
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ f;
        long l2 = l ^ 0x4B11B988486AL;
        this(blockPos2, l2, direction, bomberMode, blockPos -> true);
    }

    public BlockHelper5(BlockPos blockPos, long l, Direction direction, BomberMode bomberMode, Function function) {
        l = f ^ l;
        this.a = blockPos;
        this.b = direction;
        this.c = new Vec3((double)blockPos.getX() + 0.5 + (double)direction.step().x * 0.5, (double)blockPos.getY() + 0.5 + (double)direction.step().y * 0.5, (double)blockPos.getZ() + 0.5 + (double)direction.step().z * 0.5);
        this.d = bomberMode;
        CallSite callSite = ZkmStringPool.a("r", (long)-5762678060516873376L, (long)l);
        
        this.e = function;
        if (ZkmStringPool.a("r", (long)-5640754358950467024L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new String[2], (long)-5723024751366997194L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                CallSite callSite;
                long l;
                block13: {
                    block14: {
                        l = f ^ 0x51BAE84558E1L;
                        callSite = ZkmStringPool.a("r", (long)-2013734157662863509L, (long)l);
                        
                        object3 = this;
                        if (callSite == null) break block13;
                    
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                
                if (object3 == null) return false;
            
                {
                    object2 = this.getClass();
                    if (callSite == null) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        BlockHelper5 blockHelper5 = (BlockHelper5)object2;
        return Objects.equals(this.a, blockHelper5.a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }
}

