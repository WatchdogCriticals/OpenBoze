/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.WaypointArgument;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.misc.RotationLock;
import java.util.HashMap;
import java.util.Map;

public class RotationLockCommand
extends ClientComponent4 {
    private static final long f = 34706018639442L;
    private static final Map i = new HashMap(13);

    public RotationLockCommand() {
        super("rotationlock", "RotationLock", "Sets RotationLock waypoint target", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = WaypointArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fi.c>";
        literalArgumentBuilder.then(RotationLockCommand.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x2449A8CDF44L;
            long l2 = l ^ 0x799AC2148232L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "waypoint";
            objectArray[0] = commandContext;
            String string = WaypointArgument.a(objectArray);
            RotationLock.x.C.d(new Object[]{string});
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l2;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Set waypoint to " + string;
            this.d(objectArray2);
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

