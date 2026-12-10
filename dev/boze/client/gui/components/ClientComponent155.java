/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class ClientComponent155
implements MinecraftAccessor {
    private static final Set a;
    private static final long b;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        BlockPos blockPos;
        block5: {
            long l = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            long l2 = (l = b ^ l) ^ 0x292C5B2FA61L;
            CallSite callSite = ZkmStringPool.a("r", (long)3632385912003663264L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent80.a(objectArray2);
            if (callSite != false) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = ClientComponent155.b(new Object[]{ClientComponent155.l.level.getBlockState(blockPos).getBlock()});
        return bl;
    }

    public static boolean b(Object[] objectArray) {
        Block block = (Block)objectArray[0];
        return a.contains(block);
    }

    static {
        b = 42201876734182L;
        a = new HashSet<Block>(Set.of(Blocks.BEDROCK, Blocks.COMMAND_BLOCK, Blocks.CHAIN_COMMAND_BLOCK, Blocks.END_PORTAL_FRAME, Blocks.BARRIER));
    }
}

