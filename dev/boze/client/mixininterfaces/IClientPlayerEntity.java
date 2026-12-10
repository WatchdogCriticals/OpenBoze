/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixininterfaces;

public interface IClientPlayerEntity {
    public void sendMovementPackets(double var1, double var3, double var5, float var7, float var8, boolean var9);

    public void sendMovementPackets(double var1, double var3, double var5, float var7, float var8);

    public void sendMovementPackets(double var1, double var3, double var5);

    public void sendMovementPackets(float var1, float var2, boolean var3);

    public void sendMovementPackets(float var1, float var2);

    public void sendMovementPackets(double var1, double var3, double var5, boolean var7);

    public void sendMovementPackets(boolean var1);

    public void boze_tick();
}

