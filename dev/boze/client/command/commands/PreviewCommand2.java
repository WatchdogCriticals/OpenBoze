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
import dev.boze.client.utils.PreviewModuleHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class PreviewCommand2
extends ClientComponent4 {
    private static final long f = 22497456762361L;
    private static final Map i = new HashMap(13);

    public PreviewCommand2() {
        super("preview", "Preview", "Try a shared config/preset without saving it", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e_.c>";
        literalArgumentBuilder.then(PreviewCommand2.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x439F81A0FC08L;
            long l2 = l ^ 0x429B14592CD3L;
            String string = (String)commandContext.getArgument("codes", String.class);
            Object[] objectArray = new Object[2];
            objectArray[1] = Arrays.asList(string.trim().split("\\s+"));
            objectArray[0] = l2;
            PreviewModuleHelper.a.a(objectArray);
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

