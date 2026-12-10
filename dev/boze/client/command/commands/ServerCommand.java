/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.client.multiplayer.resolver.ServerAddress
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public class ServerCommand
extends ClientComponent4 {
    private static final long f = 10988971173816L;
    private static final Map i = new HashMap(13);

    public ServerCommand() {
        super("server", "Server", "See server info", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(this::lambda$build$0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block17: {
            v0 = var2_2 = ServerCommand.f ^ 112463780666115L;
            var4_3 = v0 ^ 9872898091077L;
            var6_4 = v0 ^ 13165508870047L;
            var8_5 = ZkmStringPool.a("r", (long)8699685843113758418L, (long)var2_2);
            v1 = ServerCommand.l;
            if (var8_5 == false) break block17;
            {
                catch (UnknownHostException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)8736344384613034498L, (long)var2_2);
                }
                ** try [egrp 1[TRYBLOCK] [3 : 43->100)] { 
lbl13:
                // 1 sources

                if (v1.hasSingleplayerServer()) {
                    v3 = new Object[3];
                    v3[2] = var4_3;
                    v3[1] = new Object[0];
                    v3[0] = "You're not connected to a server";
                    this.f(v3);
                }
            }
lbl21:
            // 1 sources

            catch (UnknownHostException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)8736344384613034498L, (long)var2_2);
            }
            v1 = ServerCommand.l;
        }
        var9_6 = v1.getCurrentServer();
        if (var8_5 == false) return 1;
        {
            catch (UnknownHostException v5) {
                throw ZkmStringPool.a("r", (Object)v5, (long)8736344384613034498L, (long)var2_2);
            }
            ** try [egrp 3[TRYBLOCK] [7 : 123->179)] { 
lbl32:
            // 1 sources

            if (var9_6 == null) {
                v6 = new Object[3];
                v6[2] = var4_3;
                v6[1] = new Object[0];
                v6[0] = "Couldn't get current server info";
                this.f(v6);
                return 1;
            }
        }
lbl41:
        // 1 sources

        catch (UnknownHostException v7) {
            throw ZkmStringPool.a("r", (Object)v7, (long)8736344384613034498L, (long)var2_2);
        }
        var10_7 = "";
        try {
            var10_7 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)var9_6.ip, (long)8844725895025347532L, (long)var2_2), (long)8808933647875896765L, (long)var2_2);
        }
        catch (UnknownHostException var11_8) {
            var10_7 = var9_6.ip;
        }
        try {
            v8 = new Object[3];
            v8[2] = var6_4;
            v8[1] = new Object[0];
            v8[0] = "IP: " + (String)var10_7;
            this.d(v8);
            v9 = this;
            v10 = "Port: " + ServerAddress.parseString((String)var9_6.ip).getPort();
            v11 = new Object[]{};
        }
        catch (UnknownHostException v12) {
            try {
                throw ZkmStringPool.a("r", (Object)v12, (long)8736344384613034498L, (long)var2_2);
            }
            catch (UnknownHostException v13) {
                throw ZkmStringPool.a("r", (Object)v13, (long)8736344384613034498L, (long)var2_2);
            }
        }
        {
            v14 = new Object[3];
            v14[2] = var6_4;
            v14[1] = v11;
            v14[0] = v10;
            v9.d(v14);
            if (ServerCommand.l.getConnection().serverBrand() == null) return 1;
        }
        v15 = new Object[3];
        v15[2] = var6_4;
        v15[1] = new Object[]{};
        v15[0] = "Brand: " + ServerCommand.l.getConnection().serverBrand();
        this.d(v15);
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

