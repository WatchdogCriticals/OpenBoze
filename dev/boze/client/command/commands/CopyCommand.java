/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.gui.components.ClientComponent4;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class CopyCommand
extends ClientComponent4 {
    private static final long f = 36026831353957L;
    private static final Map i = new HashMap(13);

    public CopyCommand() {
        super("copy", "Copy", "Copy player position and rotation (to clipboard)", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(CopyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eB.c>"}).executes(commandContext -> {
            long l = f ^ 0x3AC13A0ADB74L;
            long l2 = l ^ 0x7E4BDB072035L;
            String string = Math.round(CopyCommand.l.player.getX()) + " " + Math.round(CopyCommand.l.player.getY()) + " " + Math.round(CopyCommand.l.player.getZ());
            GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Copied position: " + string;
            this.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(CopyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eB.c>"}).executes(commandContext -> {
            long l = f ^ 0x5E79542A1E6BL;
            long l2 = l ^ 0x1AF3B527E52AL;
            String string = Math.round(CopyCommand.l.player.getYRot()) + " " + Math.round(CopyCommand.l.player.getXRot());
            GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Copied rotation: " + string;
            this.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(CopyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eB.c>"}).executes(commandContext -> {
            long l = f ^ 0x548C2E330A82L;
            long l2 = l ^ 0x1006CF3EF1C3L;
            String string = Math.round(CopyCommand.l.player.getX()) + " " + Math.round(CopyCommand.l.player.getY()) + " " + Math.round(CopyCommand.l.player.getZ()) + " " + Math.round(CopyCommand.l.player.getYRot()) + " " + Math.round(CopyCommand.l.player.getXRot());
            GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Copied position and rotation: " + string;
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

