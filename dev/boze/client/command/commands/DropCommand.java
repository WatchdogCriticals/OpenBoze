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
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.misc.InventoryTweaks;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class DropCommand
extends ClientComponent4 {
    private static final long f = 78281866763540L;
    private static final Map i = new HashMap(13);

    public DropCommand() {
        super("drop", "Drop", "Drops your inventory, same as the inventory Drop button", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            long l2;
            long l3;
            block5: {
                int n;
                long l4 = l3 = f ^ 0x639D3EFF048BL;
                long l5 = l4 ^ 0x78E254AD9587L;
                l2 = l4 ^ 0x40E193529ABBL;
                l = l4 ^ 0x14637816144AL;
                CallSite callSite = ZkmStringPool.a("r", (long)6878826779511326660L, (long)l3);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                n = ClientComponent80.a(objectArray);
                if (callSite != false) return n;
            
                if (n != 0) break block5;
                return 1;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Dropping inventory";
            this.d(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray2, (long)6863350864785214288L, (long)l3);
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

