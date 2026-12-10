/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModuleHelper {
    private boolean a = false;

    public void a(Object[] objectArray) {
        this.a = true;
    }

    public void b(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.a = bl;
    }

    public boolean a(Object[] objectArray) {
        return this.a;
    }

    static {
        long l = 0x77D6943E9F6FL ^ 0x2A4135486AE2L;
        if (ZkmStringPool.a("r", (long)-895909124921341970L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new Module[3], (long)-916266601825181954L, (long)l);
        }
    }
}

