/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IAutoMine;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.state.ModuleState31;
import java.lang.invoke.CallSite;
import java.util.function.BiPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class AutoMineImpl
implements IAutoMine {
    private static final long a = 29529848774461L;

    @Override
    public void setCanBreak(BiPredicate biPredicate) {
        AutoMine.z = biPredicate;
    }

    @Override
    public void resetCanBreak() {
        AutoMine.z = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean addTask(BlockPos blockPos, boolean bl, double d) {
        long l;
        long l2;
        long l3;
        block11: {
            Object object;
            block9: {
                block10: {
                    long l4 = l3 = a ^ 0x607DB144FC67L;
                    l2 = l4 ^ 0x4703F3DC9878L;
                    long l5 = l4 ^ 0x79C3B97F3343L;
                    l = l4 ^ 0x1922B6147970L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8649955312786873757L, (long)l3);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-8807458108930675624L, (long)l3);
                    if (callSite == null) break block9;
                
                    {
                        if (object == false) break block10;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)-8917752363743473567L, (long)l3) == false) break block11;
                    }
                }
                object = false;
            }
            return (boolean)object;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l;
        Direction direction = ClientComponent129.a(objectArray);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = true;
        objectArray2[4] = Float.valueOf(0.0f);
        objectArray2[3] = l2;
        objectArray2[2] = 0;
        objectArray2[1] = direction;
        objectArray2[0] = blockPos;
        ModuleState31 moduleState31 = ModuleState31.a(objectArray2);
        ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)moduleState31, (long)-8721207282934106711L, (long)l3);
        return moduleState31.a(new Object[0]);
    }

    @Override
    public boolean addActiveTask(BlockPos blockPos, boolean bl, double d) {
        long l;
        long l2;
        long l3;
        block3: {
            Object object;
            block2: {
                long l4 = l3 = a ^ 0x70EFBA0DF4D3L;
                l2 = l4 ^ 0x9B0BD5D71C4L;
                l = l4 ^ 0x5B3D3DE44A50L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8124141974365345065L, (long)l3);
                
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-8254659336664210196L, (long)l3);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = false;
            }
            return (boolean)object;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l2;
        Direction direction = ClientComponent129.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l;
        objectArray2[0] = blockPos;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray2, (long)-8215573208241013740L, (long)l3);
    }

    @Override
    public boolean addToQueue(BlockPos blockPos, boolean bl, double d) {
        long l;
        long l2;
        long l3;
        block3: {
            Object object;
            block2: {
                long l4 = l3 = a ^ 0x6EF031E7974DL;
                l2 = l4 ^ 0x4773872EC83L;
                l = l4 ^ 0x17AF36B7125AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1378345622872618679L, (long)l3);
                
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-1229604683737282702L, (long)l3);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = false;
            }
            return (boolean)object;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l;
        Direction direction = ClientComponent129.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l2;
        objectArray2[0] = blockPos;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray2, (long)-1267245032537135938L, (long)l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canAddTask() {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = a ^ 0x69551D62744FL;
                long l2 = l ^ 0x6467BB60C001L;
                callSite = ZkmStringPool.a("r", (long)1143112007045835339L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)1003623953814201456L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)1123955232117887755L, (long)l);
            }
            
            if (callSite == null) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    @Override
    public int getActiveTaskCount() {
        long l = a ^ 0x7940B4E36311L;
        return (int)ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)1958946540088465437L, (long)l);
    }

    @Override
    public int getQueueSize() {
        long l = a ^ 0x7D582A650A0FL;
        long l2 = l ^ 0xB80EB04562AL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return (int)ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)8127147632590910579L, (long)l);
    }
}

