/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.ConnectScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.multiplayer.resolver.ServerAddress
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public class RelogCommand
extends ClientComponent4 {
    private static final long f = 60116659354049L;
    private static final Map i = new HashMap(13);

    public RelogCommand() {
        super("relog", "Relog", "Disconnect and reconnect to the server", new String[]{"reconnect"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = f ^ 0x5F6F141214ECL;
            long l2 = l ^ 0x4020F926559L;
            Object[] objectArray = new Object[2];
            objectArray[1] = 0.0;
            objectArray[0] = l2;
            this.g(objectArray);
            return 1;
        });
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = DoubleArgumentType.doubleArg((double)0.0, (double)60.0);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fe.c>";
        literalArgumentBuilder.then(RelogCommand.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x237E53F3F352L;
            long l2 = l ^ 0x7813487382E7L;
            double d = DoubleArgumentType.getDouble((CommandContext)commandContext, (String)"delay");
            Object[] objectArray = new Object[2];
            objectArray[1] = d;
            objectArray[0] = l2;
            this.g(objectArray);
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] var1_1) {
        block54: {
            block53: {
                block52: {
                    block51: {
                        block50: {
                            block49: {
                                block47: {
                                    block48: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (Double)var1_1[1];
                                        v0 = var2_2 = RelogCommand.f ^ var2_2;
                                        var6_4 = v0 ^ 66109195576651L;
                                        var8_5 = v0 ^ 69423263232657L;
                                        var11_6 = RelogCommand.l.getCurrentServer();
                                        var10_7 = ZkmStringPool.a("r", (long)8481767889244865500L, (long)var2_2);
                                        
                                        v1 = var11_6;
                                        if (var10_7 == false) break block47;
                                    
                                        {
                                            if (v1 == null) break block48;
                                            if (var11_6.ip != null && !var11_6.ip.isEmpty()) break block49;
                                        }
                                    }
                                    v1 = ZkmStringPool.a("r", (Object)new Object[0], (long)8403740232761958854L, (long)var2_2).e.a;
                                }
                                var11_6 = v1;
                            }
                            v8 = var11_6;
                            
                            if (var10_7 == false) break block50;
                            if (v8 != null) {
                            }
                            ** GOTO lbl62
                        
                            v8 = var11_6;
                        }
                        
                        v10 = v8.ip;
                        if (var10_7 == false) break block51;
                    
                        {
                            if (v10 == null) ** GOTO lbl62
                        }
                        v10 = var11_6.ip;
                    }
                    
                    if (!v10.isEmpty()) break block52;
lbl62:
                    // 3 sources

                    v13 = new Object[3];
                    v13[2] = var6_4;
                    v13[1] = new Object[0];
                    v13[0] = "No server info available to reconnect to.";
                    this.f(v13);
                    return;
                
                }
                var12_8 = RelogCommand.l.getConnection();
                
                if (var10_7 == false) return;
            
                {
                    if (var12_8 != null) break block53;
                }
                v17 = new Object[3];
                v17[2] = var6_4;
                v17[1] = new Object[0];
                v17[0] = "Not connected to a server.";
                this.f(v17);
                return;
            }
            var13_9 = var11_6;
            var14_10 = ServerAddress.parseString((String)var11_6.ip);
            
            cfr_temp_0 = var4_3 - 0.0;
            v18 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        
            {
                if (v18 <= 0) break block54;
            }
            v21 = new Object[3];
            v21[2] = var8_5;
            v21[1] = new Object[]{var4_3};
            v21[0] = "Relogging in %.1fs...";
            this.d(v21);
        }
        
        ZkmStringPool.a("\u00fd", (Object)var12_8.getConnection(), (Object)ZkmStringPool.a("r", (Object)"Relogging...", (long)8456397954027562038L, (long)var2_2), (long)8555224363076358709L, (long)var2_2);
        ZkmStringPool.a("\u00fd", (Object)var12_8.getConnection(), (long)8582310730321768126L, (long)var2_2);
        ZkmStringPool.a("\u00fd", (Object)var12_8.getConnection(), (long)8368763878084086490L, (long)var2_2);
        cfr_temp_1 = var4_3 - 0.0;
        v22 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
    
        
        if (v22 <= 0) {
            ConnectScreen.startConnecting((Screen)new TitleScreen(), (Minecraft)RelogCommand.l, (ServerAddress)var14_10, (ServerData)var13_9, (boolean)false, null);
            return;
        }
    
        var15_11 = (long)(var4_3 * 1000.0);
        var21_12 = var13_9;
        var20_13 = var14_10;
        var18_14 = var15_11;
        var17_15 = new Thread((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$relog$0(long net.minecraft.client.multiplayer.resolver.ServerAddress net.minecraft.client.multiplayer.ServerData ), ()V)((long)var18_14, (ServerAddress)var20_13, (ServerData)var21_12));
        var17_15.setName("Boze-Relog");
        var17_15.setDaemon(true);
        var17_15.start();
    }

    private static /* synthetic */ void lambda$relog$0(long l, ServerAddress serverAddress, ServerData serverData) {
        try {
            Thread.sleep(l);
        }
        catch (InterruptedException interruptedException) {
            return;
        }
        ServerData serverData2 = serverData;
        ServerAddress serverAddress2 = serverAddress;
        RelogCommand.l.execute(() -> ConnectScreen.startConnecting((Screen)new TitleScreen(), (Minecraft)l, (ServerAddress)serverAddress2, (ServerData)serverData2, (boolean)false, null));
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

