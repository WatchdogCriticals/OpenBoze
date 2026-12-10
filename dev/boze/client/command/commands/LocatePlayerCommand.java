/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.Player;

public class LocatePlayerCommand
extends ClientComponent4 {
    private static final long f = 118100224755720L;
    private static final Map i = new HashMap(13);

    public LocatePlayerCommand() {
        super("locateplayer", "LocatePlayer", "Shows the coords of a player in visual range", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = PlayerArgument2.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eV.c>";
        literalArgumentBuilder.then(LocatePlayerCommand.a(objectArray2).executes(commandContext -> {
            block9: {
                Player player;
                long l;
                block8: {
                    CallSite callSite;
                    block7: {
                        long l2;
                        long l3 = l2 = f ^ 0x6B00E9CB3B6DL;
                        long l4 = l3 ^ 0x25EFD315D4F1L;
                        l = l3 ^ 0x6427774B3041L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = commandContext;
                        objectArray[0] = l4;
                        PlayerInfo playerInfo = PlayerArgument2.a(objectArray);
                        callSite = ZkmStringPool.a("r", (long)-753046424434889410L, (long)l2);
                        UUID uUID = playerInfo.getProfile().id();
                        player = LocatePlayerCommand.l.level.getPlayerByUUID(uUID);
                        
                        if (callSite != false) break block7;
                    
                        {
                            if (player != null) break block8;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l;
                        objectArray2[1] = new Object[0];
                        objectArray2[0] = "Player is not in visual range";
                        this.d(objectArray2);
                    }
                    if (callSite == false) break block9;
                }
                int n = (int)player.getZ();
                int n2 = (int)player.getY();
                int n3 = (int)player.getX();
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Player is at " + n3 + ", " + n2 + ", " + n;
                this.d(objectArray);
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

