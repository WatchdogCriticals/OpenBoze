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
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.state.StringState20;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FriendsCommand2
extends ClientComponent4 {
    private static final long f = 109026917883207L;
    private static final Map i = new HashMap(13);

    public FriendsCommand2() {
        super("friends", "Friends", "Manage friends", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = PlayerArgument2.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>";
        literalArgumentBuilder.then(FriendsCommand2.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>"}).then(FriendsCommand2.a(objectArray2).executes(FriendsCommand2::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = FriendArgument.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>";
        literalArgumentBuilder.then(FriendsCommand2.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>"}).then(FriendsCommand2.a(objectArray3).executes(FriendsCommand2::lambda$build$1)));
        literalArgumentBuilder.then(FriendsCommand2.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eP.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0xA32D8A94194L;
            long l3 = l2 ^ 0x4E02F83A7BD0L;
            long l4 = l3 >>> 16;
            int n = (int)(l3 << 48 >>> 48);
            long l5 = l2 ^ 0x6A33CDE3BE87L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l5;
            objectArray[1] = new Object[0];
            objectArray[0] = "Friends: " + ((ArrayList)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)6402759073240533303L, (long)l))).size();
            ChatImpl.c(objectArray);
            ChatImpl.a(l4, "Friends", ZkmStringPool.a("r", (Object)new Object[0], (long)6402759073240533303L, (long)l).stream().map(StringState20::a).toList(), (short)n);
            return 1;
        }));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$1(CommandContext var0) {
        v0 = var1_1 = FriendsCommand2.f ^ 105486761082624L;
        var3_2 = v0 ^ 80930006709632L;
        var5_3 = v0 ^ 8216703125125L;
        var7_4 = ZkmStringPool.a("r", (long)2758223056669970478L, (long)var1_1);
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = "player";
                v1[0] = var0;
                var8_5 = FriendArgument.a(v1);
                if (var7_4 == false) break block9;
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)2878119730500722398L, (long)var1_1);
                    }
                    ** try [egrp 2[TRYBLOCK] [6 : 61->149)] { 
lbl17:
                    // 1 sources

                    if (ZkmStringPool.a("r", (Object)new Object[]{var8_5}, (long)2664935315229470593L, (long)var1_1) != false) {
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
                    throw ZkmStringPool.a("r", (Object)v4, (long)2878119730500722398L, (long)var1_1);
                }
            }
            try {
                if (var7_4 != false) return 1;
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
                throw ZkmStringPool.a("r", (Object)v6, (long)2878119730500722398L, (long)var1_1);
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = FriendsCommand2.f ^ 107745517394256L;
        var3_2 = v0 ^ 102298612217472L;
        var5_3 = v0 ^ 131477638173648L;
        var7_4 = v0 ^ 43228188599171L;
        var9_5 = v0 ^ 63187022880981L;
        var11_6 = ZkmStringPool.a("r", (long)4827479448761178700L, (long)var1_1);
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = var0;
                v1[0] = var7_4;
                var12_7 = PlayerArgument2.a(v1).getProfile();
                var13_9 = new StringState20(var12_7.name());
                if (var11_6 != false) break block9;
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)4729092607235307662L, (long)var1_1);
                    }
                    ** try [egrp 2[TRYBLOCK] [6 : 96->194)] { 
lbl21:
                    // 1 sources

                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var13_9;
                    if (ZkmStringPool.a("r", (Object)v3, (long)4824781041306884122L, (long)var1_1) != false) {
                        v4 = new Object[4];
                        v4[3] = new Object[]{var13_9.a()};
                        v4[2] = "Friended (highlight)%s";
                        v4[1] = "Friends";
                        v4[0] = var9_5;
                        ChatImpl.d(v4);
                    }
                    ** GOTO lbl41
                }
lbl35:
                // 1 sources

                catch (Exception v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)4729092607235307662L, (long)var1_1);
                }
            }
            try {
                if (var11_6 == false) return 1;
lbl41:
                // 2 sources

                v6 = new Object[3];
                v6[2] = new Object[0];
                v6[1] = var5_3;
                v6[0] = "That person is already friended.";
                ChatImpl.h(v6);
                return 1;
            }
            catch (Exception v7) {
                throw ZkmStringPool.a("r", (Object)v7, (long)4729092607235307662L, (long)var1_1);
            }
        }
        catch (Exception var12_8) {
            v8 = new Object[3];
            v8[2] = new Object[0];
            v8[1] = var5_3;
            v8[0] = "Error friending player";
            ChatImpl.h(v8);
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

