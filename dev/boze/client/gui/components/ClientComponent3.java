/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.utils.access.ClientAccessor8;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent3
extends dev.boze.api.option.ToggleOption
implements ClientAccessor8 {
    private final ToggleOption a;
    private static String c;
    private static final long g;

    public ClientComponent3(ClientModule clientModule, ToggleOption toggleOption) {
        super((BaseModule)clientModule, toggleOption.a, toggleOption.b, false);
        this.a = toggleOption;
    }

    @Override
    public Boolean getValue() {
        return this.a.a();
    }

    @Override
    public Boolean setValue(Boolean bl) {
        long l = g ^ 0x214446547AFCL;
        long l2 = l ^ 0x6BCE591E3646L;
        Object[] objectArray = new Object[2];
        objectArray[1] = bl;
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public Boolean reset() {
        long l = g ^ 0x5EF2B140DFDBL;
        long l2 = l ^ 0x5FE5C1283FD5L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.b(objectArray);
    }

    @Override
    public boolean isParent() {
        long l = g ^ 0x684D27968C47L;
        long l2 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public ToggleOption a(Object[] objectArray) {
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

    public static void b(String string) {
        c = string;
    }

    public static String a() {
        return c;
    }

    static {
        g = 86778319338749L;
        long l = g ^ 0x748780340112L;
        if (ZkmStringPool.a("r", (long)-138786624429716044L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)"j11v6b", (long)-571748575759181325L, (long)l);
        }
    }
}

