/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.settings;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.PageOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor8;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PageOptionSubclass
extends PageOption
implements ClientAccessor8 {
    private final ValueSetting7 a;
    private static final long e = 84856709007860L;

    public PageOptionSubclass(ClientModule clientModule, ValueSetting7 valueSetting7) {
        super(clientModule, valueSetting7.a, valueSetting7.b);
        this.a = valueSetting7;
    }

    @Override
    public boolean isSelected() {
        return this.a.a(new Object[0]);
    }

    @Override
    public void setSelected(boolean bl) {
        this.a.c(new Object[]{bl});
    }

    @Override
    public boolean isParent() {
        long l = e ^ 0x6B8CBC8C394EL;
        long l2 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public ValueSetting7 a(Object[] objectArray) {
        return this.a;
    }

    @Override
    public OptionBase a(Object[] objectArray) {
        return this.a(new Object[0]);
    }
}

