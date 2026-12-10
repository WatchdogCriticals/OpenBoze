/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.FriendArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import java.util.HashMap;
import java.util.Map;

public class FriendsCommand
extends ClientComponent4 {
    private static final long f = 97299724606215L;
    private static final Map i = new HashMap(13);

    public FriendsCommand() {
        super("del", "Friends", "Remove a friend (alias for 'friends del')", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = FriendArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eF.c>";
        literalArgumentBuilder.then(FriendsCommand.a(objectArray2).executes(FriendsCommand::lambda$build$0));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = FriendsCommand.f ^ 19332154890307L;
        var3_2 = v0 ^ 66700769432707L;
        var5_3 = v0 ^ 125662661568390L;
        var7_4 = ZkmStringPool.a("r", (long)409244578934742303L, (long)var1_1);
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = "player";
                v1[0] = var0;
                var8_5 = FriendArgument.a(v1);
                if (var7_4 != false) break block9;
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)514591573590909782L, (long)var1_1);
                    }
                    ** try [egrp 2[TRYBLOCK] [6 : 61->149)] { 
lbl17:
                    // 1 sources

                    if (ZkmStringPool.a("r", (Object)new Object[]{var8_5}, (long)430293599482236546L, (long)var1_1) != false) {
                        v3 = new Object[4];
                        v3[3] = new Object[]{var8_5.a()};
                        v3[2] = "Unfriended (highlight)%s";
                        v3[1] = "Friends";
                        v3[0] = var5_3;
                        ChatImpl.d(v3);
                    }
                    ** GOTO lbl33
                }
lbl27:
                // 1 sources

                catch (Exception v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)514591573590909782L, (long)var1_1);
                }
            }
            try {
                if (var7_4 == false) return 1;
lbl33:
                // 2 sources

                v5 = new Object[3];
                v5[2] = new Object[0];
                v5[1] = var3_2;
                v5[0] = "That person is already unfriended.";
                ChatImpl.h(v5);
                return 1;
            }
            catch (Exception v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)514591573590909782L, (long)var1_1);
            }
        }
        catch (Exception var8_6) {
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var3_2;
            v7[0] = "That person is already unfriended.";
            ChatImpl.h(v7);
        }
        return 1;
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

