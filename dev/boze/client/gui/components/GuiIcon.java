/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.utils.state.LongState10;
import dev.boze.client.utils.state.StringState9;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class GuiIcon
extends Enum {
    public static final GuiIcon CATEGORY_CLIENT;
    public static final GuiIcon CATEGORY_COMBAT;
    public static final GuiIcon CATEGORY_LEGIT;
    public static final GuiIcon CATEGORY_MISC;
    public static final GuiIcon CATEGORY_MOVEMENT;
    public static final GuiIcon CATEGORY_RENDER;
    public static final GuiIcon VISIBLE_OFF;
    public static final GuiIcon TOGGLE_ON;
    public static final GuiIcon TOGGLE_OFF;
    public static final GuiIcon PRIORITY;
    public static final GuiIcon WARNING;
    public static final GuiIcon VIEW_LIST;
    public static final GuiIcon POWER;
    public static final GuiIcon TUNE;
    public static final GuiIcon EXPAND_MORE;
    public static final GuiIcon EXPAND_LESS;
    public static final GuiIcon ADD;
    public static final GuiIcon PLAYERS_ADD;
    public static final GuiIcon PLAYERS_REMOVE;
    public static final GuiIcon PLAYERS;
    public static final GuiIcon SAVE;
    public static final GuiIcon DELETE;
    public static final GuiIcon EDIT;
    public static final GuiIcon SHARE;
    public static final GuiIcon SYNC;
    public static final GuiIcon LOCK;
    public static final GuiIcon POPUP;
    public static final GuiIcon DUPLICATE;
    private final String a;
    private static final GuiIcon[] b;
    private static final long c;

    public static GuiIcon[] values() {
        return (GuiIcon[])b.clone();
    }

    public static GuiIcon valueOf(String string) {
        return Enum.valueOf(GuiIcon.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GuiIcon() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        long l2 = (l = c ^ l) ^ 0x41BE624B343EL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l2;
        objectArray2[3] = stringState9;
        objectArray2[2] = d2;
        objectArray2[1] = d;
        objectArray2[0] = this.a;
        LongState10.a.j(objectArray2);
    }

    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        boolean bl = (Boolean)objectArray[4];
        long l2 = (l = c ^ l) ^ 0x70879F719844L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = bl;
        objectArray2[4] = stringState9;
        objectArray2[3] = d2;
        objectArray2[2] = d;
        objectArray2[1] = this.a;
        objectArray2[0] = l2;
        LongState10.a.i(objectArray2);
    }

    public double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0x625A55ADC83FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l2;
        return LongState10.a.f(objectArray2);
    }

    public double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0x2F5554BAA1E1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return LongState10.a.h(objectArray2);
    }

    private static GuiIcon[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return new GuiIcon[]{CATEGORY_CLIENT, CATEGORY_COMBAT, CATEGORY_LEGIT, CATEGORY_MISC, CATEGORY_MOVEMENT, CATEGORY_RENDER, VISIBLE_OFF, TOGGLE_ON, TOGGLE_OFF, PRIORITY, WARNING, VIEW_LIST, POWER, TUNE, EXPAND_MORE, EXPAND_LESS, ADD, PLAYERS_ADD, PLAYERS_REMOVE, PLAYERS, SAVE, DELETE, EDIT, SHARE, SYNC, LOCK, POPUP, DUPLICATE};
    }

    static {
        c = 74706211455695L;
        long l = c ^ 0x198B0160BC08L;
        long l2 = l ^ 0x114F0213D7DFL;
        CATEGORY_CLIENT = new GuiIcon("CATEGORY_CLIENT", 0, "0");
        CATEGORY_COMBAT = new GuiIcon("CATEGORY_COMBAT", 1, "1");
        CATEGORY_LEGIT = new GuiIcon("CATEGORY_LEGIT", 2, "2");
        CATEGORY_MISC = new GuiIcon("CATEGORY_MISC", 3, "3");
        CATEGORY_MOVEMENT = new GuiIcon("CATEGORY_MOVEMENT", 4, "4");
        CATEGORY_RENDER = new GuiIcon("CATEGORY_RENDER", 5, "5");
        VISIBLE_OFF = new GuiIcon("VISIBLE_OFF", 6, "6");
        TOGGLE_ON = new GuiIcon("TOGGLE_ON", 7, "7");
        TOGGLE_OFF = new GuiIcon("TOGGLE_OFF", 8, "8");
        PRIORITY = new GuiIcon("PRIORITY", 9, ":");
        WARNING = new GuiIcon("WARNING", 10, ";");
        VIEW_LIST = new GuiIcon("VIEW_LIST", 11, "A");
        POWER = new GuiIcon("POWER", 12, "B");
        TUNE = new GuiIcon("TUNE", 13, "C");
        EXPAND_MORE = new GuiIcon("EXPAND_MORE", 14, "D");
        EXPAND_LESS = new GuiIcon("EXPAND_LESS", 15, "E");
        ADD = new GuiIcon("ADD", 16, "F");
        PLAYERS_ADD = new GuiIcon("PLAYERS_ADD", 17, "G");
        PLAYERS_REMOVE = new GuiIcon("PLAYERS_REMOVE", 18, "H");
        PLAYERS = new GuiIcon("PLAYERS", 19, "I");
        SAVE = new GuiIcon("SAVE", 20, "J");
        DELETE = new GuiIcon("DELETE", 21, "K");
        EDIT = new GuiIcon("EDIT", 22, "L");
        SHARE = new GuiIcon("SHARE", 23, "M");
        SYNC = new GuiIcon("SYNC", 24, "N");
        LOCK = new GuiIcon("LOCK", 25, "O");
        POPUP = new GuiIcon("POPUP", 26, "P");
        DUPLICATE = new GuiIcon("DUPLICATE", 27, "Q");
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        b = GuiIcon.a(objectArray);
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

