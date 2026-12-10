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
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.MainProfileTaskHelper;
import java.util.HashMap;
import java.util.Map;

public class ModeLockCommand2
extends ClientComponent4 {
    private static final long f = 128296167488111L;
    private static final Map i = new HashMap(13);

    public ModeLockCommand2() {
        super("unlock", "Mode Lock", "Unlock client mode", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x2B1548A643A9L;
            long l3 = l2 ^ 0x3BF4C8AABAE2L;
            long l4 = l2 ^ 0x5CB7D48CC7CDL;
            long l5 = l2 ^ 0x65A3051861F3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l5;
            objectArray[0] = false;
            ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)9161715191137716729L, (long)l);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l4;
            objectArray2[1] = Options.x;
            objectArray2[0] = true;
            MainProfileTaskHelper.d(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l3;
            objectArray3[1] = new Object[0];
            objectArray3[0] = "Unlocked mode";
            this.d(objectArray3);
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

