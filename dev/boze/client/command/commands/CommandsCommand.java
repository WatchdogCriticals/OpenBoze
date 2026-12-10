/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent6;
import dev.boze.client.instances.impl.ChatImpl;
import java.util.HashMap;
import java.util.Map;

public class CommandsCommand
extends ClientComponent4 {
    private static final long f = 22969825417714L;
    private static final Map i = new HashMap(13);

    public CommandsCommand() {
        super("commands", "Commands", "Shows all commands", new String[]{"help"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0xB5D876D9FE6L;
            long l3 = l2 ^ 0x1C9048D9A440L;
            long l4 = l2 ^ 0x17988A3EAA5L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Commands:";
            ChatImpl.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = ((ClientComponent6)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)4671211992403622485L, (long)l))).a(new Object[0]).stream().map(ClientComponent4::a).toList();
            ChatImpl.l(objectArray2);
            return 1;
        });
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

