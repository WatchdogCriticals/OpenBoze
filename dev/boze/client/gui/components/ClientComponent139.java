/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent126;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class ClientComponent139
implements MinecraftAccessor {
    private static final long a = 125195443471160L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = a ^ l) ^ 0x262BAD0DD4CL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ClientComponent139.l.player.blockPosition();
        objectArray2[1] = l2;
        objectArray2[0] = ClientComponent139.l.player.getBoundingBox();
        Iterator iterator = ClientComponent126.a(objectArray2).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-8411147956920467800L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            BlockPos blockPos = (BlockPos)iterator.next();
            BlockState blockState = ClientComponent139.l.level.getBlockState(blockPos);
            BlockState blockState2 = ClientComponent139.l.level.getBlockState(blockPos.above());
            
            
            bl = blockState.blocksMotion();
        
        
            {
                if (!bl) continue;
            }
            if (blockState2.blocksMotion()) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)-8545947785288795230L, (long)l);
        }
    }

    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = a ^ l) ^ 0x2A02B1976C2AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = ClientComponent139.l.player.getBoundingBox();
        Iterator iterator = ClientComponent126.b(objectArray2).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)7359362556882342860L, (long)l);
        while (iterator.hasNext()) {
            BlockPos blockPos = (BlockPos)iterator.next();
            
            boolean bl;
            
            bl = ClientComponent139.l.level.getBlockState(blockPos).blocksMotion();
        
            if (!bl) continue;
        
            return true;
        }
        return false;
    }
}

