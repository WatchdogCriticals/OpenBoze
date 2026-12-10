/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.systems.modules.render.LogoutSpots;
import dev.boze.client.utils.SLogoutSpotUuidHelper;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class UuidHelper3 {
    public final Vec3 a;
    public final double b;
    public final double c;
    public final UUID d;
    public final String e;
    public final float f;
    public SLogoutSpotUuidHelper g;
    private static final long h = 30015107334372L;

    public UuidHelper3(int n, int n2, LogoutSpots logoutSpots, byte by, Player player) {
        long l = ((long)n << 32 | (long)n2 << 40 >>> 32 | (long)by << 56 >>> 56) ^ h;
        long l2 = l ^ 0x5E93F599D84CL;
        Objects.requireNonNull(logoutSpots);
        this.a = player.position();
        this.b = player.getBbWidth();
        this.c = player.getBbHeight();
        this.d = player.getUUID();
        this.e = player.getScoreboardName();
        this.f = player.getHealth() + player.getAbsorptionAmount();
        this.g = new SLogoutSpotUuidHelper(logoutSpots, l2, player);
    }
}

