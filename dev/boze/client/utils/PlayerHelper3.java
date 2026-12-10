/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 */
package dev.boze.client.utils;

import dev.boze.client.utils.PlayerHelper;
import net.minecraft.client.player.LocalPlayer;

public class PlayerHelper3
extends PlayerHelper {
    private static final PlayerHelper3 c = new PlayerHelper3();

    public static PlayerHelper3 a(Object[] objectArray) {
        LocalPlayer localPlayer = (LocalPlayer)objectArray[0];
        PlayerHelper3.c.a = localPlayer;
        return c;
    }
}

