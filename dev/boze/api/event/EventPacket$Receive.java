/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 */
package dev.boze.api.event;

import dev.boze.api.event.EventPacket;
import net.minecraft.network.protocol.Packet;

public class EventPacket$Receive
extends EventPacket {
    public final Packet packet;

    public EventPacket$Receive(Packet packet) {
        this.packet = packet;
    }

    @Override
    public Packet getPacket() {
        return this.packet;
    }
}

