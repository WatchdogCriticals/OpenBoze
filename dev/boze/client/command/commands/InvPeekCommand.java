/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.PlayerArgument;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.renderer.RenderHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.Player;

public class InvPeekCommand
extends ClientComponent4 {
    private AbstractClientPlayer f;
    private static final long g = 1171381559936L;
    private static final Map k = new HashMap(13);

    public InvPeekCommand() {
        super("invpeek", "InvPeek", "View another player's equipment and armor", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = PlayerArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eS.c>";
        literalArgumentBuilder.then(InvPeekCommand.a(objectArray2).executes(commandContext -> {
            block5: {
                block6: {
                    long l;
                    long l2 = l = g ^ 0x164FAD36268FL;
                    long l3 = l2 ^ 0x7012326010F1L;
                    long l4 = l2 ^ 0xD15263D8233L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = commandContext;
                    objectArray[0] = l4;
                    this.f = PlayerArgument.a(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)209051738868210260L, (long)l);
                    
                    if (callSite != false) break block5;
                
                    {
                        if (this.f != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l3;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Player not found in visual range.";
                    this.f(objectArray2);
                    return 1;
                }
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
            block5: {
                long l = g ^ 0xA322C0F5F19L;
                CallSite callSite = ZkmStringPool.a("r", (long)8894801744825131970L, (long)l);
                
                gui = InvPeekCommand.l.gui;
                if (callSite != false) break block5;
            
                {
                    if (gui.screen() != null) break block6;
                }
                gui = InvPeekCommand.l.gui;
            }
            gui.setScreen((Screen)new InventoryScreen((Player)this.f));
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

