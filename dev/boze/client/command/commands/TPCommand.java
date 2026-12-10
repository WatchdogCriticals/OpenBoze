/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.player.AbstractClientPlayer
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.PlayerArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.AbstractClientPlayer;

public class TPCommand
extends ClientComponent4 {
    private static final long f = 20618964179516L;
    private static final Map i = new HashMap(13);

    public TPCommand() {
        super("tp", "TP", "Teleports to specified location", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = DoubleArgumentType.doubleArg();
        objectArray2[0] = "X";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = DoubleArgumentType.doubleArg();
        objectArray3[0] = "Y";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = DoubleArgumentType.doubleArg();
        objectArray4[0] = "Z";
        literalArgumentBuilder.then(TPCommand.a(objectArray2).then(TPCommand.a(objectArray3).then(TPCommand.a(objectArray4).executes(commandContext -> {
            TPCommand.l.player.setPos(((Double)commandContext.getArgument("X", Double.class)).doubleValue(), ((Double)commandContext.getArgument("Y", Double.class)).doubleValue(), ((Double)commandContext.getArgument("Z", Double.class)).doubleValue());
            return 1;
        }))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = PlayerArgument.a(new Object[0]);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ft.c>";
        literalArgumentBuilder.then(TPCommand.a(objectArray5).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x7515BA3474AFL;
            long l3 = l2 ^ 0x9824A37A6DL;
            long l4 = l2 ^ 0x7D9F30FEE8AFL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = commandContext;
                objectArray[0] = l4;
                AbstractClientPlayer abstractClientPlayer = PlayerArgument.a(objectArray);
                try {
                    if (abstractClientPlayer != null) {
                        TPCommand.l.player.setPos(abstractClientPlayer.position());
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)7754059069543858094L, (long)l);
                }
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l3;
                objectArray[1] = new Object[0];
                objectArray[0] = "Couldn't find player";
                this.f(objectArray);
            }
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

