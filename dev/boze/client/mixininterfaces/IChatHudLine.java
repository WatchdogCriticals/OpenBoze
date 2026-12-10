/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package dev.boze.client.mixininterfaces;

import com.mojang.authlib.GameProfile;

public interface IChatHudLine {
    public String boze$getText();

    public int boze$getID();

    public void boze$setID(int var1);

    public GameProfile boze$getSenderProfile();

    public void boze$setSenderProfile(GameProfile var1);
}

