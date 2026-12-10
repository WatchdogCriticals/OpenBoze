/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.MicrosoftAccountArgument;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.AccountsUuidHelper;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class ShareAltCommand
extends ClientComponent4 {
    private static final long f = 137414793293061L;
    private static final Map i = new HashMap(13);

    public ShareAltCommand() {
        super("sharealt", "ShareAlt", "Copy a share string for a Microsoft account to clipboard", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = MicrosoftAccountArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fq.c>";
        literalArgumentBuilder.then(ShareAltCommand.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x4233A4CE43F9L;
            long l3 = l2 ^ 0x5B13B425ED0AL;
            long l4 = l2 ^ 0x5A873C4F6DD8L;
            long l5 = l2 ^ 0xC14E274E370L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "alt";
            objectArray[0] = commandContext;
            AccountsUuidHelper accountsUuidHelper = MicrosoftAccountArgument.a(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            String string = accountsUuidHelper.a(objectArray2).toString();
            String string2 = Base64.getEncoder().encodeToString(string.getBytes(StandardCharsets.UTF_8));
            GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l4;
            objectArray3[1] = new Object[]{accountsUuidHelper.a()};
            objectArray3[0] = "Copied a share string for (highlight)%s(default) to clipboard.";
            this.d(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l3;
            objectArray4[1] = new Object[0];
            objectArray4[0] = "This string grants full access to the account. Only share it with people you trust.";
            this.e(objectArray4);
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

