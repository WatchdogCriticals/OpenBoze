/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.ClientAccessor8;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent1
extends ModeOption
implements ClientAccessor8 {
    private final dev.boze.client.settings.ModeOption a;
    private static final long e = 44792143303105L;

    public ClientComponent1(ClientModule clientModule, dev.boze.client.settings.ModeOption modeOption) {
        super((BaseModule)clientModule, modeOption.a, modeOption.b, modeOption.a());
        this.a = modeOption;
    }

    @Override
    public Enum getValue() {
        return this.a.a();
    }

    @Override
    public Enum setValue(Enum enum_) {
        long l = e ^ 0xC52B518087DL;
        long l2 = l ^ 0x4B03E2606A3EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = enum_;
        return this.a.a(objectArray);
    }

    @Override
    public Enum reset() {
        long l = e ^ 0x67529D280C78L;
        long l2 = l ^ 0x13D4BBCC0BF2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.b(objectArray);
    }

    @Override
    public void setValueByName(String string) {
        this.a.a(string);
    }

    @Override
    public String getValueName() {
        return this.a.a().name();
    }

    @Override
    public boolean isParent() {
        long l = e ^ 0xE1D7AB9217BL;
        long l2 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public dev.boze.client.settings.ModeOption a(Object[] objectArray) {
        return this.a;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Enum)object);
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

