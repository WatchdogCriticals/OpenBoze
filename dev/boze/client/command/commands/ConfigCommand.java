/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.settings.CommandOption;
import dev.boze.client.settings.MigratedConfigSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Configs;
import java.util.HashMap;
import java.util.Map;

public class ConfigCommand
extends ClientComponent4 {
    private static final Map i = new HashMap(13);

    public ConfigCommand() {
        super("config", "Config", "Manage configs", new String[]{"configs"});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var2_3 = (LiteralArgumentBuilder)var1_1[1];
        v0 = var3_2;
        var5_4 = v0 ^ 52465454441154L;
        var7_5 = v0 ^ 52465454441154L;
        var10_6 = ZkmStringPool.a("\u00fd", (Object)Configs.x, (Object)new Object[0], (long)4562460769986225770L, (long)var3_2).iterator();
        var9_7 = ZkmStringPool.a("r", (long)4406267816643464015L, (long)var3_2);
        while (var10_6.hasNext()) {
            block11: {
                block12: {
                    block10: {
                        var11_8 = (OptionBase)var10_6.next();
                        
                        v1 = var11_8 instanceof CommandOption;
                        if (var9_7 == false) break block10;
                        if (v1) {
                        }
                        ** GOTO lbl-1000
                    
                        var12_9 = (CommandOption)var11_8;
                        
                        v3 = new Object[2];
                        v3[1] = var2_3;
                        v3[0] = var5_4;
                        var12_9.g(v3);
                        v4 = var9_7;
                        if (var3_2 < 0L) break block11;
                        if (v4 != false) break block12;
                    
lbl-1000:
                        // 2 sources

                        {
                            v1 = var11_8 instanceof MigratedConfigSetting;
                        }
                    }
                    if (v1) {
                        var13_10 = (MigratedConfigSetting)var11_8;
                        v7 = new Object[2];
                        v7[1] = var2_3;
                        v7[0] = var7_5;
                        var13_10.g(v7);
                    }
                }
                v4 = var9_7;
            }
            if (v4 != false) continue;
        }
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

