/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.RespawnAnchorBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BedPart
 *  net.minecraft.world.level.block.state.properties.Property
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.Property;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent92
implements MinecraftAccessor {
    private static final long a = 56774744845102L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        ClientLevel clientLevel;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4218671562633839228L, (long)l);
            
            clientLevel = ClientComponent92.l.level;
            if (callSite == null) break block7;
        
            {
                if (clientLevel == null) return false;
            }
            clientLevel = ClientComponent92.l.level;
        }
        
        if (clientLevel.dimension() == Level.OVERWORLD) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        ClientLevel clientLevel;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-9118196167350568574L, (long)l);
            
            clientLevel = ClientComponent92.l.level;
            if (callSite == null) break block7;
        
            {
                if (clientLevel == null) return false;
            }
            clientLevel = ClientComponent92.l.level;
        }
        
        if (clientLevel.dimension() == Level.NETHER) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x316BDBFBB4AEL;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        CallSite callSite = ZkmStringPool.a("r", (long)2669431328764665340L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (!ClientComponent92.a(objectArray2)) {
            return arrayList;
        }
    
        for (BlockPos blockPos2 : BlockPos.betweenClosed((BlockPos)blockPos.offset(-n, -n, -n), (BlockPos)blockPos.offset(n, n, n))) {
            block13: {
                BlockState blockState;
                block12: {
                    BlockState blockState2 = ClientComponent92.l.level.getBlockState(blockPos2);
                    
                    blockState = blockState2;
                    if (callSite == null) break block12;
                
                    {
                        if (!(blockState.getBlock() instanceof BedBlock)) break block13;
                    }
                    blockState = blockState2;
                }
                
                if (blockState.getValue((Property)BedBlock.PART) == BedPart.HEAD) {
                    arrayList.add(blockPos2.immutable());
                }
            
            }
            if (callSite != null) continue;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List b(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        int n4 = (Integer)objectArray[4];
        long l = ((long)n2 << 32 | (long)n3 << 40 >>> 32 | (long)n4 << 56 >>> 56) ^ a;
        long l2 = l ^ 0x17C546977B8BL;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        CallSite callSite = ZkmStringPool.a("r", (long)5895366405495548199L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (!ClientComponent92.b(objectArray2)) {
            return arrayList;
        }
    
        Iterator iterator = BlockPos.betweenClosed((BlockPos)blockPos.offset(-n, -n, -n), (BlockPos)blockPos.offset(n, n, n)).iterator();
        while (iterator.hasNext()) {
            boolean bl;
            BlockPos blockPos2 = (BlockPos)iterator.next();
            BlockState blockState = ClientComponent92.l.level.getBlockState(blockPos2);
            
            bl = blockState.getBlock() instanceof RespawnAnchorBlock;
        
            {
                if (!bl) continue;
            }
            
            
            if ((Integer)blockState.getValue((Property)RespawnAnchorBlock.CHARGE) <= 0) continue;
        
            arrayList.add(blockPos2.immutable());
        
        }
        return arrayList;
    }
}

