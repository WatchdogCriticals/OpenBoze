/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class OptionBaseSubclass
extends OptionBase
implements MinecraftAccessor {
    private static final long n = 84160066647763L;

    public OptionBaseSubclass(String string, String string2) {
        super(string, string2);
    }

    @Override
    public MacroComponent1 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = n ^ l;
        return ZkmStringPool.a("r", (Object)new Object[0], (long)-3537504562290573792L, (long)l);
    }

    @Override
    public MacroComponent1 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = n ^ l;
        return ZkmStringPool.a("r", (Object)new Object[0], (long)7815002514215673020L, (long)l);
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    @Override
    public MacroComponent1 c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = n ^ l;
        return ZkmStringPool.a("r", (Object)new Object[0], (long)-5886456478511735161L, (long)l);
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x576EA8B93D09L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.c(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3CE772AA1E57L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    @Override
    public Object a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x6EFFC751DD39L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.a(objectArray2);
    }
}

