/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.PacketStateHelper;
import net.minecraft.network.protocol.Packet;

public class ModuleState10
extends PacketStateHelper {
    public ModuleState10(Packet packet) {
        this.c = packet;
        this.b(new Object[]{false});
    }
}

