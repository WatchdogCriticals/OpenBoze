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
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SpawnToggleMode;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.misc.FakePlayer;
import java.util.HashMap;
import java.util.Map;

public class FakePlayerCommand
extends ClientComponent4 {
    private static final long f = 59861162422014L;
    private static final Map i = new HashMap(13);

    public FakePlayerCommand() {
        super("fakeplayer", "FakePlayer", "Spawns a fake player", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(FakePlayerCommand::lambda$build$0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        block15: {
            var1_1 = FakePlayerCommand.f ^ 61737414153612L;
            var3_2 = var1_1 ^ 2502975797592L;
            var5_3 = ZkmStringPool.a("r", (long)-4651620494461597413L, (long)var1_1);
            
            v0 = FakePlayer.x;
        
            {
                if (v0.y.a() != SpawnToggleMode.Toggle) ** GOTO lbl27
                v4 = FakePlayer.x;
                v5 = ZkmStringPool.a("\u00fd", (Object)FakePlayer.x, (Object)new Object[0], (long)-4760890353758923664L, (long)var1_1) == false;
            }
            
            v6 = new Object[2];
            v6[1] = var3_2;
            v6[0] = v5;
            ZkmStringPool.a("\u00fd", (Object)v4, (Object)v6, (long)-4684822909508678504L, (long)var1_1);
            return 1;
lbl27:
            // 1 sources

            v7 = FakePlayer.x;
        
            
            v9 = ZkmStringPool.a("\u00fd", (Object)v7, (Object)new Object[0], (long)-4760890353758923664L, (long)var1_1);
        
            {
                if (v9 == false) break block15;
            }
            v12 = new Object[2];
            v12[1] = var3_2;
            v12[0] = false;
            ZkmStringPool.a("\u00fd", (Object)FakePlayer.x, (Object)v12, (long)-4684822909508678504L, (long)var1_1);
        }
        v13 = new Object[2];
        v13[1] = var3_2;
        v13[0] = true;
        ZkmStringPool.a("\u00fd", (Object)FakePlayer.x, (Object)v13, (long)-4684822909508678504L, (long)var1_1);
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

