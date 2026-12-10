/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ModuleHelper;
import net.minecraft.network.protocol.Packet;

public class PacketStateHelper
extends ModuleHelper {
    public Packet c;
    private static String d;

    public static void b(String string) {
        d = string;
    }

    public static String a() {
        return d;
    }

    static {
        long l = 0x7A02295C6678L ^ 0x14E0332DA293L;
        if (ZkmStringPool.a("r", (long)-4514318738071945379L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)"f4AoI", (long)-4366968998735035849L, (long)l);
        }
    }
}

