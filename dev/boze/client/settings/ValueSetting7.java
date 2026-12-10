/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.settings.OptionBase;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ValueSetting7
extends OptionBase {
    private boolean n = false;
    private final OptionBase[] o;

    public ValueSetting7(String string, String string2, OptionBase[] optionBaseArray, long l) {
        super(string, string2);
        for (OptionBase optionBase : optionBaseArray) {
            optionBase.e = this;
        }
        this.o = new OptionBase[optionBaseArray.length + 1];
        this.o[0] = this;
        System.arraycopy(optionBaseArray, 0, this.o, 1, optionBaseArray.length);
    }

    public OptionBase[] a(Object[] objectArray) {
        return this.o;
    }

    @Override
    public Boolean a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public Boolean b(Object[] objectArray) {
        this.n = false;
        return false;
    }

    @Override
    public Boolean c(Object[] objectArray) {
        Boolean bl = (Boolean)objectArray[0];
        this.n = bl;
        return this.n;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    public Boolean d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return false;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return this.d(new Object[]{compoundTag});
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a(new Object[0]);
    }
}

