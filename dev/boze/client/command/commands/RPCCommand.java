/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.client.DiscordPresence;
import java.util.HashMap;
import java.util.Map;

public class RPCCommand
extends ClientComponent4 {
    private static final long f = 133905726975486L;
    private static final Map i = new HashMap(13);

    public RPCCommand() {
        super("rpc", "RPC", "Sets your Discord rich presence custom text (Starscript-formatted)", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fb.c>";
        literalArgumentBuilder.then(RPCCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fb.c>"}).then(RPCCommand.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x47636B2A2E39L;
            long l2 = l ^ 0x5AE4F711C0E3L;
            String string = (String)commandContext.getArgument("text", String.class);
            DiscordPresence.y.A.d(new Object[]{string});
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Details set to: " + string;
            this.d(objectArray);
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fb.c>";
        literalArgumentBuilder.then(RPCCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fb.c>"}).then(RPCCommand.a(objectArray3).executes(commandContext -> {
            long l = f ^ 0x3FFFCCA3F448L;
            long l2 = l ^ 0x227850981A92L;
            String string = (String)commandContext.getArgument("text", String.class);
            DiscordPresence.y.B.d(new Object[]{string});
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "State set to: " + string;
            this.d(objectArray);
            return 1;
        })));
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

