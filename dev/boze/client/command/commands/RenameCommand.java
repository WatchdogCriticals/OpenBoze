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
import dev.boze.client.command.arguments.ModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class RenameCommand
extends ClientComponent4 {
    private static final long f = 27026018420116L;
    private static final Map i = new HashMap(13);

    public RenameCommand() {
        super("rename", "Rename", "Renames modules", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ModuleArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ff.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.string();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ff.c>";
        literalArgumentBuilder.then(RenameCommand.a(objectArray2).then(RenameCommand.a(objectArray3).executes(commandContext -> {
            long l = f ^ 0x2AA74854AE71L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = ModuleArgument.a(objectArray);
            ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[]{(String)commandContext.getArgument("title", String.class)}, (long)-1268522965164372700L, (long)l);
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

