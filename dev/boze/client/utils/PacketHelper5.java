/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

public class PacketHelper5 {
    public static final int[] a;

    static {
        long l = 0x4799ADFF0331L ^ 0xADF3062B437L;
        a = new int[((CallSite)ZkmStringPool.a("r", (long)-5623633668347881527L, (long)l)).length];
        try {
            PacketHelper5.a[ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketHelper5.a[ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketHelper5.a[ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

