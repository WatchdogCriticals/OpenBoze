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
import dev.boze.client.systems.modules.render.NewChunks;
import java.util.HashMap;
import java.util.Map;

public class NewChunksCommand
extends ClientComponent4 {
    private static final long f = 79511923272977L;
    private static final Map i = new HashMap(13);

    public NewChunksCommand() {
        super("newchunks", "NewChunks", "Manage NewChunks data", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(NewChunksCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eZ.c>"}).executes(commandContext -> {
            long l = f ^ 0x3C2D17152D69L;
            long l2 = l ^ 0x10331F95C35CL;
            ZkmStringPool.a("\u00fd", (Object)NewChunks.x, (Object)new Object[0], (long)365750659928600487L, (long)l);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Cleared all tracked chunks";
            this.d(objectArray);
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

