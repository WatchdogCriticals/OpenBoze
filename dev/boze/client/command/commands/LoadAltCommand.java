/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParser
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.command.commands;

import com.google.gson.JsonParser;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MicrosoftAlteningMode;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.AccountsUuidHelper;
import dev.boze.client.utils.GETFileHelper;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class LoadAltCommand
extends ClientComponent4 {
    private static final long f = 12570030644540L;
    private static final Map i = new HashMap(13);

    public LoadAltCommand() {
        super("loadalt", "LoadAlt", "Load a shared Microsoft account from a share string in your clipboard", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(this::lambda$build$0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            v0 = var2_2 = LoadAltCommand.f ^ 110532435497411L;
                            var4_3 = v0 ^ 92119910279706L;
                            var6_4 = v0 ^ 123925966234049L;
                            var8_5 = v0 ^ 9503724918785L;
                            var10_6 = v0 ^ 12812454334427L;
                            var12_7 = v0 ^ 102482213699955L;
                            var15_8 = GLFW.glfwGetClipboardString((long)LoadAltCommand.l.getWindow().handle());
                            var14_9 = ZkmStringPool.a("r", (long)-3963310127477752170L, (long)var2_2);
                            if (var14_9 == false) return 1;
                            {
                                catch (Exception v1) {
                                    throw ZkmStringPool.a("r", (Object)v1, (long)-3874301287884985724L, (long)var2_2);
                                }
                            }
                            if (var15_8 != null) {
                                break block27;
                            }
                            ** GOTO lbl30
                        }
                        v2 = var15_8;
                        break block28;
                        catch (Exception v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-3874301287884985724L, (long)var2_2);
                        }
                    }
                    try {
                        block32: {
                            if (!v2.isBlank()) break block29;
                            break block32;
                            catch (Exception v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-3874301287884985724L, (long)var2_2);
                            }
                        }
                        v5 = new Object[3];
                        v5[2] = var8_5;
                        v5[1] = new Object[0];
                        v5[0] = "Your clipboard is empty.";
                        this.f(v5);
                        return 1;
                    }
                    catch (Exception v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-3874301287884985724L, (long)var2_2);
                    }
                }
                var15_8 = var15_8.trim();
                try {
                    var17_10 = Base64.getDecoder().decode(var15_8);
                    var18_12 = new String((byte[])var17_10, StandardCharsets.UTF_8);
                    var16_13 = JsonParser.parseString((String)var18_12).getAsJsonObject();
                }
                catch (Exception var17_11) {
                    v7 = new Object[3];
                    v7[2] = var8_5;
                    v7[1] = new Object[0];
                    v7[0] = "Your clipboard doesn't contain a valid share string.";
                    this.f(v7);
                    return 1;
                }
                try {
                    if (!var16_13.has("type")) ** GOTO lbl73
                    ** GOTO lbl61
                }
                catch (Exception v8) {
                    throw ZkmStringPool.a("r", (Object)v8, (long)-3874301287884985724L, (long)var2_2);
lbl61:
                    // 1 sources

                    try {
                        v9 = var16_13.get("type").getAsString().equals(MicrosoftAlteningMode.Microsoft.name());
                        ** GOTO lbl67
                    }
                    catch (Exception v10) {
                        throw ZkmStringPool.a("r", (Object)v10, (long)-3874301287884985724L, (long)var2_2);
lbl67:
                        // 1 sources

                        try {
                            if (v9) break block30;
                            ** GOTO lbl73
                        }
                        catch (Exception v11) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v11, (long)-3874301287884985724L, (long)var2_2);
lbl73:
                                // 2 sources

                                v12 = new Object[3];
                                v12[2] = var8_5;
                                v12[1] = new Object[0];
                                v12[0] = "That share string is not a Microsoft account.";
                                this.f(v12);
                                return 1;
                            }
                            catch (Exception v13) {
                                throw ZkmStringPool.a("r", (Object)v13, (long)-3874301287884985724L, (long)var2_2);
                            }
                        }
                    }
                }
            }
            v14 = new Object[2];
            v14[1] = var6_4;
            v14[0] = var16_13;
            var17_10 = (AccountsUuidHelper)new AccountsUuidHelper(null).a(v14);
            try {
                if (!ZkmStringPool.a("r", (Object)new Object[0], (long)-3946347286641372100L, (long)var2_2).a(new Object[]{var17_10})) break block31;
                ** GOTO lbl94
            }
            catch (Exception v15) {
                try {
                    throw ZkmStringPool.a("r", (Object)v15, (long)-3874301287884985724L, (long)var2_2);
lbl94:
                    // 1 sources

                    v16 = new Object[3];
                    v16[2] = var8_5;
                    v16[1] = new Object[0];
                    v16[0] = "That account is already added.";
                    this.f(v16);
                    return 1;
                }
                catch (Exception v17) {
                    throw ZkmStringPool.a("r", (Object)v17, (long)-3874301287884985724L, (long)var2_2);
                }
            }
        }
        ZkmStringPool.a("r", (Object)new Object[0], (long)-3946347286641372100L, (long)var2_2).a(new Object[]{var17_10});
        v18 = new Object[1];
        v18[0] = var12_7;
        v19 = new Object[4];
        v19[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-3946347286641372100L, (long)var2_2).a(v18);
        v19[2] = "accounts";
        v19[1] = Bootstrap.c;
        v19[0] = var4_3;
        GETFileHelper.e(v19);
        v20 = new Object[3];
        v20[2] = var10_6;
        v20[1] = new Object[]{var17_10.a()};
        v20[0] = "Account (highlight)%s(default) added.";
        this.d(v20);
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

