/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.api.BozeInstance;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AddonsCommand
extends ClientComponent4 {
    private static final long f = 123255476131739L;
    private static final Map i = new HashMap(13);

    public AddonsCommand() {
        super("addons", "Addons", "Lists all addons", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = f ^ 0xE4DE6B456BFL;
            long l2 = l ^ 0x45F51B9AA5E6L;
            ArrayList arrayList = BozeInstance.INSTANCE.getAddons();
            Object[] objectArray = new Object[4];
            objectArray[3] = new Object[0];
            objectArray[2] = "Addons: " + arrayList.size();
            objectArray[1] = "Addons";
            objectArray[0] = l2;
            ChatImpl.d(objectArray);
            arrayList.forEach(addon -> {
                long l = f ^ 0x79BE7DFC7935L;
                long l2 = l ^ 0x320680D28A6CL;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{addon.name, addon.version};
                objectArray[2] = " - (highlight)%s(default) - %s";
                objectArray[1] = "Addons";
                objectArray[0] = l2;
                ChatImpl.d(objectArray);
            });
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

