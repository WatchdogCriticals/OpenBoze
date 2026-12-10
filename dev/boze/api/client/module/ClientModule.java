/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.client.module;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.client.core.ZkmStringPool;
import java.util.List;

public abstract class ClientModule
implements BaseModule {
    private static String b;

    public abstract List getExtensionOptions(ClientModuleExtension var1);

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    static {
        long l = 0x536663490FB7L ^ 0x39FF2FA89CE1L;
        if (ZkmStringPool.a("r", (long)-7590249953971508140L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"TFSrCc", (long)-7622188660387212736L, (long)l);
        }
    }
}

