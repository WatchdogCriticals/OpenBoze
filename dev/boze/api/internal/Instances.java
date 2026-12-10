/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal;

import dev.boze.api.internal.interfaces.IAutoCrystal;
import dev.boze.api.internal.interfaces.IAutoMine;
import dev.boze.api.internal.interfaces.IBillboard;
import dev.boze.api.internal.interfaces.ICapes;
import dev.boze.api.internal.interfaces.IChat;
import dev.boze.api.internal.interfaces.IColors;
import dev.boze.api.internal.interfaces.IEntities;
import dev.boze.api.internal.interfaces.IFriends;
import dev.boze.api.internal.interfaces.IHudRender;
import dev.boze.api.internal.interfaces.IInput;
import dev.boze.api.internal.interfaces.IInteraction;
import dev.boze.api.internal.interfaces.IInventory;
import dev.boze.api.internal.interfaces.IJson;
import dev.boze.api.internal.interfaces.IMath;
import dev.boze.api.internal.interfaces.IModules;
import dev.boze.api.internal.interfaces.IProfiles;
import dev.boze.api.internal.interfaces.IRayCasting;
import dev.boze.api.internal.interfaces.ITextRender;
import dev.boze.api.internal.interfaces.IWorld;
import dev.boze.api.internal.interfaces.IWorldRender;
import dev.boze.client.core.ZkmStringPool;

public class Instances {
    private static ICapes capes;
    private static IChat chat;
    private static IEntities entities;
    private static IFriends friends;
    private static IMath math;
    private static IWorld world;
    private static IWorldRender worldRender;
    private static IHudRender hudRender;
    private static ITextRender textRender;
    private static IBillboard billboard;
    private static IInput input;
    private static IInteraction interaction;
    private static IInventory inventory;
    private static IJson json;
    private static IModules modules;
    private static IRayCasting rayCasting;
    private static IAutoMine autoMine;
    private static IAutoCrystal autoCrystal;
    private static IProfiles profiles;
    private static IColors colors;
    private static String b;

    public static ICapes getCapes() {
        return capes;
    }

    public static IChat getChat() {
        return chat;
    }

    public static IEntities getEntities() {
        return entities;
    }

    public static IFriends getFriends() {
        return friends;
    }

    public static IMath getMath() {
        return math;
    }

    public static IWorld getWorld() {
        return world;
    }

    public static IWorldRender getWorldRender() {
        return worldRender;
    }

    public static IHudRender getHudRender() {
        return hudRender;
    }

    public static ITextRender getTextRender() {
        return textRender;
    }

    public static IBillboard getBillboard() {
        return billboard;
    }

    public static IInput getInput() {
        return input;
    }

    public static IInteraction getInteraction() {
        return interaction;
    }

    public static IInventory getInventory() {
        return inventory;
    }

    public static IJson getJson() {
        return json;
    }

    public static IModules getModules() {
        return modules;
    }

    public static IRayCasting getRayCasting() {
        return rayCasting;
    }

    public static IAutoMine getAutoMine() {
        return autoMine;
    }

    public static IAutoCrystal getAutoCrystal() {
        return autoCrystal;
    }

    public static IProfiles getProfiles() {
        return profiles;
    }

    public static IColors getColors() {
        return colors;
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    static {
        long l = 0xC9F62FDBF8BL ^ 0x14C052288A12L;
        if (ZkmStringPool.a("r", (long)3923803580877734272L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)"YK3Y9", (long)3558423335994992609L, (long)l);
        }
    }
}

