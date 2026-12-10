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
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.state.StringState20;
import java.util.HashMap;
import java.util.Map;

public class FriendsCommand3
extends ClientComponent4 {
    private static final long f = 93329948376878L;
    private static final Map i = new HashMap(13);

    public FriendsCommand3() {
        super("add", "Friends", "Add a friend (alias for 'friends add')", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = PlayerArgument2.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/em.c>";
        literalArgumentBuilder.then(FriendsCommand3.a(objectArray2).executes(FriendsCommand3::lambda$build$0));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = FriendsCommand3.f ^ 50529940332727L;
        var3_2 = v0 ^ 42649071578382L;
        var5_3 = v0 ^ 13556113770590L;
        var7_4 = v0 ^ 101776135075853L;
        var9_5 = v0 ^ 73356476840795L;
        var11_6 = ZkmStringPool.a("r", (long)-7390163742952308286L, (long)var1_1);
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
                        throw ZkmStringPool.a("r", (Object)v2, (long)-7282550614072237015L, (long)var1_1);
                    }
                    ** try [egrp 2[TRYBLOCK] [6 : 96->194)] { 
lbl21:
                    // 1 sources

                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var13_9;
                    if (ZkmStringPool.a("r", (Object)v3, (long)-7387193068437306476L, (long)var1_1) != false) {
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
                    throw ZkmStringPool.a("r", (Object)v5, (long)-7282550614072237015L, (long)var1_1);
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
                throw ZkmStringPool.a("r", (Object)v7, (long)-7282550614072237015L, (long)var1_1);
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

