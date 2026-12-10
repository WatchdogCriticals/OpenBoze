/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientSuggestionProvider
 *  net.minecraft.server.permissions.PermissionSet
 */
package dev.boze.client.utils.data;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.server.permissions.PermissionSet;

public final class ClientData47
extends ClientSuggestionProvider {
    public ClientData47(Minecraft minecraft) {
        super(null, minecraft, PermissionSet.ALL_PERMISSIONS);
    }
}

