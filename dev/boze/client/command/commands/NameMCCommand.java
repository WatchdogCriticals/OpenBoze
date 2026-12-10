/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.multiplayer.PlayerInfo
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.state.LongState12;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;

public class NameMCCommand
extends ClientComponent4 {
    private static final long f = 80032668758724L;
    private static final Map i = new HashMap(13);

    public NameMCCommand() {
        super("namemc", "NameMC", "Open NameMC search for a player", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = PlayerArgument2.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eY.c>";
        literalArgumentBuilder.then(NameMCCommand.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x423A41D70C8L;
            long l3 = l2 ^ 0x39AB14C0D5CBL;
            long l4 = l2 ^ 0x696FC9F8E598L;
            long l5 = l2 ^ 0x3E1D6DF6EF7DL;
            long l6 = l2 ^ 0x7748F12626CEL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = commandContext;
                objectArray[0] = l4;
                PlayerInfo playerInfo = PlayerArgument2.a(objectArray);
                String string = playerInfo.getProfile().name();
                String string2 = "https://namemc.com/search?q=" + string;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l5;
                objectArray2[0] = string2;
                LongState12.b(objectArray2);
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[]{string};
                objectArray3[2] = "Opening NameMC search for (highlight)%s";
                objectArray3[1] = "NameMC";
                objectArray3[0] = l6;
                ChatImpl.d(objectArray3);
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Failed to open NameMC search";
                ChatImpl.h(objectArray);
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

