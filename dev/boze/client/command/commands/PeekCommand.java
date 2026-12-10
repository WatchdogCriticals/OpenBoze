/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.ShulkerBoxScreenSubclass;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class PeekCommand
extends ClientComponent4 {
    private static final ItemStack[] f;
    private static final long g;
    private static final Map k;

    public PeekCommand() {
        super("peek", "Peek", "Peek into shulkers and ender chests", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            block12: {
                int n;
                CallSite callSite;
                long l2;
                block10: {
                    block11: {
                        l2 = g ^ 0x1DD85FA127A8L;
                        l = l2 ^ 0x421E8E99F4B9L;
                        callSite = ZkmStringPool.a("r", (long)-3544379452580161923L, (long)l2);
                        
                        Object[] objectArray = new Object[4];
                        objectArray[3] = true;
                        objectArray[2] = l;
                        objectArray[1] = f;
                        objectArray[0] = PeekCommand.l.player.getMainHandItem();
                        n = ShulkerBoxScreenSubclass.a(objectArray);
                        if (callSite != false) break block10;
                    
                        if (n == 0) break block11;
                        return 1;
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = true;
                    objectArray[2] = l;
                    objectArray[1] = f;
                    objectArray[0] = PeekCommand.l.player.getOffhandItem();
                    n = ShulkerBoxScreenSubclass.a(objectArray) ? 1 : 0;
                }
                
                if (callSite != false) return n;
            
                if (n == 0) break block12;
                return 1;
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = true;
            objectArray[2] = l;
            objectArray[1] = new ItemStack[27];
            objectArray[0] = Items.ENDER_CHEST.getDefaultInstance();
            ShulkerBoxScreenSubclass.a(objectArray);
            return 1;
        });
    }

    static {
        g = 119155553595278L;
        k = new HashMap(13);
        f = new ItemStack[27];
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

