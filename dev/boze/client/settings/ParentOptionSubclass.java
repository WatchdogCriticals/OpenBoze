/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.settings;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.ParentOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.utils.access.ClientAccessor8;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ParentOptionSubclass
extends ParentOption
implements ClientAccessor8 {
    private final ValueSetting4 a;
    private static final long c = 104182827890004L;

    public ParentOptionSubclass(ClientModule clientModule, ValueSetting4 valueSetting4) {
        super(clientModule, valueSetting4.a, valueSetting4.b);
        this.a = valueSetting4;
    }

    @Override
    public Boolean getValue() {
        return false;
    }

    @Override
    public Boolean setValue(Boolean bl) {
        return false;
    }

    @Override
    public Boolean reset() {
        return false;
    }

    @Override
    public boolean isParent() {
        long l = c ^ 0x78617501C5EEL;
        long l2 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public ValueSetting4 a(Object[] objectArray) {
        return this.a;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Boolean)object);
    }

    @Override
    public Object getValue() {
        return this.getValue();
    }

    @Override
    public OptionBase a(Object[] objectArray) {
        return this.a(new Object[0]);
    }
}

