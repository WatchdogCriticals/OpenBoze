/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.PlayerArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent110;
import dev.boze.client.gui.components.ClientComponent4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public class PaperClipCommand
extends ClientComponent4 {
    private static final long f = 102839509881535L;
    private static final Map i = new HashMap(13);

    public PaperClipCommand() {
        super("paperclip", "PaperClip", "Teleports to specified location using paper clip exploit", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = DoubleArgumentType.doubleArg();
        objectArray2[0] = "X";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = DoubleArgumentType.doubleArg();
        objectArray3[0] = "Y";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = DoubleArgumentType.doubleArg();
        objectArray4[0] = "Z";
        literalArgumentBuilder.then(PaperClipCommand.a(objectArray2).then(PaperClipCommand.a(objectArray3).then(PaperClipCommand.a(objectArray4).executes(commandContext -> {
            long l = f ^ 0x3B3EB2CDAD9FL;
            long l2 = l ^ 0x32BE1E0335B1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = new Vec3(((Double)commandContext.getArgument("X", Double.class)).doubleValue(), ((Double)commandContext.getArgument("Y", Double.class)).doubleValue(), ((Double)commandContext.getArgument("Z", Double.class)).doubleValue());
            ClientComponent110.c(objectArray);
            return 1;
        }))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = PlayerArgument.a(new Object[0]);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e4.c>";
        literalArgumentBuilder.then(PaperClipCommand.a(objectArray5).executes(commandContext -> {
            block3: {
                AbstractClientPlayer abstractClientPlayer;
                long l;
                block2: {
                    long l2;
                    long l3 = l2 = f ^ 0x3E06876AEC7FL;
                    l = l3 ^ 0x37862BA47451L;
                    long l4 = l3 ^ 0x79C487DDF8FCL;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = commandContext;
                    objectArray[0] = l4;
                    AbstractClientPlayer abstractClientPlayer2 = PlayerArgument.a(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)8845195112697777321L, (long)l2);
                    
                    abstractClientPlayer = abstractClientPlayer2;
                    if (callSite == false) break block2;
                    if (abstractClientPlayer == null) break block3;
                
                    abstractClientPlayer = abstractClientPlayer2;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = abstractClientPlayer.position();
                ClientComponent110.c(objectArray);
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

