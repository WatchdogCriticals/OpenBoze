/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.gui.components.ClientComponent4;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

public class HClipCommand
extends ClientComponent4 {
    private static final Map i = new HashMap(13);

    public HClipCommand() {
        super("hclip", "HClip", "Clips you forwards", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = DoubleArgumentType.doubleArg();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eQ.c>";
        literalArgumentBuilder.then(HClipCommand.a(objectArray2).executes(commandContext -> {
            Vec3 vec3 = Vec3.directionFromRotation((float)0.0f, (float)HClipCommand.l.player.getViewYRot(l.getDeltaTracker().getGameTimeDeltaPartialTick(true))).normalize().scale(((Double)commandContext.getArgument("distance", Double.class)).doubleValue());
            HClipCommand.l.player.absSnapTo(HClipCommand.l.player.getX() + vec3.x, HClipCommand.l.player.getY(), HClipCommand.l.player.getZ() + vec3.z);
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

