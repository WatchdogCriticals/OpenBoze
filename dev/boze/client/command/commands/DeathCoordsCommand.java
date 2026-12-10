/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent127;
import dev.boze.client.gui.components.ClientComponent4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class DeathCoordsCommand
extends ClientComponent4 {
    private static final long f = 43517817802303L;
    private static final Map i = new HashMap(13);

    public DeathCoordsCommand() {
        super("deathcoords", "DeathCoords", "Print last death coordinates and dimension", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            block5: {
                int n;
                long l2;
                long l3 = l2 = f ^ 0x2FF564E7626FL;
                long l4 = l3 ^ 0x6F2C086B38AEL;
                l = l3 ^ 0x6C2FEB84EF74L;
                long l5 = l3 ^ 0x3C302A903829L;
                CallSite callSite = ZkmStringPool.a("r", (long)2904850316064464441L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                n = ClientComponent127.a.a(objectArray);
                if (callSite == false) return n;
            
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "No death recorded";
                this.f(objectArray);
                return 1;
            }
            String string = ClientComponent127.a.e.replace("_", " ");
            Integer n = ClientComponent127.a.d;
            Integer n2 = ClientComponent127.a.c;
            Integer n3 = ClientComponent127.a.b;
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Last death: X" + n3 + " Y" + n2 + " Z" + n + " in " + string;
            this.d(objectArray);
            return 1;
        });
        literalArgumentBuilder.then(DeathCoordsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eD.c>"}).executes(commandContext -> {
            long l = f ^ 0x2D622BC43575L;
            long l2 = l ^ 0x6EB8A4A7B86EL;
            ClientComponent127.a.a(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Death coords cleared";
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

