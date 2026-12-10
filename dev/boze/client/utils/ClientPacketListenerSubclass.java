/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.world.flag.FeatureFlagSet
 *  net.minecraft.world.flag.FeatureFlags
 */
package dev.boze.client.utils;

import com.mojang.authlib.GameProfile;
import dev.boze.client.utils.TheUnsafeHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;

public class ClientPacketListenerSubclass
extends ClientPacketListener
implements MinecraftAccessor {
    private ClientPacketListenerSubclass() {
        super(null, null, null);
    }

    public void send(Packet packet) {
    }

    public boolean hasClientLoaded() {
        return true;
    }

    public GameProfile getLocalGameProfile() {
        return l.getGameProfile();
    }

    public FeatureFlagSet enabledFeatures() {
        return FeatureFlags.DEFAULT_FLAGS;
    }

    public static ClientPacketListenerSubclass a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        try {
            return (ClientPacketListenerSubclass)TheUnsafeHelper.a(new Object[0]).allocateInstance(ClientPacketListenerSubclass.class);
        }
        catch (Exception exception) {
            throw new RuntimeException("Error creating dummy class", exception);
        }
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

