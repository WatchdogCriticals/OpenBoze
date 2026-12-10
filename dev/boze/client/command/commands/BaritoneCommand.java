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
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.BaritoneBlockHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class BaritoneCommand
extends ClientComponent4 {
    private static final long f = 77266079705095L;
    private static final Map i = new HashMap(13);

    public BaritoneCommand() {
        super("baritone", "Baritone", "Run Baritone commands", new String[]{"b"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/er.c>";
        literalArgumentBuilder.then(BaritoneCommand.a(objectArray2).executes(commandContext -> {
            String string;
            long l;
            block5: {
                int n;
                long l2;
                long l3 = l2 = f ^ 0xD2561CACAA8L;
                long l4 = l3 ^ 0x2EBAC7EA6159L;
                l = l3 ^ 0x453FC9FD2229L;
                string = (String)commandContext.getArgument("command", String.class);
                CallSite callSite = ZkmStringPool.a("r", (long)2787546721648906438L, (long)l2);
                
                n = BaritoneBlockHelper.a();
                if (callSite == false) return n;
            
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "Baritone is not loaded.";
                this.e(objectArray);
                return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = string;
            BaritoneBlockHelper.a(objectArray);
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

