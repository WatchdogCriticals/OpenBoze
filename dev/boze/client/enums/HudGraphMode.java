/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.gui.components.GuiIcon;

public final class HudGraphMode
extends Enum {
    public static final HudGraphMode Hud;
    public static final HudGraphMode Graph;
    public static final HudGraphMode Combat;
    public static final HudGraphMode Movement;
    public static final HudGraphMode Misc;
    public static final HudGraphMode Render;
    public static final HudGraphMode Legit;
    public static final HudGraphMode Client;
    public final MainVisualsMode configCategory;
    public final GuiIcon icon;
    public double hue;
    public double saturation;
    public boolean extended = true;
    public double x;
    public double y = -1.0;
    public boolean locked = true;
    public double scrollOffset = 0.0;
    private static final HudGraphMode[] a;
    private static final long c;

    public static HudGraphMode[] values() {
        return (HudGraphMode[])a.clone();
    }

    public static HudGraphMode valueOf(String string) {
        return Enum.valueOf(HudGraphMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HudGraphMode(double d, double d2) {
        void var7_-1;
        void var4_3;
        void var2_-1;
        void var1_-1;
        this.configCategory = (MainVisualsMode)d;
        this.icon = var4_3;
        this.hue = d2;
        this.saturation = var7_-1;
    }

    private static HudGraphMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        HudGraphMode[] hudGraphModeArray = new HudGraphMode[]{};
        hudGraphModeArray[0] = Hud;
        hudGraphModeArray[1] = Graph;
        hudGraphModeArray[2] = Combat;
        hudGraphModeArray[3] = Movement;
        hudGraphModeArray[4] = Misc;
        hudGraphModeArray[5] = Render;
        hudGraphModeArray[0] = Legit;
        hudGraphModeArray[0] = Client;
        return hudGraphModeArray;
    }

    static {
        c = 8578298281942L;
        long l = c ^ 0x3A4DF0C9EE8DL;
        long l2 = l ^ 0x416E8A243ED2L;
        if (ZkmStringPool.a("r", (long)1601250620198881208L, (long)l) == false) {
            ZkmStringPool.a("r", (int)119, (long)1476660093647777478L, (long)l);
        }
        Hud = new HudGraphMode("Hud", 0, MainVisualsMode.Visuals, null, 300.0, 0.2);
        Graph = new HudGraphMode("Graph", 1, MainVisualsMode.Visuals, null, 300.0, 0.2);
        Combat = new HudGraphMode("Combat", 2, MainVisualsMode.Main, GuiIcon.CATEGORY_COMBAT, 0.0, 0.5);
        Movement = new HudGraphMode("Movement", 3, MainVisualsMode.Main, GuiIcon.CATEGORY_MOVEMENT, 60.0, 0.45);
        Misc = new HudGraphMode("Misc", 4, MainVisualsMode.Main, GuiIcon.CATEGORY_MISC, 120.0, 0.4);
        Render = new HudGraphMode("Render", 5, MainVisualsMode.Visuals, GuiIcon.CATEGORY_RENDER, 180.0, 0.35);
        Legit = new HudGraphMode("Legit", 6, MainVisualsMode.Main, GuiIcon.CATEGORY_LEGIT, 240.0, 0.45);
        Client = new HudGraphMode("Client", 7, MainVisualsMode.Client, GuiIcon.CATEGORY_CLIENT, 300.0, 0.3);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = ZkmStringPool.a("r", (Object)objectArray, (long)1682426627064173317L, (long)l);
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

