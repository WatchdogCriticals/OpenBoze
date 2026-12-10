/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 */
package dev.boze.client.utils;

import dev.boze.client.utils.PlayerHelper;
import net.minecraft.client.player.LocalPlayer;

public class PlayerHelper2
extends PlayerHelper {
    private static final PlayerHelper2 c = new PlayerHelper2();

    public static PlayerHelper2 a(Object[] objectArray) {
        LocalPlayer localPlayer = (LocalPlayer)objectArray[0];
        PlayerHelper2.c.a = localPlayer;
        return c;
    }
}

