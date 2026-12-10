/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent36;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockHelper4 {
    private final BlockPos a;
    private boolean b = false;
    private boolean c = false;
    private double d = 0.0;
    private BlockHitResult e = null;
    private boolean f = false;
    private static final long g = 121074921522455L;

    private BlockHelper4(BlockPos blockPos) {
        this.a = blockPos;
    }

    public static BlockHelper4 a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        return new BlockHelper4(blockPos);
    }

    public BlockPos a(Object[] objectArray) {
        return this.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHitResult a(Object[] objectArray) {
        BlockHitResult blockHitResult;
        block12: {
            BlockHelper4 blockHelper4;
            CallSite callSite;
            long l;
            block10: {
                long l2;
                block11: {
                    l = (Long)objectArray[0];
                    l2 = (l = g ^ l) ^ 0x201C2A85C1A4L;
                    callSite = ZkmStringPool.a("r", (long)-339579948726754417L, (long)l);
                    
                    blockHelper4 = this;
                    if (callSite != false) break block10;
                
                    {
                        if (!blockHelper4.f) break block11;
                        return this.e;
                    }
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = this.b;
                objectArray2[2] = this.c;
                objectArray2[1] = this.a;
                objectArray2[0] = l2;
                this.e = ClientComponent36.a(objectArray2);
                blockHelper4 = this;
            }
            
            blockHitResult = blockHelper4.e;
            if (callSite != false) return blockHitResult;
        
            {
                if (blockHitResult != null) break block12;
            }
            this.f = true;
            return null;
        }
        blockHitResult = this.e;
        return blockHitResult;
    }
}

