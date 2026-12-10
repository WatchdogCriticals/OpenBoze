/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.client.gui.screens.DeathScreen
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;

public class AutoCrystalCommand
extends ClientComponent4 {
    public static final AutoCrystalCommand f;
    private static final long g;
    private static final Map k;

    private AutoCrystalCommand() {
        super("autocrystal", "AutoCrystal", "AutoCrystal command", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(AutoCrystalCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ep.c>"}).executes(this::lambda$build$0));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=100)
    public void a(ModuleState12 moduleState12) {
        block6: {
            boolean bl;
            block5: {
                long l = g ^ 0x233046AAD949L;
                long l2 = l ^ 0x277F31F56CD9L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6053591442259599980L, (long)l);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite == false) break block5;
            
                {
                    if (!bl) break block6;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "Suicide successful";
                this.d(objectArray);
                bl = false;
            }
            ClientComponent62.a = bl;
            Bootstrap.d.unsubscribe(f);
        }
    }

    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        long l = g ^ 0x21F9032EBE02L;
        long l2 = l ^ 0x1DB5B38E04AEL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) {
            Bootstrap.d.unsubscribe(f);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block10: {
            v0 = var2_2 = AutoCrystalCommand.g ^ 39398595132106L;
            var4_3 = v0 ^ 40242366388352L;
            var6_4 = v0 ^ 43543521120090L;
            var8_5 = ZkmStringPool.a("r", (long)763333720634479141L, (long)var2_2);
            
            v1 = ClientComponent62.a;
        
            {
                if (!v1) break block10;
            }
            v4 = new Object[3];
            v4[2] = var4_3;
            v4[1] = new Object[0];
            v4[0] = "Already killing yourself";
            this.f(v4);
            return 1;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)784091367596237692L, (long)var2_2) != false) {
        }
        ** GOTO lbl39
    
        
        ClientComponent62.a = true;
        v6 = new Object[3];
        v6[2] = var6_4;
        v6[1] = new Object[0];
        v6[0] = "Killing yourself...";
        this.d(v6);
        Bootstrap.d.subscribe(AutoCrystalCommand.f);
        return 1;
lbl39:
        // 1 sources

        v7 = new Object[3];
        v7[2] = var4_3;
        v7[1] = new Object[0];
        v7[0] = "AutoCrystal not enabled";
        this.f(v7);
        return 1;
    
    }

    static {
        g = 105560367068852L;
        k = new HashMap(13);
        f = new AutoCrystalCommand();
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

