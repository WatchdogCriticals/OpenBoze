/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.graph.FromZero;
import dev.boze.client.utils.ClientHelper10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

public class Durability
extends FromZero {
    public static final Durability U;
    private static final long V;
    private static final Map Y;

    public Durability() {
        long l;
        long l2 = l = V ^ 0x168A372F8B5BL;
        long l3 = l2 ^ 0x95AE6CBA0C0L;
        long l4 = l2 ^ 0x56B32FCE1293L;
        super("Durability", l4, "Graphs your total armor durability");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l3;
        this.K.a(objectArray);
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block7: {
            long l;
            long l2 = l = V ^ 0x6753D9A3E336L;
            long l3 = l2 ^ 0x359810E7A094L;
            long l4 = l2 ^ 0x5795317B7B83L;
            CallSite callSite = ZkmStringPool.a("r", (long)9018754992219869213L, (long)l);
            
            if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                return;
            }
        
            int n = 0;
            Object[] objectArray = new Object[2];
            objectArray[1] = l3;
            objectArray[0] = Durability.l.player;
            for (ItemStack itemStack : ClientHelper10.a(objectArray)) {
                n += itemStack.getMaxDamage() - itemStack.getDamageValue();
                
                if (callSite == null) {
                    continue;
                }
                break block7;
            
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = (double)n;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8969330340204980412L, (long)l);
        }
    }

    static {
        V = 30470247783388L;
        Y = new HashMap(13);
        U = new Durability();
    }

    private static String d(byte[] byArray) {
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

