/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.MacroArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.Notifications;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class DeactivateCommand
extends ClientComponent4 {
    private static final long f = 28898279291853L;
    private static final Map i = new HashMap(13);

    public DeactivateCommand() {
        super("deactivate", "Deactivate", "Deactivates macros", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = MacroArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eC.c>";
        literalArgumentBuilder.then(DeactivateCommand.a(objectArray2).executes(commandContext -> {
            int n;
            long l = f ^ 0x73B81249B44EL;
            long l2 = l ^ 0x52512E13AB41L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "macro";
            objectArray[0] = commandContext;
            ClientComponent103 clientComponent103 = MacroArgument.a(objectArray);
            CallSite callSite = ZkmStringPool.a("r", (long)5290267063686173144L, (long)l);
            
            clientComponent103.c = false;
            n = Notifications.x.an.a().booleanValue();
            if (callSite != false) return n;
        
            {
                if (n == 0) return 1;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = "Deactivated macro (highlight)" + clientComponent103.a;
            objectArray2[1] = "Deactivate";
            objectArray2[0] = l2;
            ChatImpl.d(objectArray2);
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

