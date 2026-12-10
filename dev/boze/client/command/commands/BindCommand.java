/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.screens.Screen
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ModuleArgument;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.screens.BindScreen;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;

public class BindCommand
extends ClientComponent4 {
    private Module f;
    private static final long g = 4642431322639L;
    private static final Map k = new HashMap(13);

    public BindCommand() {
        super("bind", "Bind", "Binds modules", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ModuleArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/es.c>";
        literalArgumentBuilder.then(BindCommand.a(objectArray2).executes(commandContext -> {
            long l = g ^ 0x3E8677C1AD08L;
            
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            this.f = ModuleArgument.a(objectArray);
            if (this.f != null) {
                Bootstrap.d.subscribe(this);
            }
        
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        block6: {
            Gui gui;
            long l;
            block5: {
                long l2 = g ^ 0x372D590EF5F4L;
                l = l2 ^ 0x2A73F3358EBEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4901285783207965294L, (long)l2);
                
                gui = BindCommand.l.gui;
                if (callSite == false) break block5;
            
                {
                    if (gui.screen() != null) break block6;
                }
                gui = BindCommand.l.gui;
            }
            gui.setScreen((Screen)new BindScreen(this.f, l));
            Bootstrap.d.unsubscribe(this);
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

