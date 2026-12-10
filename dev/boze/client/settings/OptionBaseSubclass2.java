/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent132;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class OptionBaseSubclass2
extends OptionBase
implements MinecraftAccessor {
    private static final long n = 103505698020449L;

    public OptionBaseSubclass2(String string, String string2) {
        super(string, string2);
    }

    @Override
    public ClientComponent132 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = n ^ l;
        return ZkmStringPool.a("r", (Object)new Object[0], (long)7924998200430998804L, (long)l);
    }

    @Override
    public ClientComponent132 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = n ^ l;
        return ZkmStringPool.a("r", (Object)new Object[0], (long)-1553676499841633633L, (long)l);
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    @Override
    public ClientComponent132 c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        l = n ^ l;
        return ZkmStringPool.a("r", (Object)new Object[0], (long)-3981447600808783792L, (long)l);
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x15012160F16EL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.c(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x2718DB8A32C4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    @Override
    public Object a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x449D44E8D4BDL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.a(objectArray2);
    }
}

