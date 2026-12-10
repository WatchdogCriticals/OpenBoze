/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.resolver.AddressCheck
 *  net.minecraft.client.multiplayer.resolver.ResolvedServerAddress
 *  net.minecraft.client.multiplayer.resolver.ServerAddress
 */
package dev.boze.client.instances.impl;

import net.minecraft.client.multiplayer.resolver.AddressCheck;
import net.minecraft.client.multiplayer.resolver.ResolvedServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public class AddressCheckImpl
implements AddressCheck {
    public static final AddressCheckImpl a = new AddressCheckImpl();

    public boolean isAllowed(ResolvedServerAddress resolvedServerAddress) {
        return true;
    }

    public boolean isAllowed(ServerAddress serverAddress) {
        return true;
    }
}

