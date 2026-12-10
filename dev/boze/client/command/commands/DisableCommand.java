/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class DisableCommand
extends ClientComponent4 {
    private static final long f = 126632489359552L;
    private static final Map i = new HashMap(13);

    public DisableCommand() {
        super("disable", "Disable", "Disables modules", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eH.c>";
        literalArgumentBuilder.then(DisableCommand.a(objectArray2).executes(commandContext -> {
            int n;
            long l = f ^ 0x41876CF87149L;
            long l2 = l ^ 0x70E38E9BF8D5L;
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            CallSite callSite = ZkmStringPool.a("r", (long)-1197792017998465070L, (long)l);
            
            n = baseModule.setState(false);
            if (callSite != false) return n;
        
            {
                if (n == 0) return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = baseModule;
            ClientComponent145.b(objectArray);
            return 1;
        }));
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

