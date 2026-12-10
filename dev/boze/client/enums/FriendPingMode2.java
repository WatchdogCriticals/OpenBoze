/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class FriendPingMode2
extends Enum {
    public static final FriendPingMode2 None;
    public static final FriendPingMode2 Friend;
    public static final FriendPingMode2 Ping;
    public static final FriendPingMode2 XP;
    public static final FriendPingMode2 EP;
    public static final FriendPingMode2 Rocket;
    public final boolean a;
    private static final FriendPingMode2[] b;
    private static final long c;
    private static final long d;

    public static FriendPingMode2[] values() {
        return (FriendPingMode2[])b.clone();
    }

    public static FriendPingMode2 valueOf(String string) {
        return Enum.valueOf(FriendPingMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FriendPingMode2() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    private static FriendPingMode2[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        FriendPingMode2[] friendPingMode2Array = new FriendPingMode2[(int)d];
        friendPingMode2Array[0] = None;
        friendPingMode2Array[1] = Friend;
        friendPingMode2Array[2] = Ping;
        friendPingMode2Array[3] = XP;
        friendPingMode2Array[4] = EP;
        friendPingMode2Array[5] = Rocket;
        return friendPingMode2Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 133906983460762L;
        long l = c ^ 0x1131AF6DC51DL;
        long l2 = l ^ 0x57DB43C36D0FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = -4571995998210764441L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                None = new FriendPingMode2("None", 0, false);
                Friend = new FriendPingMode2("Friend", 1, false);
                Ping = new FriendPingMode2("Ping", 2, false);
                XP = new FriendPingMode2("XP", 3, true);
                EP = new FriendPingMode2("EP", 4, true);
                Rocket = new FriendPingMode2("Rocket", 5, true);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                b = ZkmStringPool.a("r", (Object)objectArray, (long)6852683883003103727L, (long)l);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

